package dataclass

import data_class.PlainPoint
import data_class.Point
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class DataClassTest {
    @Test
    fun dataClassEqualsSame() {
        assertEquals(Point(1, 2), Point(1, 2))
    }

    @Test
    fun dataClassEqualsDifferent() {
        assertNotEquals(Point(1, 2), Point(1, 3))
    }

    @Test
    fun dataClassHashCodeSame() {
        assertEquals(Point(1, 2).hashCode(), Point(1, 2).hashCode())
    }

    @Test
    fun dataClassEqualsSymmetric() {
        val a = Point(1, 2)
        val b = Point(1, 2)
        assertTrue(a == b && b == a)
    }

    @Test
    fun dataClassToStringContainsValues() {
        val s = Point(1, 2).toString()
        assertTrue(s.contains("1") && s.contains("2"))
    }

    @Test
    fun plainClassEqualsSame() {
        assertEquals(PlainPoint(1, 2), PlainPoint(1, 2))
    }

    @Test
    fun plainClassEqualsDifferent() {
        assertNotEquals(PlainPoint(1, 2), PlainPoint(1, 3))
    }
}
