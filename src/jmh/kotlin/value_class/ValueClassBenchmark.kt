package value_class

import org.openjdk.jmh.annotations.Benchmark
import org.openjdk.jmh.annotations.BenchmarkMode
import org.openjdk.jmh.annotations.Mode
import org.openjdk.jmh.annotations.OutputTimeUnit
import org.openjdk.jmh.annotations.Param
import org.openjdk.jmh.annotations.Scope
import org.openjdk.jmh.annotations.Setup
import org.openjdk.jmh.annotations.State
import org.openjdk.jmh.infra.Blackhole
import java.util.concurrent.TimeUnit

@State(Scope.Benchmark)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
open class ValueClassBenchmark {
    @Param("100", "1000", "10000", "100000")
    var n: Int = 0

    private lateinit var meters: Array<Meters>
    private lateinit var nullableMeters: Array<Meters?>

    @Setup
    fun setup() {
        meters = Array(n) { Meters(it.toDouble()) }
        nullableMeters = Array(n) { Meters(it.toDouble()) }
    }

    @Benchmark
    fun unboxedSum(bh: Blackhole) {
        var s = 0.0
        for (m in meters) s += m.value
        bh.consume(s)
    }

    @Benchmark
    fun nullableSum(bh: Blackhole) {
        var s = 0.0
        for (m in nullableMeters) if (m != null) s += m.value
        bh.consume(s)
    }

    @Benchmark
    fun genericSum(bh: Blackhole) {
        bh.consume(genericHelper(meters))
    }

    @Benchmark
    fun plainSum(bh: Blackhole) {
        var s = 0.0
        for (m in meters) s += m.squared()
        bh.consume(s)
    }

    fun <T> genericHelper(arr: Array<T>): Double {
        var s = 0.0
        for (e in arr) {
            @Suppress("UNCHECKED_CAST")
            val m = e as Meters
            s += m.value
        }
        return s
    }
}
