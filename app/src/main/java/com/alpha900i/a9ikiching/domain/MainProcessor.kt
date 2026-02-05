package com.alpha900i.a9ikiching.domain

import com.alpha900i.a9ikiching.ui.state.CoinState
import kotlin.random.Random

class MainProcessor {
    companion object {
        const val COIN_COUNT: Int = 3
        const val LINE_COUNT: Int = 6

        fun tossCoins(): List<CoinState> = List(COIN_COUNT) {
            if (Random.nextBoolean()) CoinState.BLUE else CoinState.ORANGE
        }
    }
}