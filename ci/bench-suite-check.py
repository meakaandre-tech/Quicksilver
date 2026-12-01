#!/usr/bin/env python3
"""Beta (2026-12-01): checks the no-scene bench run (ci/bench-suite-run.sh, RUN=bench-suite).

usage: bench-suite-check.py RESULTS_DIR REPORT_DIR

Passes when: the set ran to its end (its END line, no ABORTED line, no crash report); it asked for confirm first (the
no-argument command's reply names the scenes and the time); one summary file was written and holds exactly the lines
README.md lists, five scenes with numbers, and nothing personal (the CI player's name, the worlds' names, an IP address,
a path); the chat line names the file and has the copy button; the temporary world is gone after leaving it; the decoy
world (never opened) is byte for byte as before; the world the player was in (ci-sp) is still there; no other world
appeared. Writes REPORT_DIR/bench-suite.md. Exit 1 on a failure, or when the run is missing while expected.
"""
import glob
import os
import re
import sys

SCENES = ["flythrough", "spawn", "water_glass", "nether", "mobs"]
KEYS = ["quicksilver", "minecraft", "settings", "os", "cpu", "gpu", "driver", "ram", "window", "scenes", "other mods"]
PERSONAL = ["QuicksilverCI", "ci-sp", "decoy", "quicksilver-bench-temporary", "Quicksilver bench (temporary)", "/home/", "runner"]
IP = re.compile(r"\b\d{1,3}\.\d{1,3}\.\d{1,3}\.\d{1,3}\b")


def main():
    res, rep = sys.argv[1], sys.argv[2]
    os.makedirs(rep, exist_ok=True)
    d = os.path.join(res, "core-bench-suite")
    expected = os.environ.get("CI_EXTRA_RUNS") is not None and "bench-suite" in os.environ.get("CI_EXTRA_RUNS", "").split()
    lines, failures = ["# No-scene bench (/qs bench, beta)\n"], []
    if not os.path.isdir(d):
        if expected:
            failures.append("the bench-suite run produced nothing")
        lines.append("No bench-suite run in this run.\n")
        return finish(rep, lines, failures)
    log = open(os.path.join(d, "client-1.log"), errors="replace").read() if os.path.exists(os.path.join(d, "client-1.log")) else ""
    result = open(os.path.join(d, "result.txt")).read().strip() if os.path.exists(os.path.join(d, "result.txt")) else "result=missing"
    lines.append(f"Run: {result}\n")
    if result != "result=done":
        failures.append(f"the set did not finish ({result})")
    if "QUICKSILVER BENCH SUITE ABORTED" in log:
        failures.append("the set stopped: " + re.search(r"QUICKSILVER BENCH SUITE ABORTED: ([^\n]*)", log).group(1))
    if glob.glob(os.path.join(d, "client-crash-reports", "*")):
        failures.append("a crash report was written")
    asked = re.search(r"QUICKSILVER BENCH SUITE ASKED ([^\n]*)", log)
    if not asked or "To start: /qs bench confirm" not in asked.group(1) or not all(sid in asked.group(1) for sid in SCENES) or "minutes" not in asked.group(1):
        failures.append("the no-argument command's reply (scenes, time, confirm) is not in the log")
    if "deleted the temporary world quicksilver-bench-temporary (left behind by an earlier session)" not in log:
        failures.append("the temporary world left behind before the start (with its marker) was not deleted at start-up")
    notes = re.findall(r"QUICKSILVER BETA NOTE ([^\n]*)", log)
    if len(notes) != 1 or "Run /qs bench and share the result" not in notes[0] or "template=bench-result.yml" not in notes[0]:
        failures.append(f"the beta note was shown {len(notes)} times (expected once, with the form's link)")
    cfg = os.path.join(d, "quicksilver.properties")
    if not os.path.exists(cfg) or not re.search(r"^beta-note-shown=1\.0\.0-beta\.1\+26\.3$", open(cfg).read(), re.M):
        failures.append("the config doesn't record the beta note as shown for this version")
    for sid in SCENES:
        if f"QUICKSILVER BENCH END scene={sid}" not in log:
            failures.append(f"scene {sid} did not finish")
    summaries = sorted(glob.glob(os.path.join(d, "bench", "summary-*.txt")))
    if len(summaries) != 1:
        failures.append(f"{len(summaries)} summary files (expected 1)")
    else:
        text = open(summaries[0], encoding="utf-8").read()
        lines += ["Summary file:\n", "```", text.rstrip(), "```\n"]
        rows = text.splitlines()
        if not rows or rows[0] != "Quicksilver bench summary (format 1)":
            failures.append("the summary's first line is wrong")
        keys = [r.split(":", 1)[0] for r in rows[1:] if r and not r.startswith("  ")]
        keys = [k.split(" (")[0] for k in keys]
        if keys != KEYS:
            failures.append(f"the summary's lines are {keys}, expected {KEYS}")
        scene_rows = [r.split(":", 1)[0].strip() for r in rows if r.startswith("  ")]
        if scene_rows != SCENES:
            failures.append(f"the summary's scene lines are {scene_rows}, expected {SCENES}")
        for sid in SCENES:
            m = re.search(r"^  " + sid + r": (\d+\.\d) \| (\d+\.\d) \| (\d+) \(of (\d+) frames\)$", text, re.M)
            if not m:
                failures.append(f"no numbers for {sid} in the summary")
            elif float(m.group(1)) <= 0 or int(m.group(4)) <= 0:
                failures.append(f"{sid}: no frames measured")
        for p in PERSONAL:
            if p in text:
                failures.append(f"the summary holds '{p}' (personal: a name, a world, a path)")
        for ip in IP.findall(text):
            failures.append(f"the summary holds something like an IP address: {ip}")
        if "settings: preset " not in text:
            failures.append("the summary has no settings preset")
        name = os.path.basename(summaries[0])
        chat = re.search(r"QUICKSILVER BENCH SUITE CHAT ([^\n]*)", log)
        if not chat:
            failures.append("no chat line")
        else:
            c = chat.group(1)
            lines.append(f"Chat line: `{c}`\n")
            if name not in c or "[Copy to clipboard]" not in c:
                failures.append("the chat line doesn't name the file or has no copy button")
    if "QUICKSILVER BENCH SUITE deleted the temporary world" not in log:
        failures.append("the temporary world was not deleted after leaving it")
    after = open(os.path.join(d, "saves-after.txt")).read().split() if os.path.exists(os.path.join(d, "saves-after.txt")) else []
    before = open(os.path.join(d, "saves-before.txt")).read().split() if os.path.exists(os.path.join(d, "saves-before.txt")) else []
    lines.append(f"Saves before: {before}; after: {after}\n")
    if sorted(after) != sorted(before):
        failures.append(f"the saves folder changed: before {before}, after {after}")
    db = os.path.join(d, "decoy-before.txt")
    da = os.path.join(d, "decoy-after.txt")
    if not (os.path.exists(db) and os.path.exists(da)) or open(db).read() != open(da).read() or not open(db).read().strip():
        failures.append("the decoy world (never opened) changed")
    else:
        lines.append(f"Decoy world unchanged ({len(open(db).read().splitlines())} files, SHA-256 each).\n")
    return finish(rep, lines, failures)


def finish(rep, lines, failures):
    lines.append("## Failures\n")
    lines += [f"- {f}" for f in failures] if failures else ["none"]
    open(os.path.join(rep, "bench-suite.md"), "w").write("\n".join(lines) + "\n")
    print("\n".join(lines))
    sys.exit(1 if failures else 0)


if __name__ == "__main__":
    main()
