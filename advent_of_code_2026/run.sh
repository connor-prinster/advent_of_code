#!/usr/bin/env bash
# Usage: ./run.sh 3        -> runs day03 against input.txt
#        ./run.sh 3 test   -> runs day03 against test_input.txt
set -euo pipefail
cd "$(dirname "$0")"
n=$(printf "%02d" "$1"); shift
exec kotlin "day$n/Day$n.main.kts" "$@"
