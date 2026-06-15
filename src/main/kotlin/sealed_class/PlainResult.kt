package sealed_class

open class PlainResult {
    data class Ok(
        val value: Int,
    ) : PlainResult()

    data class Err(
        val message: String,
    ) : PlainResult()

    companion object {
        fun handle(r: PlainResult): Int =
            when (r) {
                is Ok -> r.value
                is Err -> -1
                else -> -2
            }
    }
}
