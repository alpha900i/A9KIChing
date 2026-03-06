package com.alpha900i.a9ikiching.domain

import com.alpha900i.a9ikiching.ui.state.CoinState
import com.alpha900i.a9ikiching.ui.state.LineState
import kotlin.random.Random

class MainProcessor {
    companion object {
        const val COIN_COUNT: Int = 3
        const val LINE_COUNT: Int = 6

        fun tossCoins(
            tosser: () -> Boolean = Random::nextBoolean
        ): List<CoinState> = List(COIN_COUNT) {
            if (tosser()) CoinState.TWO_LINES else CoinState.THREE_LINES
        }

        //transformation "coins set -> line"
        //each coin is 2 (if true) or 3 (if false)
        //there are 4 possible sums, but for now they are grouped into 2 results
        fun getMainLine(coins: List<CoinState>): LineState {
            var result = 0
            for (coin in coins) {
                result += when (coin) {
                    CoinState.TWO_LINES -> 2
                    CoinState.THREE_LINES -> 3
                    CoinState.NO_COIN -> 0
                }
            }
            return if (result == 7 || result == 9) LineState.UNBROKEN else LineState.BROKEN
        }

        //for alternative line we transform "old" lines - so, 6 and 9 - into their opposites
        fun getAlternativeLine(coins: List<CoinState>): LineState {
            var result = 0
            for (coin in coins) {
                result += when (coin) {
                    CoinState.TWO_LINES -> 2
                    CoinState.THREE_LINES -> 3
                    CoinState.NO_COIN -> 0
                }
            }
            return if (result == 6 || result == 7) LineState.UNBROKEN else LineState.BROKEN
        }

        //getting trigram title from array
        //index is binary coded by 3 lines. We take sublist from main list
        fun getTrigramIndex(states: List<LineState>): Int {
            if (states.contains(LineState.NO_LINE)) {
                return -1;
            }
            var index = 0
            var multiplier = 1
            for (state in states.asReversed()) {
                if (state == LineState.UNBROKEN) {
                    index += multiplier
                }
                multiplier *= 2
            }
            return index
        }

        //getting hexagram title from array
        //index is binary coded by all 6 lines
        fun getHexagramIndex(states: List<LineState>): Int {
            if (states.contains(LineState.NO_LINE)) {
                return -1;
            }
            var index = 0
            var multiplier = 1
            for (state in states.reversed()) {
                if (state == LineState.UNBROKEN) {
                    index += multiplier
                }
                multiplier *= 2
            }
            return index
        }
    }
}