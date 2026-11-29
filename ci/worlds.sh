#!/bin/bash
# 12c follow-up (2026-11-29): fixed worlds, so every run (main and every branch) shoots the same chunks.
#
# Fresh worlds differ from run to run: Minecraft places features across chunk borders (trees, for one) in the order the
# chunks generate, so a world generated afresh in each run (the far suite's, and the core world whenever its cache was
# missing) gave other trees, and far terrain near the hand-over band (made from the real chunks) differed with them. Each
# world is generated once, where its scenes look, and kept as an asset of this repo's release ci-worlds-<N>
# (N: ci/worlds-version.txt; raise it to make them again). Only the world folders are kept (region files and level.dat,
# generated data), never a game jar.
#
# usage: worlds.sh has KIND             exit 0 if the release has world-KIND
#        worlds.sh fetch KIND DIR       DIR/world from the release (replacing it); exit 1 if it isn't there
#        worlds.sh publish KIND WORLD   upload the folder WORLD as world-KIND unless the release has one already (then
#                                       the release's is used: a run never replaces a kept world)
#        worlds.sh make KIND            the far worlds: generate world-KIND and publish it, unless the release has it
# KIND: core (ci/core-world.sh's, seed 12345), vanilla (seed 12345, far-vanilla and far-flight), terralith (seed 12345 with
# Terralith), amplified (424242), largebiomes (98765), nullscape (777, with the Nullscape data pack). Needs GH_TOKEN.
set -o pipefail
repo=${GITHUB_REPOSITORY:-meakaandre-tech/Quicksilver}
tag="ci-worlds-$(cat ci/worlds-version.txt)"
cmd=$1
kind=$2

has() {
  gh release view "$tag" -R "$repo" --json assets --jq '.assets[].name' 2>/dev/null | grep -qx "world-$1.tar.gz"
}

fetch() { # kind dir
  local tmp
  tmp=$(mktemp -d)
  gh release download "$tag" -R "$repo" -p "world-$1.tar.gz" -D "$tmp" >/dev/null 2>&1 || { rm -rf "$tmp"; return 1; }
  mkdir -p "$2"
  rm -rf "$2/world"
  tar xzf "$tmp/world-$1.tar.gz" -C "$2" || { rm -rf "$tmp"; return 1; }
  rm -rf "$tmp"
  echo "worlds: world-$1 from $tag ($(du -sh "$2/world" | cut -f1))"
}

publish() { # kind world-folder
  if has "$1"; then echo "worlds: $tag already has world-$1 (kept)"; return 0; fi
  local tmp
  tmp=$(mktemp -d)
  # only what a world is: no player data, no session lock
  tar czf "$tmp/world-$1.tar.gz" -C "$(dirname "$2")" --exclude=session.lock --exclude=playerdata --exclude=stats --exclude=advancements \
    "$(basename "$2")" || return 1
  gh release view "$tag" -R "$repo" >/dev/null 2>&1 || gh release create "$tag" -R "$repo" --prerelease --title "CI worlds $tag" \
    --notes "Fixed worlds for CI (ci/worlds.sh): generated once, where the scenes look, so every run compares like for like. World data only (region files, level.dat). Not a release of Quicksilver." >/dev/null 2>&1 || true
  if gh release upload "$tag" "$tmp/world-$1.tar.gz" -R "$repo" >/dev/null 2>&1; then
    echo "worlds: world-$1 kept in $tag ($(du -h "$tmp/world-$1.tar.gz" | cut -f1))"
  elif has "$1"; then
    echo "worlds: another job kept world-$1 first (that one is used)"
  else
    echo "worlds: could not upload world-$1"; rm -rf "$tmp"; return 1
  fi
  rm -rf "$tmp"
}

# forceload strips (at most 256 chunks a command) of an area, in batches of about 900 chunks: each batch is generated,
# then let go, so the server never holds them all
areas() { # kind -> lines "dimension x1 z1 x2 z2" (blocks, inclusive)
  case "$1" in
    vanilla)
      echo "minecraft:overworld -320 -320 559 319"      # far_seen (0, +-160, 400 at render distance 8), the flight's start
      echo "minecraft:overworld 9808 -192 10191 191"    # the 10,000-block teleport
      echo "minecraft:overworld 17808 -192 18191 191"   # where the flight ends (the steps put the player at 18000)
      echo "minecraft:the_nether -176 -176 175 175";;   # the flight's nether
    terralith)
      echo "minecraft:overworld -560 -560 559 559"      # far_land, far_cliff (and its truth at 12), far_views' finds
      echo "minecraft:the_nether -64 -64 63 63";;       # far_nether (render distance 2)
    amplified) echo "minecraft:overworld -256 -256 255 255";;
    largebiomes) echo "minecraft:overworld -192 -192 191 191";;
    nullscape)
      echo "minecraft:overworld -192 -192 191 191"
      echo "minecraft:the_end 528 -176 879 175";;      # far_end at 700 0
  esac
}

make() { # kind
  local k=$1 seed=12345 leveltype="" packset=""
  case "$k" in
    terralith) packset=terralith;;
    amplified) seed=424242; leveltype='level-type=minecraft\:amplified\n';;
    largebiomes) seed=98765; leveltype='level-type=minecraft\:large_biomes\n';;
    nullscape) seed=777; packset=nullscape;;
  esac
  local root=$PWD
  mc=$(grep '^minecraft_version' gradle.properties | sed 's/.*= *//')
  loader=$(grep '^loader_version' gradle.properties | sed 's/.*= *//')
  fapi=$(grep '^fabric_version' gradle.properties | sed 's/.*= *//')
  rm -rf "/tmp/mk-$k" && mkdir -p "/tmp/mk-$k/mods" && cd "/tmp/mk-$k" || return 1
  inst=$(curl -fsSL https://meta.fabricmc.net/v2/versions/installer | python3 -c "import json,sys; print(json.load(sys.stdin)[0]['version'])")
  curl -fsSL --retry 5 -o server.jar "https://meta.fabricmc.net/v2/versions/loader/$mc/$loader/$inst/server/jar" || return 1
  fapiurl=$(curl -fsSL "https://api.modrinth.com/v2/project/fabric-api/version" | python3 -c "import json,sys; v=[x for x in json.load(sys.stdin) if x['version_number']=='$fapi']; print(v[0]['files'][0]['url'])")
  curl -fsSL --retry 5 -o mods/fabric-api.jar "$fapiurl" || return 1
  if [ -n "$packset" ]; then
    (cd "$root" && PACK_CHECK=partial bash ci/pack-fetch.sh "$packset" "/tmp/mk-$k-jars") || { echo "worlds: could not fetch $packset"; return 1; }
    cp "/tmp/mk-$k-jars"/*.jar mods/
  fi
  (cd "$root" && bash ci/pack-check.sh "/tmp/mk-$k/mods" "${packset:-core}" complete) || { echo "worlds: the pack changed"; return 1; }
  echo "eula=true" > eula.txt
  printf "${leveltype}"'level-seed='"$seed"'\nwhite-list=false\nenforce-whitelist=false\nonline-mode=false\nmax-tick-time=-1\nview-distance=12\ngamemode=creative\ndifficulty=peaceful\nspawn-protection=0\npause-when-empty-seconds=-1\n' > server.properties
  mkfifo in.fifo
  (java -Xmx6G -jar server.jar --nogui < in.fifo > server.log 2>&1; echo "EXIT $?" >> server.log) &
  exec 3> in.fifo
  for i in $(seq 1 180); do
    if grep -q 'Done (' server.log || grep -q '^EXIT' server.log; then break; fi
    sleep 5
  done
  grep -q 'Done (' server.log || { exec 3>&-; echo "worlds: the server didn't start"; tail -40 server.log; return 1; }
  areas "$k" | python3 -c '
import sys
batch, n = [], 0
def flush():
    global batch, n
    if batch:
        print("BATCH %d" % n)
        for c in batch: print(c)
    batch, n = [], 0
for line in sys.stdin:
    dim, x1, z1, x2, z2 = line.split()
    cx1, cz1, cx2, cz2 = int(x1) >> 4, int(z1) >> 4, int(x2) >> 4, int(z2) >> 4
    rows = cz2 - cz1 + 1
    step = max(1, 256 // rows)
    cx = cx1
    while cx <= cx2:
        e = min(cx2, cx + step - 1)
        batch.append(f"{dim} {cx*16} {cz1*16} {e*16+15} {cz2*16+15}")
        n += (e - cx + 1) * rows
        cx = e + 1
        if n >= 900: flush()
    flush()
' > areas.txt
  local cmds=()
  while read -r a b c d e; do
    if [ "$a" = BATCH ]; then
      if [ ${#cmds[@]} -gt 0 ]; then run_batch "${cmds[@]}"; cmds=(); fi
      chunks=$b
      continue
    fi
    cmds+=("$a $b $c $d $e:$chunks")
  done < areas.txt
  [ ${#cmds[@]} -gt 0 ] && run_batch "${cmds[@]}"
  echo "save-all flush" >&3
  sleep 30
  echo "stop" >&3
  for i in $(seq 1 120); do grep -q '^EXIT' server.log && break; sleep 2; done
  exec 3>&-
  rm -f in.fifo
  cp server.log "/tmp/out/worlds-$k-server.log" 2>/dev/null
  echo "worlds: world-$k generated ($(du -sh world | cut -f1))"
  cd "$root" || return 1
  publish "$k" "/tmp/mk-$k/world"
}

run_batch() { # "dim x1 z1 x2 z2:chunks"...
  local chunks=${1##*:} dims=()
  for c in "$@"; do
    c=${c%:*}
    set -- $c
    echo "execute in $1 run forceload add $2 $3 $4 $5" >&3
    dims+=("$1")
    sleep 0.3
  done
  # about 0.12 s a chunk on a CI runner (Terralith's are the slowest), at least a minute
  local wait=$(( chunks * 12 / 100 + 60 ))
  echo "worlds: generating a batch of $chunks chunks, ${wait} s"
  sleep "$wait"
  for d in $(printf '%s\n' "${dims[@]}" | sort -u); do echo "execute in $d run forceload remove all" >&3; sleep 0.3; done
  sleep 10
}

mkdir -p /tmp/out
case "$cmd" in
  has) has "$kind";;
  fetch) fetch "$kind" "$3";;
  publish) publish "$kind" "$3";;
  make)
    if has "$kind"; then echo "worlds: $tag has world-$kind"; exit 0; fi
    make "$kind";;
  *) echo "usage: worlds.sh has|fetch|publish|make KIND [DIR]"; exit 2;;
esac
