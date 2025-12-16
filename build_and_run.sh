#!/bin/bash

# Compile and run in one command
echo "=== Compiling ==="
./compile.sh

if [ $? -eq 0 ]; then
    echo ""
    echo "=== Running ==="
    ./run.sh
fi

