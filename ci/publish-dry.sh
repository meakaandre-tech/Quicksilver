#!/bin/bash
# Beta (2026-12-01): CI's dry run of .github/workflows/publish.yml (no upload, no network): the version type each kind of
# tag gets; for this commit's own tag (v<mod_version>) that the tag matches, that CHANGELOG.md has its entry, the jar's
# name and fabric.mod.json version, and the Modrinth JSON it would send (version type and number). Exit 1 on a mismatch.
set -u
fail=0
check() { if [ "$2" = "$3" ]; then echo "ok: $1 = $3"; else echo "FAIL: $1 = $2, expected $3"; fail=1; fi; }
check "type of v1.0.0-beta.1" "$(bash ci/publish-type.sh v1.0.0-beta.1)" beta
check "type of v1.0.0-alpha.2" "$(bash ci/publish-type.sh v1.0.0-alpha.2)" alpha
check "type of v1.0.0" "$(bash ci/publish-type.sh v1.0.0)" release
check "type of v1.2.0-rc.1" "$(bash ci/publish-type.sh v1.2.0-rc.1)" beta
check "type of v1.0.0+26.3" "$(bash ci/publish-type.sh v1.0.0+26.3)" release
mod=$(grep '^mod_version' gradle.properties | sed 's/.*= *//')
mc=$(grep '^minecraft_version' gradle.properties | sed 's/.*= *//')
tag="v$mod"
want=release
case "$mod" in *-alpha*) want=alpha;; *-*) want=beta;; esac
type=$(bash ci/publish-type.sh "$tag")
check "type of this version's tag $tag" "$type" "$want"
entry=$(awk -v v="$mod" '$0 ~ "^## "v"( |$)" {f=1; next} f && /^## / {exit} f {print}' CHANGELOG.md)
if [ -z "$(echo "$entry" | tr -d '[:space:]')" ]; then echo "FAIL: CHANGELOG.md has no '## $mod' entry"; fail=1; else echo "ok: CHANGELOG.md has '## $mod'"; fi
printf '%s\n' "$entry" > /tmp/dry-changelog.md
jar="build/libs/quicksilver-$mod+$mc.jar"
if [ -f "$jar" ]; then echo "ok: $jar built"; else echo "FAIL: $jar not built ($(ls build/libs 2>/dev/null | tr '\n' ' '))"; fail=1; fi
if [ -f "build/libs/quicksilver-bench-$mod+$mc.jar" ]; then echo "ok: the bench jar is quicksilver-bench-$mod+$mc.jar"; else echo "FAIL: no quicksilver-bench-$mod+$mc.jar"; fail=1; fi
v=$(unzip -p "$jar" fabric.mod.json 2>/dev/null | python3 -c 'import json,sys; print(json.load(sys.stdin)["version"])' 2>/dev/null)
check "fabric.mod.json version" "$v" "$mod+$mc"
data=$(VERSION="$mod" MC="$mc" VERSION_TYPE="$type" NUMBER="$mod+$mc" PROJECT=P FABRIC_API=F MODMENU=M SODIUM=S IRIS=I CHANGELOG=/tmp/dry-changelog.md python3 -I ci/publish-data.py)
check "Modrinth version_type" "$(echo "$data" | python3 -c 'import json,sys; print(json.load(sys.stdin)["version_type"])')" "$want"
check "Modrinth version_number" "$(echo "$data" | python3 -c 'import json,sys; print(json.load(sys.stdin)["version_number"])')" "$mod+$mc"
# publish.yml must take the type from ci/publish-type.sh and send it (not a fixed "release")
grep -q 'ci/publish-type.sh' .github/workflows/publish.yml && grep -q 'ci/publish-data.py' .github/workflows/publish.yml \
  && ! grep -q '"version_type": "release"' .github/workflows/publish.yml && echo "ok: publish.yml uses ci/publish-type.sh and ci/publish-data.py" \
  || { echo "FAIL: publish.yml doesn't use ci/publish-type.sh and ci/publish-data.py"; fail=1; }
exit $fail
