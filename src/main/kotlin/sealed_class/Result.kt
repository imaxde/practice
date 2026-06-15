package sealed_class

sealed class Result {
    data class Ok(
        val value: Int,
    ) : Result()

    data class Err(
        val message: String,
    ) : Result()

    companion object {
        fun handle(r: Result): Int =
            when (r) {
                is Ok -> r.value
                is Err -> -1
            }
    }
}
