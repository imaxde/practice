package value_class

class PlainMeters(
    val value: Double,
) {
    fun squared(): Double = value * value
}
