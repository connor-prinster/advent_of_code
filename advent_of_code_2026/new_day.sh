#!/usr/bin/env bash
# Usage: ./new_day.sh 3   -> creates day03/ with Day03.main.kts, input.txt, test_input.txt
set -euo pipefail
cd "$(dirname "$0")"
n=$(printf "%02d" "$1")
d="day$n"
[ -e "$d" ] && { echo "$d already exists"; exit 1; }
mkdir "$d"
cp template.main.kts "$d/Day$n.main.kts"
touch "$d/input.txt" "$d/test_input.txt"
echo "Created $d/ — paste your puzzle input into $d/input.txt"
