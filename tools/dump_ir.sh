#!/usr/bin/env bash
set -euo pipefail

KOTLINC=${KOTLINC:-/home/crbsnana/.local/opt/idea-IU-261.22158.277/plugins/Kotlin/kotlinc/bin/kotlinc}
JAVA_HOME_DIR=${JAVA_HOME:-/home/crbsnana/.jdks/jdk-21.0.6+7}
JAVA_HOME="$JAVA_HOME_DIR" "$KOTLINC" -version

OUT=results/dumps/ir
rm -rf "$OUT"
mkdir -p "$OUT"

declare -A SUSPEND_FILES
SUSPEND_FILES[suspend_fun/Fetch.kt]=1
SUSPEND_FILES[suspend_fun/Main.kt]=1

run_for() {
    local src="$1" phase="$2"
    local name pkg out_dir
    name=$(basename "$src" .kt)
    pkg=$(dirname "$src" | sed 's|src/main/kotlin/||' | tr '/' '.')
    out_dir="$OUT/${pkg//.//}/$name"
    mkdir -p "$out_dir"
    JAVA_HOME="$JAVA_HOME_DIR" "$KOTLINC" \
        -Xphases-to-dump-before="$phase" \
        -Xdump-directory="$out_dir" \
        "$src" -d /tmp/ir-out 2>/dev/null || true
}

for src in src/main/kotlin/*/*.kt; do
    rel=${src#src/main/kotlin/}
    echo "IR dump: $rel"
    run_for "$src" "ConstEvaluationLowering"
    if [[ -n "${SUSPEND_FILES[$rel]:-}" ]]; then
        run_for "$src" "AddContinuationLowering"
        run_for "$src" "JvmInlineCallableReferenceToLambdaPhase"
    else
        run_for "$src" "FileClassLowering"
    fi
done

count=$(find "$OUT" -name "*.ir" | wc -l)
echo "Done. $count IR dump files in $OUT"
