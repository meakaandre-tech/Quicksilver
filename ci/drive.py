#!/usr/bin/env python3
"""Drives one CI client session through a list of scenes.

For each scene: send the suite's preamble and the scene's setup to the server console (the same commands the bench
sends as the player), wait for it to settle, press the scene's key if it measures a screen, take a screenshot. In a
Quicksilver run it then types `/quicksilver bench <scene> <seconds>` and waits for the bench's END line in latest.log.

usage: drive.py SUITE_FILE FIFO OUT_DIR LATEST_LOG MODE(vanilla|quicksilver) BENCH_SECONDS SCENE_ID...
"""
import re
import json
import os
import subprocess
import sys
import time


# package 9 (flake fix): after a scene's set-up, the server's log is read for a command answering that its area isn't
# loaded (the server hadn't loaded or generated those chunks yet: package B's full run 45406792163, occlusion_corner's
# floor missing in one measure run); if one did, every entity but players is removed and the whole set-up is sent again and settles again (the same 0.3 s between
# commands and the same settle as always, so a set-up that worked keeps its timing), for up to SETUP_RETRY_SECONDS. Retries are
# recorded (drive-*.json "setupRetries"); a set-up still failing ("setupFailed") fails the scene in ci/compare.py. A first
# version waited for each command's reply before the next: the extra seconds between commands let the OIT scenes' water
# flow before its glass was placed (translucent_move_oit drew 31 draw calls a frame instead of 25).
NOT_LOADED = ("not loaded", "isn't loaded", "is not loaded")
SETUP_RETRY_SECONDS = 60
SERVER_LOG = None


def log_size():
    return os.path.getsize(SERVER_LOG) if SERVER_LOG and os.path.exists(SERVER_LOG) else 0


def not_loaded_replies(start):
    """The server's replies since byte `start` of its log that say an area isn't loaded."""
    if not SERVER_LOG:
        return []
    try:
        with open(SERVER_LOG, errors="replace") as f:
            f.seek(start)
            return [l.split("]: ", 1)[-1] for l in f.read().splitlines() if "[Server thread/" in l and any(k in l for k in NOT_LOADED)]
    except OSError:
        return []


def capture(path):
    subprocess.run(["import", "-window", "root", path], check=False)


LATEST = None
WAITS = []


def wait_uploads(timeout=120):
    """Package 4b: Quicksilver's terrain uploads go under a per-frame budget, so after F3+A a section can wait a few
    frames for its mesh. In Quicksilver runs (quicksilver.debug.logUploadQueue) the client logs "Quicksilver uploads:
    waiting" and "... caught up"; wait until the last such line is "caught up" (and the same for "Quicksilver meshing:",
    visible sections not meshed yet: CI's mesher check meshes every section twice, so meshing can trail vanilla's, main
    fix 2026-11-25). Runs without the line (vanilla, measure
    runs, the bench-only jar) don't wait. Returns the seconds waited, -1 on a timeout. It only sees waits already
    logged: meshes that F3+A has not staged yet are left to steady_shot's own check, as in every run."""
    if LATEST is None or not os.path.exists(LATEST):
        return 0
    t0 = time.time()
    while time.time() - t0 < timeout:
        if not os.path.exists(LATEST):
            time.sleep(1)
            continue
        with open(LATEST, errors="replace") as f:
            text = f.read()
        w, c = text.rfind("Quicksilver uploads: waiting"), text.rfind("Quicksilver uploads: caught up")
        # main fix (2026-11-25): and for meshing (visible sections not meshed yet), the same way
        mw, mc = text.rfind("Quicksilver meshing: waiting"), text.rfind("Quicksilver meshing: caught up")
        if (w < 0 or c > w) and (mw < 0 or mc > mw):
            return round(time.time() - t0, 1)
        time.sleep(1)
    return -1


def waits_logged():
    """How many times Quicksilver has logged a mesh or an upload waiting (0 in runs that log none)."""
    if LATEST is None or not os.path.exists(LATEST):
        return 0
    with open(LATEST, errors="replace") as f:
        text = f.read()
    return text.count("Quicksilver uploads: waiting") + text.count("Quicksilver meshing: waiting")


def steady_shot(path, tries=12, gap=4.0, pct=1.0):
    """Waits until two captures `gap` seconds apart differ on under `pct`% of pixels (chunks, lighting and map
    tiles have caught up), then keeps the second. Animated scenes (water) may never get there: after `tries` it
    keeps the last capture. Returns how many pairs it took, or -1 if it gave up. Same procedure in every run."""
    import numpy as np
    from PIL import Image
    WAITS.append(wait_uploads())
    tmp = path + ".prev.png"
    seen = waits_logged()
    capture(tmp)
    for i in range(tries):
        time.sleep(gap)
        # main fix (2026-11-25): Quicksilver caught up again before the kept capture too, and a mesh or upload that
        # waited between the two captures makes the pair unsteady whatever the pixels say (a far section is a small
        # share of the picture); vanilla's runs log nothing and never wait
        late = wait_uploads()
        now = waits_logged()
        capture(path)
        if now != seen:
            seen = now
            WAITS.append(late)
            os.replace(path, tmp)
            continue
        try:
            a = np.asarray(Image.open(tmp).convert("RGB"), dtype=np.int16)
            b = np.asarray(Image.open(path).convert("RGB"), dtype=np.int16)
            d = float((np.abs(a - b).max(axis=2) > 8).mean() * 100) if a.shape == b.shape else 100.0
        except Exception:
            d = 100.0
        if d < pct:
            os.remove(tmp)
            return i + 1
        os.replace(path, tmp)
    os.replace(tmp, path)
    return -1


def main():
    suite_file, fifo, out, latest, mode, bench_seconds = sys.argv[1:7]
    global LATEST
    LATEST = latest
    ids = sys.argv[7:]
    suite = json.load(open(suite_file))
    loaded = set(open(os.environ["MOD_IDS"]).read().split()) if os.environ.get("MOD_IDS") else None
    scenes = {s["id"]: s for s in suite["scenes"]}
    os.makedirs(os.path.join(out, "shots"), exist_ok=True)
    console = open(fifo, "w", buffering=1)
    global SERVER_LOG
    SERVER_LOG = os.path.join(os.path.dirname(fifo), "server.log")
    summary = []
    setup_log = {"retries": [], "failed": []}

    def send(cmd):
        if cmd.startswith("#wait "):
            time.sleep(float(cmd[6:]))
        elif cmd == "#chunks":
            # package 7: F3+A (reload all chunks, so a section changed by the setup's fills is not left stale or
            # missing: the hud scene's wall once had a hole in a measure run) and F3+D (clear the chat, which F3+A
            # writes to), the same in every run; the bench skips this line
            xdo("keydown", "F3")
            xdo("key", "a")
            xdo("keyup", "F3")
            time.sleep(3)
            xdo("keydown", "F3")
            xdo("key", "d")
            xdo("keyup", "F3")
            time.sleep(1)
        else:
            console.write(cmd + "\n")
            time.sleep(0.3)

    def xdo(*args):
        subprocess.run(["xdotool", *args], check=False)

    def chat(text):
        # a client command typed in chat (package 7: a screen only a client command opens, e.g. Create's /ponder)
        xdo("key", "slash")
        time.sleep(1.5)
        xdo("type", "--delay", "40", text)
        time.sleep(0.5)
        xdo("key", "Return")

    runnable = [i for i in ids if not scenes[i].get("skip") and not (scenes[i].get("requiresMod") and loaded is not None and scenes[i]["requiresMod"] not in loaded)]
    if suite.get("prepare") and runnable and (not suite.get("prepareFor") or suite["prepareFor"] in runnable):
        print("preparing the suite", flush=True)
        for cmd in suite["preamble"] + suite["prepare"]:
            send(cmd)

    for sid in ids:
        sc = scenes[sid]
        entry = {"scene": sid}
        if not sc.get("skip") and sc.get("requiresMod") and loaded is not None and sc["requiresMod"] not in loaded:
            sc["skip"] = "needs the mod " + sc["requiresMod"] + " (" + sc.get("requiresNote", "not loaded") + ")"
        # a run a scene cannot run in (package 3: "ciSkipRuns", for a driver crash that hits vanilla too); compare.py
        # leaves that profile out for the scene
        if not sc.get("skip") and os.environ.get("RUN") in sc.get("ciSkipRuns", []):
            sc["skip"] = "not run in " + os.environ["RUN"] + ": " + sc.get("ciSkipReason", "ciSkipRuns")
        if sc.get("skip"):
            entry["skipped"] = sc["skip"]
            summary.append(entry)
            print(f"scene {sid}: skipped ({sc['skip']})", flush=True)
            continue
        print(f"scene {sid}: setting up", flush=True)
        if sc.get("ciClearChat"):
            # F3+D before the setup (package 7: the hud scene's open chat): the chat then holds only the setup's own
            # lines in every run (Quicksilver and measure runs' benches add messages, which moved its scrollbar)
            xdo("keydown", "F3")
            xdo("key", "d")
            xdo("keyup", "F3")
            time.sleep(1)
        setup_log["retries"], setup_log["failed"] = [], []
        t0 = time.time()
        while True:
            start = log_size()
            for cmd in suite["preamble"] + sc["setup"]:
                send(cmd)
            # the same settle as always; the replies are read after it, so a set-up that worked keeps its old timing
            time.sleep(sc.get("settleSeconds", 20))
            bad = not_loaded_replies(start)
            if not bad:
                break
            if time.time() - t0 > SETUP_RETRY_SECONDS:
                setup_log["failed"] += [{"command": "(set-up)", "reply": r} for r in bad[:3]]
                print(f"  set-up still answered 'not loaded' after {SETUP_RETRY_SECONDS} s: {bad[0]}", flush=True)
                break
            setup_log["retries"].append({"reply": bad[0], "after": round(time.time() - t0, 1)})
            print(f"  set-up answered '{bad[0]}': sending it again", flush=True)
            # the set-up's summons were made once already: every entity but players goes first, so a resend can't double them
            send("kill @e[type=!minecraft:player]")
        if setup_log["retries"]:
            entry["setupRetries"] = list(setup_log["retries"])
        if setup_log["failed"]:
            entry["setupFailed"] = list(setup_log["failed"])
        screen = sc.get("screen")
        if screen and screen.get("ciKey"):
            xdo("key", screen["ciKey"])
        elif screen and screen.get("ciChat"):
            chat(screen["ciChat"])
        if screen:
            # park the mouse where no screen draws a tooltip, the same in every run
            xdo("mousemove", "1", "1")
            time.sleep(5)
        # keys a scene needs pressed after its setup (package 3: the Build Gun's next-tab key, which picks a building
        # so its hologram shows); the same in every run
        for k in sc.get("ciKeys", []):
            xdo("key", k)
            time.sleep(1.5)
        if not screen:
            # F3+A: vanilla's own "reload all chunks", so a section the client dropped or never meshed under load
            # is rebuilt before the picture is taken; the same in every run
            xdo("keydown", "F3")
            xdo("key", "a")
            xdo("keyup", "F3")
            time.sleep(3)
            # F3+D: vanilla's "clear chat", so F3+A's "Reloading all chunks" line (whose fade-out depends on how long the
            # steady-shot wait takes) is in no screenshot; the same in every run (package 2: a vanilla run once caught
            # it faded and the others not)
            xdo("keydown", "F3")
            xdo("key", "d")
            xdo("keyup", "F3")
            time.sleep(1)
        WAITS.clear()
        shot = os.path.join(out, "shots", sid + ".png")
        entry["shotStart"] = time.strftime("%H:%M:%S", time.gmtime())
        entry["steadyAfter"] = steady_shot(shot)
        entry["shotEnd"] = time.strftime("%H:%M:%S", time.gmtime())
        entry["shot"] = os.path.exists(shot)
        # extra fixed points (package 2): commands to the server, then a screenshot named <scene>.<name>, the same in
        # every run; the Quicksilver bench afterwards sets the scene up again from scratch
        for extra in sc.get("ciShots", []):
            for cmd in extra["commands"]:
                send(cmd)
            time.sleep(3)
            p = os.path.join(out, "shots", sid + "." + extra["name"] + ".png")
            entry.setdefault("extraShots", {})[extra["name"]] = steady_shot(p)
        # package 6: far entity LOD shots, Quicksilver runs only (not the measure runs: their modules are off). Each
        # turns LOD on with a client command, takes the shot <scene>.<name>, and turns it off again; compare.py checks
        # them against the stored references in ci/references (LOD has no vanilla picture to match).
        if mode == "quicksilver" and os.environ.get("RUN", "").startswith("quicksilver"):
            for extra in sc.get("ciLodShots", []):
                for cmd in extra["commands"]:
                    send(cmd)
                chat("quicksilver lod on")
                time.sleep(2)
                xdo("keydown", "F3")
                xdo("key", "d")
                xdo("keyup", "F3")
                time.sleep(2)
                p = os.path.join(out, "shots", sid + "." + extra["name"] + ".png")
                entry.setdefault("lodShots", {})[extra["name"]] = steady_shot(p)
                chat("quicksilver lod off")
                time.sleep(2)
                xdo("keydown", "F3")
                xdo("key", "d")
                xdo("keyup", "F3")
                time.sleep(1)
        # package 13: dynamic lights shots, Quicksilver client runs only (not the measure runs: their switches stay off).
        # Each sends its commands to the server, switches the lights on at its level with the client command, takes the
        # shot <scene>.<name>; the setting goes back off after the scene's last one. compare.py checks them against the
        # stored references in ci/references (lights have no vanilla picture to match).
        if mode == "quicksilver" and os.environ.get("RUN", "").startswith("quicksilver") and sc.get("ciLightShots"):
            for extra in sc["ciLightShots"]:
                for cmd in extra["commands"]:
                    send(cmd)
                # the same view with the lights off first (what the lit shot must differ from)
                chat("quicksilver speed option.dynamic-lights off")
                time.sleep(2)
                xdo("keydown", "F3")
                xdo("key", "d")
                xdo("keyup", "F3")
                time.sleep(2)
                p = os.path.join(out, "shots", sid + "." + extra["name"] + "_unlit.png")
                entry.setdefault("lightShots", {})[extra["name"] + "_unlit"] = steady_shot(p)
                chat("quicksilver speed option.dynamic-lights " + extra["level"])
                time.sleep(2)
                xdo("keydown", "F3")
                xdo("key", "d")
                xdo("keyup", "F3")
                time.sleep(2)
                p = os.path.join(out, "shots", sid + "." + extra["name"] + ".png")
                entry.setdefault("lightShots", {})[extra["name"]] = steady_shot(p)
            chat("quicksilver speed option.dynamic-lights off")
            time.sleep(2)
            xdo("keydown", "F3")
            xdo("key", "d")
            xdo("keyup", "F3")
            time.sleep(1)
        # package 11: pixel art shots, Quicksilver client runs only (not the measure runs: their switches stay off). Each
        # sends its commands (server commands; "#client <command>" for a client command), switches the look to pixel art,
        # takes the shot <scene>.<name> and switches it back to Normal; compare.py checks them against the stored
        # references in ci/references (pixel art has no vanilla picture to match). "resize": before the shot, the
        # window is resized three times and back (the look's targets follow; CI's leak check reads the log).
        if mode == "quicksilver" and os.environ.get("RUN", "").startswith("quicksilver") and sc.get("ciPixelShots"):
            for extra in sc["ciPixelShots"]:
                for cmd in extra.get("commands", []):
                    if cmd.startswith("#client "):
                        chat(cmd[8:])
                        time.sleep(2)
                    else:
                        send(cmd)
                if extra.get("commands"):
                    time.sleep(3)
                chat("quicksilver speed option.look pixel-art")
                time.sleep(2)
                if extra.get("resize"):
                    # the game's window: every visible window the size of the screen (SDL's title is not always in
                    # WM_NAME, so it is found by its size; Xvfb runs no window manager)
                    win = []
                    for wid in subprocess.run(["xdotool", "search", "--onlyvisible", "--name", ""], capture_output=True, text=True).stdout.split():
                        geo = subprocess.run(["xdotool", "getwindowgeometry", wid], capture_output=True, text=True).stdout
                        if "1280x720" in geo:
                            win.append(wid)
                    entry.setdefault("pixelResize", {})["windows"] = len(win)
                    for w, h in ((960, 540), (1100, 620), (800, 600), (1280, 720)):
                        for wid in win:
                            xdo("windowsize", "--sync", wid, str(w), str(h))
                        time.sleep(3)
                    for wid in win:
                        xdo("windowmove", wid, "0", "0")
                    time.sleep(2)
                    # Xvfb has no window manager, and the game may not follow an X resize there: the look's own resize
                    # test makes its targets for five window sizes in turn (its log lines name them; compare.py counts
                    # the sizes and the GPU objects left)
                    chat("quicksilver pixelart resizetest")
                    time.sleep(8)
                xdo("keydown", "F3")
                xdo("key", "d")
                xdo("keyup", "F3")
                time.sleep(2)
                p = os.path.join(out, "shots", sid + "." + extra["name"] + ".png")
                entry.setdefault("pixelShots", {})[extra["name"]] = steady_shot(p)
                chat("quicksilver speed option.look normal")
                time.sleep(2)
                for cmd in extra.get("after", []):
                    if cmd.startswith("#client "):
                        chat(cmd[8:])
                        time.sleep(2)
                    else:
                        send(cmd)
                xdo("keydown", "F3")
                xdo("key", "d")
                xdo("keyup", "F3")
                time.sleep(1)
        # package 14: the shader look's shots (and light glow's), Quicksilver client runs only. Each runs its commands
        # (server commands; "#client <command>" a client command; "#wait N"), sets the look to its level (off, fast,
        # fancy; a change re-meshes the world) and takes the shot <scene>.<name>; compare.py checks them against stored
        # references (the look has no vanilla picture to match), their "vs" shot, the pixel-lock and leaf-gap checks.
        # "ciShaderAfter" puts everything back for the scenes after it.
        if mode == "quicksilver" and os.environ.get("RUN", "").startswith("quicksilver") and "2p" not in os.environ.get("RUN", "") and sc.get("ciShaderShots"):
            level = None
            for extra in sc["ciShaderShots"]:
                for cmd in extra.get("commands", []):
                    if cmd.startswith("#client "):
                        chat(cmd[8:])
                        time.sleep(2)
                    else:
                        send(cmd)
                if extra.get("level", "off") != level:
                    level = extra.get("level", "off")
                    chat("quicksilver speed option.shader " + level)
                    time.sleep(3)
                time.sleep(float(extra.get("settle", 3)))
                xdo("keydown", "F3")
                xdo("key", "d")
                xdo("keyup", "F3")
                time.sleep(2)
                p = os.path.join(out, "shots", sid + "." + extra["name"] + ".png")
                # a shot with moving water or plants never holds still: kept after a few tries (as the animated scenes)
                entry.setdefault("shaderShots", {})[extra["name"]] = steady_shot(p, tries=int(extra.get("tries", 2)))
            chat("quicksilver speed option.shader off")
            time.sleep(3)
            for cmd in sc.get("ciShaderAfter", []):
                if cmd.startswith("#client "):
                    chat(cmd[8:])
                    time.sleep(2)
                else:
                    send(cmd)
            xdo("keydown", "F3")
            xdo("key", "d")
            xdo("keyup", "F3")
            time.sleep(1)
        # package 12: far terrain steps, Quicksilver client runs only (the measure runs keep every switch off). Each step is a
        # server command, "#client <command>", "#wait <s>", or: "#far <chunks>|off" (sets far terrain and, when on, waits
        # for its "settled" line: every wanted tile made and copied in), "#shot <name>" (a steady shot <scene>.<name>),
        # "#mark on|off" (the hand-over band painted, for the seam check), "#probe <x> <z>" (what far terrain holds there,
        # logged). compare.py checks the shots against stored Quicksilver references, the seam, and the probes' lines.
        if mode == "quicksilver" and os.environ.get("RUN", "").startswith(("quicksilver", "far-")) and sc.get("ciFarSteps"):
            far_log = []
            for step in sc["ciFarSteps"]:
                if step.startswith("#far "):
                    v = step[5:].strip()
                    chat(f"quicksilver speed option.far-terrain {v}")
                    time.sleep(2)
                    if v != "off":
                        before = open(latest, errors="replace").read().count("Quicksilver far terrain: settled") if os.path.exists(latest) else 0
                        t0 = time.time()
                        chat("quicksilver far wait")
                        ok = False
                        while time.time() - t0 < 270:
                            time.sleep(2)
                            text = open(latest, errors="replace").read() if os.path.exists(latest) else ""
                            if text.count("Quicksilver far terrain: settled") > before:
                                ok = True
                                break
                            if text.count("Quicksilver far terrain: not settled") > 0 and time.time() - t0 > 245:
                                break
                        far_log.append({"step": step, "settled": ok, "seconds": round(time.time() - t0, 1)})
                elif step.startswith("#shot "):
                    name = step[6:].strip()
                    xdo("keydown", "F3")
                    xdo("key", "d")
                    xdo("keyup", "F3")
                    time.sleep(2)
                    p = os.path.join(out, "shots", sid + "." + name + ".png")
                    far_log.append({"step": step, "steady": steady_shot(p)})
                elif step.startswith("#mark "):
                    chat(f"quicksilver far mark {step[6:].strip()}")
                    time.sleep(2)
                elif step.startswith("#probe "):
                    chat(f"quicksilver far {step[1:].strip()}")
                    time.sleep(1.5)
                elif step.startswith("#client "):
                    chat(step[8:])
                    time.sleep(2)
                elif step.startswith("#fly "):
                    # package 12c: "#fly <vx> <vz> <seconds> [<status every s>]": the player moved at vx, vz blocks a
                    # second (elytra speed is about 30) by server teleports four times a second, far terrain's status
                    # logged every so often (tiles, memory, frames), then once at the end
                    parts = step.split()
                    vx, vz, secs = float(parts[1]), float(parts[2]), float(parts[3])
                    every = float(parts[4]) if len(parts) > 4 else 60.0
                    t0 = time.time()
                    last = t0
                    next_status = t0 + 20
                    while time.time() - t0 < secs:
                        time.sleep(0.25)
                        now = time.time()
                        dt, last = now - last, now
                        # by the time passed (a status line's typing takes a few seconds), so the speed holds
                        console.write(f"execute as @a at @s run tp @s ~{vx * dt:.2f} ~ ~{vz * dt:.2f}\n")
                        if now >= next_status:
                            next_status += every
                            chat("quicksilver far status")
                    chat("quicksilver far status")
                    far_log.append({"step": step, "seconds": round(time.time() - t0, 1)})
                elif step.startswith("#find "):
                    # package 12c: "#find <kind> [dimension]": far terrain looks for a snowy peak, a forest's edge or a
                    # shore 300-900 blocks away (ci: the report's views) and the player is put at the viewpoint it logs
                    parts = step.split()
                    kind = parts[1]
                    dim = parts[2] if len(parts) > 2 else "minecraft:overworld"
                    before = open(latest, errors="replace").read().count(f"Quicksilver far terrain find {kind}:") if os.path.exists(latest) else 0
                    chat(f"quicksilver far find {kind}")
                    found = None
                    for _ in range(30):
                        time.sleep(1)
                        text = open(latest, errors="replace").read() if os.path.exists(latest) else ""
                        hits = re.findall(rf"Quicksilver far terrain find {kind}: ([^\n]*)", text)
                        if len(hits) > before:
                            found = hits[-1].strip()
                            break
                    far_log.append({"step": step, "found": found})
                    if found and not found.startswith("none"):
                        x, y, z, yaw, pitch = found.split()[:5]
                        send(f"execute in {dim} run tp @a {x} {y} {z} {yaw} {pitch}")
                elif step.startswith("#settle"):
                    # package 12c: "#settle": waits (up to 270 s) for far terrain to settle where it is now, recording
                    # how long that took (after a teleport, a dimension change, a relog)
                    # (review) the teleport or dimension change before it reaches the client first, and its new session
                    # starts: asked at once, the old session answered settled
                    time.sleep(6)
                    before = open(latest, errors="replace").read().count("Quicksilver far terrain: settled") if os.path.exists(latest) else 0
                    t0 = time.time() - 6
                    chat("quicksilver far wait")
                    ok = False
                    while time.time() - t0 < 276:
                        time.sleep(1)
                        text = open(latest, errors="replace").read() if os.path.exists(latest) else ""
                        if text.count("Quicksilver far terrain: settled") > before:
                            ok = True
                            break
                    far_log.append({"step": step, "settled": ok, "seconds": round(time.time() - t0, 1)})
                else:
                    send(step)
            entry["farSteps"] = far_log
            xdo("keydown", "F3")
            xdo("key", "d")
            xdo("keyup", "F3")
            time.sleep(1)
        # seconds each shot waited for Quicksilver's upload queue; -1: timed out (compare.py fails on it)
        entry["uploadWaits"] = list(WAITS)
        if screen:
            # every run closes the scene's screen the same way before going on
            xdo("key", "Escape")
            time.sleep(1.5)
            xdo("mousemove", "640", "360")
        if mode == "quicksilver":
            start = os.path.getsize(latest) if os.path.exists(latest) else 0
            xdo("key", "slash")
            time.sleep(1.5)
            xdo("type", "--delay", "40", f"quicksilver bench {sid} {bench_seconds} confirm")
            time.sleep(0.5)
            xdo("key", "Return")
            waits = sum(float(c[6:]) for c in sc["setup"] if c.startswith("#wait "))
            budget = time.time() + waits + sc.get("settleSeconds", 20) + int(bench_seconds) + 240
            # package A: the speed bench's windows come first in the speed runs (about a minute per switch, more while
            # the world meshes again)
            if os.environ.get("RUN", "").startswith("speed-") and sc.get("speedAb"):
                budget += 120 + 150 * len(sc["speedAb"])
                # package 12: far terrain's first pass before its first "on" round
                # (package 12c: each far terrain distance and far profile has its own first pass)
                budget += 300 * sum(1 for a in sc["speedAb"] if "option.far-terrain" in a)
            pressed = 0.0
            result = "timeout"
            while time.time() < budget:
                time.sleep(2)
                # the game rolls latest.log over at midnight: a file shorter than where this bench started is a new one
                if os.path.getsize(latest) < start:
                    start = 0
                with open(latest, errors="replace") as f:
                    f.seek(start)
                    tail = f.read()
                # the scene's screen key (or chat command) once the bench waits for it; again every 15 s while the bench
                # still waits (package 7: one measure run's chat key press was lost and the bench gave up)
                waiting = f"QUICKSILVER BENCH WAITING FOR SCREEN scene={sid}" in tail and f"QUICKSILVER BENCH MEASURING scene={sid}" not in tail
                if screen and (screen.get("ciKey") or screen.get("ciChat")) and waiting and time.time() >= pressed:
                    time.sleep(1)
                    if screen.get("ciKey"):
                        xdo("key", screen["ciKey"])
                    else:
                        chat(screen["ciChat"])
                    pressed = time.time() + 15
                if f"QUICKSILVER BENCH END scene={sid}" in tail:
                    result = "done"
                    break
                if f"QUICKSILVER BENCH ABORTED scene={sid}" in tail:
                    result = "aborted"
                    break
            entry["bench"] = result
            print(f"scene {sid}: bench {result}", flush=True)
            time.sleep(3)
        summary.append(entry)
    with open(os.path.join(out, "drive-" + "-".join(ids) + ".json"), "w") as f:
        json.dump(summary, f, indent=2)


if __name__ == "__main__":
    main()
