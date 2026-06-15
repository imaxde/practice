package data_class

class PlainPoint(
    val x: Int,
    val y: Int,
) {
    fun distanceSquared(): Int = x * x + y * y

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is PlainPoint) return false
        return x == other.x && y == other.y
    }

    override fun hashCode(): Int = 31 * x + y

    override fun toString(): String = "PlainPoint(x=$x, y=$y)"
}
