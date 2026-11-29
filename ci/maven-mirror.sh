#!/usr/bin/env bash
# Installs ci/maven-mirror.gradle for every Gradle call on this runner (see that file).
mkdir -p ~/.gradle/init.d && cp "$(dirname "$0")/maven-mirror.gradle" ~/.gradle/init.d/maven-mirror.gradle
