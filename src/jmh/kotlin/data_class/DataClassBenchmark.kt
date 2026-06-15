package data_class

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
open class DataClassBenchmark {
    @Param("100", "1000", "10000", "100000")
    var n: Int = 0

    private lateinit var dataPoints: Array<Point>
    private lateinit var plainPoints: Array<PlainPoint>

    @Setup
    fun setup() {
        dataPoints = Array(n) { Point(it, it + 1) }
        plainPoints = Array(n) { PlainPoint(it, it + 1) }
    }

    @Benchmark
    fun dataClassEquals(bh: Blackhole) {
        var s = 0L
        for (i in 0 until n - 1) {
            if (dataPoints[i] == dataPoints[i + 1]) s += 1
        }
        bh.consume(s)
    }

    @Benchmark
    fun plainClassEquals(bh: Blackhole) {
        var s = 0L
        for (i in 0 until n - 1) {
            if (plainPoints[i] == plainPoints[i + 1]) s += 1
        }
        bh.consume(s)
    }

    @Benchmark
    fun dataClassHashCode(bh: Blackhole) {
        var s = 0L
        for (p in dataPoints) s += p.hashCode()
        bh.consume(s)
    }

    @Benchmark
    fun plainClassHashCode(bh: Blackhole) {
        var s = 0L
        for (p in plainPoints) s += p.hashCode()
        bh.consume(s)
    }
}
