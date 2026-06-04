#!/usr/bin/env bash
set -euo pipefail

JIT=${1:-c2}
OUT=results/jmh
mkdir -p "$OUT"

case "$JIT" in
    c2)
        JAVA_CMD=${JAVA_HOME_C2:-/usr/lib/jvm/java-21-openjdk}/bin/java
        ;;
    graal)
        JAVA_CMD=${JAVA_HOME_GRAAL:-/opt/graalvm-ce-java21-21.0.2}/bin/java
        ;;
    *)
        echo "Usage: $0 {c2|graal}"
        exit 1
        ;;
esac

if [ ! -f build/jmh-benchmarks.jar ]; then
    echo "Build first: ./gradlew jmhJar"
    exit 1
fi

echo "Running JMH under $JIT ($JAVA_CMD)..."
taskset -c 0 "$JAVA_CMD" \
    -Xmx2g -Xms2g \
    -XX:+UseG1GC \
    -XX:-TieredCompilation \
    -jar build/jmh-benchmarks.jar \
    -rf json -rff "$OUT/$JIT.json"

echo "Done. Results in $OUT/$JIT.json"
