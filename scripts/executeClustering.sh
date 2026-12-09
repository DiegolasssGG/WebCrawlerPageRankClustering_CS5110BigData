#!/bin/bash

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

if [ "$PWD" != "$SCRIPT_DIR" ]; then
  echo "Error: Run this script from its own directory: $SCRIPT_DIR" >&2
  exit 1
fi

java -cp "..:../project/lib/*" project.ExecuteClustering "$1"
