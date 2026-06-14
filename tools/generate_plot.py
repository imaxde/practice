# /// script
# requires-python = ">=3.13"
# dependencies = [
#     "matplotlib>=3.11.0",
#     "numpy>=2.4.6",
# ]
# ///
import json
import matplotlib.pyplot as plt
import numpy as np

# Load JMH results
with open("results/jmh/c2.json") as f:
    c2_data = json.load(f)
with open("results/jmh/graal.json") as f:
    graal_data = json.load(f)

# Extract N=100000 scores
benchmarks = [
    "data_class.DataClassBenchmark.dataClassEquals",
    "data_class.DataClassBenchmark.dataClassHashCode",
    "data_class.DataClassBenchmark.plainClassEquals",
    "data_class.DataClassBenchmark.plainClassHashCode",
    "sealed_class.SealedClassBenchmark.sealedHandle",
    "sealed_class.SealedClassBenchmark.plainHandle",
    "suspend_fun.SuspendFunBenchmark.suspendFetch",
    "suspend_fun.SuspendFunBenchmark.blockingFetch",
    "value_class.ValueClassBenchmark.unboxedSum",
    "value_class.ValueClassBenchmark.nullableSum",
    "value_class.ValueClassBenchmark.genericSum",
    "value_class.ValueClassBenchmark.plainSum",
]


def extract_score(data, bench_name):
    for item in data:
        if item["benchmark"] == bench_name and item["params"].get("n") == "100000":
            return item["primaryMetric"]["score"]
    return None


c2_scores = [extract_score(c2_data, b) for b in benchmarks]
graal_scores = [extract_score(graal_data, b) for b in benchmarks]

# Short names for labels
short_names = [
    "dataEquals",
    "dataHash",
    "plainEquals",
    "plainHash",
    "sealedWhen",
    "plainWhen",
    "suspend",
    "blocking",
    "unboxed",
    "nullable",
    "generic",
    "plainSum",
]

# Create figure
fig, ax = plt.subplots(figsize=(10, 6))

x = np.arange(len(short_names))
width = 0.35

bars1 = ax.bar(
    x - width / 2, c2_scores, width, label="OpenJDK 21 (C2)", color="#4472C4"
)
bars2 = ax.bar(
    x + width / 2, graal_scores, width, label="GraalVM 24.0.2", color="#ED7D31"
)

ax.set_xlabel("Бенчмарк")
ax.set_ylabel("Время, мкс/оп")
ax.set_title("Сравнение C2 vs GraalVM (N=100000, AverageTime, меньше — лучше)")
ax.set_xticks(x)
ax.set_xticklabels(short_names, rotation=45, ha="right")
ax.legend()
ax.grid(axis="y", alpha=0.3)


# Add value labels on bars
def add_labels(bars):
    for bar in bars:
        height = bar.get_height()
        ax.text(
            bar.get_x() + bar.get_width() / 2.0,
            height,
            f"{height:.1f}",
            ha="center",
            va="bottom",
            fontsize=7,
        )


add_labels(bars1)
add_labels(bars2)

plt.tight_layout()
plt.savefig("results/plots/c2_vs_graal.png", dpi=150, bbox_inches="tight")
plt.close()

print("Plot saved to results/plots/c2_vs_graal.png")
