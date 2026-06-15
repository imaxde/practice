package suspend_fun

suspend fun fetch(id: Int): Int = id * 2

fun fetchBlocking(id: Int): Int = id * 2
