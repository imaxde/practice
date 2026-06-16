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
    private lateinit var numberList: List<Number>

    @Setup
    fun setup() {
        meters = Array(n) { Meters(it.toDouble()) }
        nullableMeters = Array(n) { Meters(it.toDouble()) }
        numberList = meters.map { it.value as Number }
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
        var s = 0.0
        for (n in numberList) s += n.toDouble()
        bh.consume(s)
    }

    @Benchmark
    fun plainSum(bh: Blackhole) {
        var s = 0.0
        for (m in meters) s += m.squared()
        bh.consume(s)
    }
}
