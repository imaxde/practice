package sealed_class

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
open class SealedClassBenchmark {
    @Param("100", "1000", "10000", "100000")
    var n: Int = 0

    private lateinit var sealedResults: Array<Result>
    private lateinit var plainResults: Array<PlainResult>

    @Setup
    fun setup() {
        sealedResults = Array(n) { if (it % 3 == 0) Result.Ok(it) else Result.Err("e$it") }
        plainResults = Array(n) { if (it % 3 == 0) PlainResult.Ok(it) else PlainResult.Err("e$it") }
    }

    @Benchmark
    fun sealedHandle(bh: Blackhole) {
        var s = 0
        for (r in sealedResults) s += Result.handle(r)
        bh.consume(s)
    }

    @Benchmark
    fun plainHandle(bh: Blackhole) {
        var s = 0
        for (r in plainResults) s += PlainResult.handle(r)
        bh.consume(s)
    }
}
