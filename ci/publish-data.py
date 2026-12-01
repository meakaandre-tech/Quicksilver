#!/usr/bin/env python3
"""Beta (2026-12-01): the JSON .github/workflows/publish.yml sends to Modrinth with the jar (one place, so CI's dry run,
ci/publish-dry.sh, checks the same thing). Reads VERSION, MC, VERSION_TYPE, PROJECT, FABRIC_API, MODMENU, SODIUM, IRIS,
NUMBER and CHANGELOG (a file) from the environment; prints the JSON."""
import json
import os

if os.environ["VERSION_TYPE"] not in ("release", "beta", "alpha"):
    raise SystemExit("unknown version type " + os.environ["VERSION_TYPE"])
print(json.dumps({
    "name": "Quicksilver %s for %s" % (os.environ["VERSION"], os.environ["MC"]),
    "version_number": os.environ["NUMBER"],
    "changelog": open(os.environ.get("CHANGELOG", "/tmp/changelog.md")).read().strip(),
    "dependencies": [{"project_id": os.environ["FABRIC_API"], "dependency_type": "required"},
                     {"project_id": os.environ["MODMENU"], "dependency_type": "optional"},
                     {"project_id": os.environ["SODIUM"], "dependency_type": "incompatible"},
                     {"project_id": os.environ["IRIS"], "dependency_type": "incompatible"}],
    "game_versions": [os.environ["MC"]],
    "version_type": os.environ["VERSION_TYPE"],
    "loaders": ["fabric"],
    "featured": True,
    "project_id": os.environ["PROJECT"],
    "file_parts": ["file"],
    "primary_file": "file",
}))
