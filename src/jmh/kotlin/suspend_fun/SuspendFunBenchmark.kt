package suspend_fun

import kotlinx.coroutines.runBlocking
import org.openjdk.jmh.annotations.Benchmark
import org.openjdk.jmh.annotations.BenchmarkMode
import org.openjdk.jmh.annotations.Mode
import org.openjdk.jmh.annotations.OutputTimeUnit
import org.openjdk.jmh.annotations.Param
import org.openjdk.jmh.annotations.Scope
import org.openjdk.jmh.annotations.State
import org.openjdk.jmh.infra.Blackhole
import java.util.concurrent.TimeUnit

@State(Scope.Benchmark)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
open class SuspendFunBenchmark {
    @Param("100", "1000", "10000", "100000")
    var n: Int = 0

    @Benchmark
    fun suspendFetch(bh: Blackhole) =
        runBlocking {
            var s = 0
            for (i in 0 until n) s += fetch(i)
            bh.consume(s)
        }

    @Benchmark
    fun blockingFetch(bh: Blackhole) {
        var s = 0
        for (i in 0 until n) s += fetchBlocking(i)
        bh.consume(s)
    }
}
