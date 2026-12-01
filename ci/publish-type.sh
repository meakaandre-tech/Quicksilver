#!/bin/bash
# Beta (2026-12-01): the Modrinth version type ("release channel") for a tag: -alpha is an alpha, any other pre-release
# suffix (-beta, -rc, ...) a beta, a plain version a release (v1.0.0-beta.1 -> beta, v1.0.0-alpha.2 -> alpha,
# v1.2.0-rc.1 -> beta, v1.0.0 -> release). Used by .github/workflows/publish.yml, checked by ci/publish-dry.sh.
v="${1#v}"
v="${v%%+*}"
case "$v" in
  *-alpha*) echo alpha;;
  *-*) echo beta;;
  *) echo release;;
esac
