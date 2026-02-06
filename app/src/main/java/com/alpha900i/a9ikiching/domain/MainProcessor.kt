package com.alpha900i.a9ikiching.domain

import com.alpha900i.a9ikiching.ui.state.CoinState
import com.alpha900i.a9ikiching.ui.state.LineState
import kotlin.random.Random

class MainProcessor {
    companion object {
        const val COIN_COUNT: Int = 3
        const val LINE_COUNT: Int = 6

        fun tossCoins(): List<CoinState> = List(COIN_COUNT) {
            if (Random.nextBoolean()) CoinState.BLUE else CoinState.ORANGE
        }

        //transformation "coins set -> line"
        //each coin is 2 (if true) or 3 (if false)
        //there are 4 possible sums, but for now they are grouped into 2 results
        fun getPrimaryLine(coins: List<CoinState>): LineState {
            var result = 0
            for (coin in coins) {
                result += when (coin) {
                    CoinState.BLUE -> 2
                    CoinState.ORANGE -> 3
                    CoinState.NO_COIN -> 0
                }
            }
            return if (result == 7 || result == 9) LineState.UNBROKEN else LineState.BROKEN
        }

        //for secondary line we transform "old" lines - so, 6 and 9 - into their opposites
        fun getSecondaryLine(coins: List<CoinState>): LineState {
            var result = 0
            for (coin in coins) {
                result += when (coin) {
                    CoinState.BLUE -> 2
                    CoinState.ORANGE -> 3
                    CoinState.NO_COIN -> 0
                }
            }
            return if (result == 6 || result == 7) LineState.UNBROKEN else LineState.BROKEN
        }
    }
}