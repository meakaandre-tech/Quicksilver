# Beta bench results

Players' `/qs bench` results from the public beta (1.0.0-beta.1 on), read from the
[Bench result](https://github.com/meakaandre-tech/Quicksilver/issues?q=label%3A%22bench+result%22) issues. One row per
issue and run. FPS is the scene's average, "1%" its 1% low FPS, ">50" the frames over 50 ms (of about 60 s).

## Machines

| # | issue | CPU | GPU | driver, API | RAM / max heap | OS | window | settings | other mods |
|---|---|---|---|---|---|---|---|---|---|

## Results

| # | issue | run | flythrough FPS / 1% / >50 | spawn | water_glass | nether | mobs |
|---|---|---|---|---|---|---|---|

`run`: Quicksilver (its version), vanilla (the bench jar) or Sodium (the bench jar next to Sodium, its version).

## Notes

| # | issue | anything odd (the reporter's words, short) | follow-up |
|---|---|---|---|

## How the lead chat fills this in

1. List the issues with the label: `gh issue list -R meakaandre-tech/Quicksilver --label "bench result" --state all
   --limit 200 --json number,title,createdAt`. Take the ones newer than the last `issue` in the tables.
2. Read each: `gh issue view <n> -R meakaandre-tech/Quicksilver --json body --jq .body`. The form's sections are
   "Bench summary (Quicksilver)", "Same bench without Quicksilver (optional)", "Same bench with Sodium (optional)" and
   "Anything odd?".
3. Each summary starts with `Quicksilver bench summary (format 1)`. Skip a summary that doesn't (ask in the issue for
   the whole file). Its lines: `quicksilver`, `minecraft`, `settings`, `os`, `cpu`, `gpu`, `driver`, `ram`, `window`,
   one line per scene (`  <scene>: <FPS> | <1% low> | <frames over 50 ms> (of <frames> frames)`), `other mods`.
4. Give each new machine the next `#` (the same `#` again when one person posts the same machine twice) and add a
   Machines row from the Quicksilver summary. Add one Results row per summary (Quicksilver, vanilla, Sodium), and a
   Notes row when "Anything odd?" says something.
5. Check before adding: the `minecraft` line is 26.3; the `quicksilver` line is a beta version (or "not installed" for
   the vanilla and Sodium runs); all five scenes have numbers. A summary with other mods that change rendering
   (Sodium next to Quicksilver can't happen: Quicksilver turns itself off) gets a note instead of a row.
6. Copy no username, world name or anything else personal from the issue into this file (the summary has none).
7. After adding rows: answer each issue with one line ("Thanks, added as machine #N"), and label it `added` (create the
   label once if it isn't there). Bugs found in "Anything odd?" become their own Bug report issues, linked from Notes.
8. When there are at least five machines, add a short "What it shows" section under Results: where Quicksilver is
   ahead of vanilla and Sodium, where behind, and on which GPUs 1% lows stay above 30 FPS.
