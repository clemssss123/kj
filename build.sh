#!/usr/bin/env bash
set -e
if command -v gradle >/dev/null 2>&1; then gradle build; else echo 'Install Gradle or generate wrapper: gradle wrapper && ./gradlew build' && exit 1; fi
