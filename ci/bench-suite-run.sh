#!/bin/bash
# Beta (2026-12-01): the no-scene bench a player runs (RUN=bench-suite, full mode and [beta]). The client starts in a
# single-player world (ci-sp, a copy of the core world), with a second world it never opens (decoy) next to it; it types
# /qs bench, then /qs bench confirm, waits for the set to end, then /qs bench leave. ci/bench-suite-check.py then checks
# the summary file, the chat line, that the temporary world is gone and that decoy is byte for byte as it was.
set +e
bash ci/maven-mirror.sh  # Maven Central through Google's mirror (CI only; ci/maven-mirror.gradle)
OUT=${OUT:-/tmp/out}
mkdir -p "$OUT"
exec > >(tee "$OUT/run.txt") 2>&1
echo "bench-suite run: the no-scene /qs bench in its temporary world"
[ -d core-server/world ] || { echo "no core world (core-server/world)"; exit 1; }
bash ci/pack-check.sh core-server/mods core complete "$OUT/pack-sha256.txt" || { echo "the pack changed (see above)"; exit 1; }

mkdir -p run/saves run/mods
rm -rf run/saves/ci-sp run/saves/decoy run/saves/quicksilver-bench-temporary
cp -r core-server/world run/saves/ci-sp
python3 -I ci/sp-leveldat.py run/saves/ci-sp/level.dat || { echo "could not allow commands in the save"; exit 1; }
# a world the bench must never touch
cp -r core-server/world run/saves/decoy
(cd run/saves/decoy && find . -type f -print0 | sort -z | xargs -0 sha256sum) > "$OUT/decoy-before.txt"
ls run/saves > "$OUT/saves-before.txt"
# a temporary world a crash left behind (with the bench's marker): deleted at start-up
mkdir -p run/saves/quicksilver-bench-temporary && echo left > run/saves/quicksilver-bench-temporary/quicksilver-bench-temporary.txt

for j in core-server/mods/*.jar; do case "$j" in *fabric-api*) ;; *) cp "$j" run/mods/;; esac; done
cp dist/quicksilver.jar run/mods/ || exit 1
ls -l run/mods
rm -rf build/classes/java/main build/resources/main
mkdir -p build/classes/java/main build/resources/main

sudo apt-get update -q >/dev/null 2>&1
sudo apt-get install -y -q xvfb xdotool x11-utils imagemagick libgl1-mesa-dri libglx-mesa0 libegl1 libegl-mesa0 mesa-utils >/dev/null 2>&1
export LIBGL_ALWAYS_SOFTWARE=1 SDL_VIDEO_FORCE_EGL=1
Xvfb :99 -screen 0 1280x720x24 >/dev/null 2>&1 &
export DISPLAY=:99
sleep 2

printf 'pauseOnLostFocus:false\nglDebugVerbosity:1\nonboardAccessibility:false\ntutorialStep:none\nnarrator:0\nrenderDistance:8\nsimulationDistance:8\nguiScale:2\nmaxFps:30\nsoundCategory_master:0.0\nrenderClouds:"false"\nglintSpeed:0.0\nmenuBackgroundBlurriness:0\nchatHeightFocused:1.0\n' > run/options.txt
mkdir -p run/config; rm -f run/config/quicksilver.properties
rm -f run/logs/latest.log run/logs/*.log.gz
rm -rf run/quicksilver/bench
(env -u CI timeout 2700 ./gradlew runClient --no-daemon -Dorg.gradle.console=plain -x compileJava -x processResources -x classes \
   --args="--quickPlaySingleplayer ci-sp --width 1280 --height 720 --username QuicksilverCI" > "$OUT/client-gradle-1.log" 2>&1; echo "EXIT $?" >> "$OUT/client-gradle-1.log") &
joined=0
for i in $(seq 1 180); do
  if grep -q 'joined the game' run/logs/latest.log 2>/dev/null; then joined=1; break; fi
  grep -q '^EXIT' "$OUT/client-gradle-1.log" && break
  sleep 5
done
chat() { xdotool key slash; sleep 1.5; xdotool type --delay 40 "$1"; sleep 0.5; xdotool key Return; sleep 1; }
result=no-join
if [ $joined = 1 ]; then
  sleep 30
  xdotool mousemove 640 360
  chat "qs bench"
  sleep 3
  import -window root "$OUT/asks.png"
  chat "qs bench confirm"
  result=timeout
  for i in $(seq 1 500); do
    sleep 3
    if grep -q 'QUICKSILVER BENCH SUITE END' run/logs/latest.log; then result=done; break; fi
    if grep -q 'QUICKSILVER BENCH SUITE ABORTED' run/logs/latest.log; then result=aborted; break; fi
    grep -q '^EXIT' "$OUT/client-gradle-1.log" && { result=exited; break; }
  done
  echo "bench set: $result"
  sleep 3
  # the chat message, with the chat open so it is in the shot (the README's picture)
  xdotool key t; sleep 2
  import -window root "$OUT/chat.png"
  xdotool key Escape; sleep 1
  chat "qs bench leave"
  for i in $(seq 1 40); do
    sleep 3
    grep -q 'QUICKSILVER BENCH SUITE deleted the temporary world' run/logs/latest.log && break
  done
  sleep 3
  import -window root "$OUT/after-leave.png"
fi
echo "result=$result" > "$OUT/result.txt"
pkill -f KnotClient; sleep 8
cp run/logs/latest.log "$OUT/client-1.log" 2>/dev/null
cp -r run/crash-reports "$OUT/client-crash-reports" 2>/dev/null
mkdir -p "$OUT/bench" && cp run/quicksilver/bench/*.json run/quicksilver/bench/summary-*.txt "$OUT/bench/" 2>/dev/null
ls run/saves > "$OUT/saves-after.txt"
cp run/config/quicksilver.properties "$OUT/quicksilver.properties" 2>/dev/null
(cd run/saves/decoy && find . -type f -print0 | sort -z | xargs -0 sha256sum) > "$OUT/decoy-after.txt"
ls -R "$OUT" | head -40
exit 0
