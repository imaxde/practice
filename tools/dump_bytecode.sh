#!/usr/bin/env bash
set -euo pipefail

JAVAP=${JAVAP:-/home/crbsnana/.jdks/jdk-21.0.6+7/bin/javap}

OUT=results/dumps/bytecode
rm -rf "$OUT"
mkdir -p "$OUT"

if [ ! -d build/classes/kotlin/main ]; then
    echo "Build first: ./gradlew compileKotlin"
    exit 1
fi

for class_file in $(find build/classes/kotlin/main -name "*.class" | sort); do
    rel=${class_file#build/classes/kotlin/main/}
    rel=${rel%.class}
    out_file="$OUT/${rel//\//_}.txt"
    "$JAVAP" -c -p -v "$class_file" > "$out_file" 2>&1 || true
done

count=$(find "$OUT" -name "*.txt" | wc -l)
echo "Done. $count bytecode dump files in $OUT"
