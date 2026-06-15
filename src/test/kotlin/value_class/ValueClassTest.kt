package valueclass

import value_class.Meters
import value_class.PlainMeters
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals

class ValueClassTest {
    @Test
    fun valueClassEqualsByValue() {
        assertEquals(Meters(3.0), Meters(3.0))
    }

    @Test
    fun valueClassNotEquals() {
        assertNotEquals(Meters(3.0), Meters(4.0))
    }

    @Test
    fun valueClassSquared() {
        assertEquals(4.0, Meters(2.0).squared())
    }

    @Test
    fun plainClassSquared() {
        assertEquals(4.0, PlainMeters(2.0).squared())
    }
}
