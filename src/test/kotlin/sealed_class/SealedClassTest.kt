package sealedclass

import sealed_class.PlainResult
import sealed_class.Result
import kotlin.test.Test
import kotlin.test.assertEquals

class SealedClassTest {
    @Test
    fun handleOk() {
        assertEquals(42, Result.handle(Result.Ok(42)))
    }

    @Test
    fun handleErr() {
        assertEquals(-1, Result.handle(Result.Err("e")))
    }

    @Test
    fun plainHandleOk() {
        assertEquals(42, PlainResult.handle(PlainResult.Ok(42)))
    }

    @Test
    fun plainHandleErr() {
        assertEquals(-1, PlainResult.handle(PlainResult.Err("e")))
    }
}
