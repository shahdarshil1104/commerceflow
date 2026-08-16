#!/usr/bin/env bash
set -euo pipefail
if command -v mvn >/dev/null 2>&1; then
  mvn clean test
elif command -v docker >/dev/null 2>&1; then
  docker run --rm -v "$PWD":/app -w /app maven:3.9.9-eclipse-temurin-21 mvn clean test
else
  echo "Install Maven or Docker Desktop to run tests." >&2
  exit 1
fi
