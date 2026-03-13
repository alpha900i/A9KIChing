package com.alpha900i.a9ikiching.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertThrows
import org.junit.Test

class ListExtensionsTest {

    @Test
    fun `replaceAt returns new list with element replaced at valid index`() {
        val original = listOf("a", "b", "c")
        val result = original.replaceAt(1, "x")
        assertEquals(listOf("a", "x", "c"), result)
        assertNotSame(original, result) // ensure new list
        assertEquals(listOf("a", "b", "c"), original) // original unchanged
    }

    @Test
    fun `replaceAt throws IndexOutOfBounds for invalid index`() {
        val original = listOf("a", "b", "c")
        assertThrows(IndexOutOfBoundsException::class.java) {
            original.replaceAt(5, "x")
        }
    }

    @Test
    fun `replaceRange with IntRange replaces elements correctly`() {
        val original = listOf(1, 2, 3, 4, 5)
        val result = original.replaceRange(1..3, listOf(9, 9, 9))
        assertEquals(listOf(1, 9, 9, 9, 5), result)
    }

    @Test
    fun `replaceRange with replacement of different size shifts list`() {
        val original = listOf(1, 2, 3, 4, 5)
        val result = original.replaceRange(1..3, listOf(8, 8)) // replace 3 elements with 2
        assertEquals(listOf(1, 8, 8, 5), result)
    }

    @Test
    fun `replaceRange with larger replacement expands list`() {
        val original = listOf(1, 2, 3, 4, 5)
        val result = original.replaceRange(1..3, listOf(7, 7, 7, 7))
        assertEquals(listOf(1, 7, 7, 7, 7, 5), result)
    }

    @Test
    fun `replaceRange throws for out-of-bounds range`() {
        val original = listOf(1, 2, 3)
        assertThrows(IllegalArgumentException::class.java) {
            original.replaceRange(2..4, listOf(9))
        }
    }

    @Test
    fun `replaceRange with start and replacement uses correct range`() {
        val original = listOf("a", "b", "c", "d")
        val result = original.replaceRange(start = 1, replacement = listOf("x", "y"))
        assertEquals(listOf("a", "x", "y", "d"), result)
    }

    @Test
    fun `replaceRange with start and replacement respects replacement size`() {
        val original = listOf(10, 20, 30, 40)
        val result = original.replaceRange(start = 2, replacement = listOf(99))
        assertEquals(listOf(10, 20, 99, 40), result)
    }
}