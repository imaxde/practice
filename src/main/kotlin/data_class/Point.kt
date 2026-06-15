package data_class

data class Point(
    val x: Int,
    val y: Int,
) {
    fun distanceSquared(): Int = x * x + y * y
}
