#!/usr/bin/env bash
set -euo pipefail
if command -v mvn >/dev/null 2>&1; then
  mvn spring-boot:run
elif command -v docker >/dev/null 2>&1; then
  echo "Maven not found; starting the app with Docker + MySQL instead."
  docker compose up --build
else
  echo "Install Maven (macOS: brew install maven) or Docker Desktop, then run this script again." >&2
  exit 1
fi
