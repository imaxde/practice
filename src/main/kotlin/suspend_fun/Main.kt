package suspend_fun

import kotlinx.coroutines.runBlocking

fun main() {
    runBlocking {
        val r = fetch(42)
        println("fetch(42) = $r")
    }
}
