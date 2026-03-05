package com.alpha900i.a9ikiching.ui

import com.alpha900i.a9ikiching.ui.state.CoinState
import com.alpha900i.a9ikiching.ui.state.LineState

object PreviewData {
    val coins010 = listOf(
        CoinState.THREE_LINES,
        CoinState.TWO_LINES,
        CoinState.THREE_LINES
    )
    val coins101 = listOf(
        CoinState.TWO_LINES,
        CoinState.THREE_LINES,
        CoinState.TWO_LINES
    )
    val coins1X0 = listOf(
        CoinState.TWO_LINES,
        CoinState.NO_COIN,
        CoinState.THREE_LINES
    )
    val lines110011 = listOf(
        LineState.UNBROKEN,
        LineState.UNBROKEN,
        LineState.BROKEN,
        LineState.BROKEN,
        LineState.UNBROKEN,
        LineState.UNBROKEN,
    )
    val lines001100 = listOf(
        LineState.BROKEN,
        LineState.BROKEN,
        LineState.UNBROKEN,
        LineState.UNBROKEN,
        LineState.BROKEN,
        LineState.BROKEN,
    )
}