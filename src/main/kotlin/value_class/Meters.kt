package value_class

@JvmInline
value class Meters(
    val value: Double,
) {
    fun squared(): Double = value * value
}
