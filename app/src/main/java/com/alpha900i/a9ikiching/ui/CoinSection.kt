package com.alpha900i.a9ikiching.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.alpha900i.a9ikiching.R
import com.alpha900i.a9ikiching.domain.MainProcessor
import com.alpha900i.a9ikiching.ui.state.CoinState
import com.alpha900i.a9ikiching.ui.theme.A9IKIChingTheme

@Composable
fun CoinSection(
    coins: List<CoinState> = List(MainProcessor.COIN_COUNT) { CoinState.NO_COIN }
) {
    Row(
        horizontalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier
            .fillMaxWidth(1f)
            .wrapContentHeight()
            .background(color = MaterialTheme.colorScheme.background)
    ) {
        for (coinState: CoinState in coins) {
            Coin(
                state = coinState
            )
        }
    }
}

@Composable
fun Coin(
    state: CoinState = CoinState.NO_COIN
) {
    Box(modifier = Modifier.size(size = dimensionResource(R.dimen.coin_size)))
    {
        val (drawableResource: Int, contentDescriptionResource: Int) =
            when (state) {
                CoinState.NO_COIN -> 0 to 0
                CoinState.BLUE -> R.drawable.blue_coin to R.string.blue_coin_content_description
                CoinState.ORANGE -> R.drawable.orange_coin to R.string.orange_coin_content_description
            }
        if (state != CoinState.NO_COIN) {
            Image(
                painter = painterResource(drawableResource),
                contentDescription = stringResource(contentDescriptionResource),
                modifier = Modifier.fillMaxSize(1f)
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun Coins101Preview() {
    A9IKIChingTheme {
        CoinSection(
            coins = listOf(CoinState.BLUE, CoinState.ORANGE, CoinState.BLUE)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun Coins010Preview() {
    A9IKIChingTheme {
        CoinSection(
            coins = listOf(CoinState.ORANGE, CoinState.BLUE, CoinState.ORANGE)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun Coins1X0Preview() {
    A9IKIChingTheme {
        CoinSection(
            coins = listOf(CoinState.BLUE, CoinState.NO_COIN, CoinState.ORANGE)
        )
    }
}