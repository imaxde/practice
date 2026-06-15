package suspendfun

import kotlinx.coroutines.runBlocking
import suspend_fun.fetch
import suspend_fun.fetchBlocking
import kotlin.test.Test
import kotlin.test.assertEquals

class SuspendFunTest {
    @Test
    fun fetchReturnsDouble() {
        runBlocking { assertEquals(4, fetch(2)) }
    }

    @Test
    fun fetchZero() {
        runBlocking { assertEquals(0, fetch(0)) }
    }

    @Test
    fun fetchBlockingReturnsDouble() {
        assertEquals(4, fetchBlocking(2))
    }
}
