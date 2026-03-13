package com.alpha900i.a9ikiching.domain

import com.alpha900i.a9ikiching.ui.state.CoinState
import com.alpha900i.a9ikiching.ui.state.LineState
import org.junit.Assert.assertEquals
import org.junit.Test

class MainProcessorTest {
    @Test
    fun `tossCoins with always true returns all TWO_LINES`() {
        val coins = MainProcessor.tossCoins { true }
        assertEquals(List(3) { CoinState.TWO_LINES }, coins)
    }

    @Test
    fun `tossCoins with always false returns all THREE_LINES`() {
        val coins = MainProcessor.tossCoins { false }
        assertEquals(List(3) { CoinState.THREE_LINES }, coins)
    }

    @Test
    fun `getMainLine returns BROKEN for sum 6`() {
        val coins = listOf(CoinState.TWO_LINES, CoinState.TWO_LINES, CoinState.TWO_LINES) // 2+2+2=6
        assertEquals(LineState.BROKEN, MainProcessor.getMainLine(coins))
    }

    @Test
    fun `getMainLine returns UNBROKEN for sum 7`() {
        val coins = listOf(CoinState.TWO_LINES, CoinState.TWO_LINES, CoinState.THREE_LINES) // 2+2+3=7
        assertEquals(LineState.UNBROKEN, MainProcessor.getMainLine(coins))
    }

    @Test
    fun `getMainLine returns BROKEN for sum 8`() {
        val coins = listOf(CoinState.TWO_LINES, CoinState.THREE_LINES, CoinState.THREE_LINES) // 2+3+3=8
        assertEquals(LineState.BROKEN, MainProcessor.getMainLine(coins))
    }

    @Test
    fun `getMainLine returns UNBROKEN for sum 9`() {
        val coins = listOf(CoinState.THREE_LINES, CoinState.THREE_LINES, CoinState.THREE_LINES) // 3+3+3=9
        assertEquals(LineState.UNBROKEN, MainProcessor.getMainLine(coins))
    }

    @Test
    fun `getAlternativeLine returns UNBROKEN for sum 6`() {
        val coins = listOf(CoinState.TWO_LINES, CoinState.TWO_LINES, CoinState.TWO_LINES) // 6
        assertEquals(LineState.UNBROKEN, MainProcessor.getAlternativeLine(coins))
    }

    @Test
    fun `getAlternativeLine returns UNBROKEN for sum 7`() {
        val coins = listOf(CoinState.TWO_LINES, CoinState.TWO_LINES, CoinState.THREE_LINES) // 7
        assertEquals(LineState.UNBROKEN, MainProcessor.getAlternativeLine(coins))
    }

    @Test
    fun `getAlternativeLine returns BROKEN for sum 8`() {
        val coins = listOf(CoinState.TWO_LINES, CoinState.THREE_LINES, CoinState.THREE_LINES) // 8
        assertEquals(LineState.BROKEN, MainProcessor.getAlternativeLine(coins))
    }

    @Test
    fun `getAlternativeLine returns BROKEN for sum 9`() {
        val coins = listOf(CoinState.THREE_LINES, CoinState.THREE_LINES, CoinState.THREE_LINES) // 9
        assertEquals(LineState.BROKEN, MainProcessor.getAlternativeLine(coins))
    }

    @Test
    fun `getTrigramIndex with no NO_LINE returns correct index`() {
        // Binary: bottom line (first in list) is least significant.
        // Example: [UNBROKEN, BROKEN, UNBROKEN] => 1 + 0*2 + 1*4 = 5
        val lines = listOf(LineState.UNBROKEN, LineState.BROKEN, LineState.UNBROKEN)
        assertEquals(5, MainProcessor.getTrigramIndex(lines))
    }

    @Test
    fun `getTrigramIndex with NO_LINE returns -1`() {
        val lines = listOf(LineState.UNBROKEN, LineState.NO_LINE, LineState.BROKEN)
        assertEquals(-1, MainProcessor.getTrigramIndex(lines))
    }

    @Test
    fun `getHexagramIndex with no NO_LINE returns correct index`() {
        // Example: all unbroken => 1+2+4+8+16+32 = 63
        val lines = List(6) { LineState.UNBROKEN }
        assertEquals(63, MainProcessor.getHexagramIndex(lines))
    }

    @Test
    fun `getHexagramIndex with NO_LINE returns -1`() {
        val lines = List(6) { if (it == 2) LineState.NO_LINE else LineState.UNBROKEN }
        assertEquals(-1, MainProcessor.getHexagramIndex(lines))
    }
}