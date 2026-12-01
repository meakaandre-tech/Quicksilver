#!/usr/bin/env python3
"""Main fix (2026-12-01): the speed probe's report (a quick run with [speed-probe] in the commit message).

usage: speed-probe.py RESULTS_DIR REPORT_DIR

A probe run plays one speed job (shard 4 unless [speed-probe:N]) of each speed profile several times, each copy on its
own runner (core-speed-old-r1 ... -r4), to show how much a speed gate's reading moves between GitHub's runners (they
differ in CPU; the old-GPU and full profiles draw with llvmpipe, on the CPU). Writes REPORT_DIR/speed-probe.md and
speed-probe.json: every switch's on/off frame time by copy, with the copy's CPU, and per switch the spread (lowest,
median, highest) over the copies; each gate in ci/speed-gates.json that the probed switches have is checked on every
copy. Exit 1 when a copy failed a gate or produced nothing.
"""
import glob
import json
import os
import re
import statistics
import sys


def main():
    res, rep = sys.argv[1], sys.argv[2]
    os.makedirs(rep, exist_ok=True)
    gates = json.load(open("ci/speed-gates.json"))["gates"]
    rows, spread, failures = [], {}, []
    copies = sorted(d for d in glob.glob(os.path.join(res, "core-speed-*-r*")) if os.path.isdir(d))
    if not copies:
        failures.append("no probe copy produced results")
    for d in copies:
        m = re.search(r"core-(speed-[a-z]+)-r(\d+)$", d)
        if not m:
            continue
        run, copy = m.group(1), int(m.group(2))
        files = sorted(glob.glob(os.path.join(d, "speed", "*.json")))
        if not files:
            failures.append(f"{run} copy {copy}: no speed results")
            continue
        for f in files:
            j = json.load(open(f))
            for p in j.get("problems", []):
                failures.append(f"{run} copy {copy} {j['scene']}: {p}")
            for e in j.get("ab", []):
                fm = e["medians"]["frameMsAvg"]
                key = (run, j["scene"], e["setting"], e["onValue"], e.get("with"))
                rows.append({"run": run, "copy": copy, "cpu": j.get("cpu", "not recorded"), "scene": j["scene"], "setting": e["setting"],
                             "onValue": e["onValue"], "with": e.get("with"), "rounds": e.get("rounds"), "onOverOff": fm["onOverOff"],
                             "roundRatios": fm.get("roundRatios"), "offMs": fm["off"], "onMs": fm["on"]})
                spread.setdefault(key, []).append(fm["onOverOff"])
                for g in gates:
                    if g["scene"] != j["scene"] or g["setting"] != e["setting"] or run not in g["runs"] or g.get("metric") != "frameMsAvg":
                        continue
                    if "onValue" in g and g["onValue"] != e["onValue"] or g.get("with") != e.get("with") or g.get("value") == "on":
                        continue
                    v = fm["onOverOff"]
                    if ("max" in g and v > g["max"]) or ("min" in g and v < g["min"]):
                        failures.append(f"{run} copy {copy} ({j.get('cpu')}): gate {g['setting']}={e['onValue']} {j['scene']}: {v} not within {g.get('max', g.get('min'))}")
    lines = ["# Speed probe\n", "Each copy is one speed job on its own runner; on/off is frame time, from the rounds' own ratios"
             " (geometric mean without the highest and lowest from five rounds on, else the median).\n",
             "## Spread over the copies\n", "| run | scene | switch | copies | lowest | median | highest |", "|---|---|---|---|---|---|---|"]
    for (run, scene, setting, on, with_), vals in sorted(spread.items(), key=lambda kv: (kv[0][0], kv[0][1], kv[0][2], kv[0][3], str(kv[0][4]))):
        name = f"{setting}={on}" + (f" (with {with_})" if with_ else "")
        lines.append(f"| {run} | {scene} | {name} | {len(vals)} | {min(vals)} | {round(statistics.median(vals), 4)} | {max(vals)} |")
    lines += ["", "## Every copy\n", "| run | copy | CPU | scene | switch | rounds | on/off | round ratios | off ms | on ms |",
              "|---|---|---|---|---|---|---|---|---|---|"]
    for r in sorted(rows, key=lambda r: (r["run"], r["scene"], r["setting"], r["onValue"], str(r["with"]), r["copy"])):
        name = f"{r['setting']}={r['onValue']}" + (f" (with {r['with']})" if r["with"] else "")
        lines.append(f"| {r['run']} | {r['copy']} | {r['cpu']} | {r['scene']} | {name} | {r['rounds']} | {r['onOverOff']} | {r['roundRatios']} | {r['offMs']} | {r['onMs']} |")
    lines += ["", "## Probe failures\n"]
    lines += [f"- {f}" for f in failures] if failures else ["none"]
    open(os.path.join(rep, "speed-probe.md"), "w").write("\n".join(lines) + "\n")
    json.dump(rows, open(os.path.join(rep, "speed-probe.json"), "w"), indent=1)
    print("\n".join(lines))
    sys.exit(1 if failures else 0)


if __name__ == "__main__":
    main()
