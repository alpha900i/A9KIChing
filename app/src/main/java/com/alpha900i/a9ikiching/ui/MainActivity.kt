package com.alpha900i.a9ikiching.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.alpha900i.a9ikiching.R
import com.alpha900i.a9ikiching.data.MockRepository
import com.alpha900i.a9ikiching.data.model.Hexagram
import com.alpha900i.a9ikiching.data.model.Trigram
import com.alpha900i.a9ikiching.domain.MainProcessor
import com.alpha900i.a9ikiching.ui.state.CoinState
import com.alpha900i.a9ikiching.ui.state.LineState
import com.alpha900i.a9ikiching.ui.theme.A9IKIChingTheme
import com.alpha900i.a9ikiching.ui.theme.LocalAppColors

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            A9IKIChingTheme(dynamicColor = false) {
                Scaffold(
                    topBar = {
                        AppTopBar(title = getString(R.string.title))
                    },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    StatefulMainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
@Composable
fun StatefulMainScreen(
    modifier: Modifier = Modifier
) {
    val viewModel: AppViewModel = viewModel(factory = AppViewModel.Factory)
    val uiState: UIState by viewModel.uiState.collectAsState()
    MainScreen(
        modifier = modifier,
        uiState = uiState,
        tossOneAction = {
            val coinStates = MainProcessor.tossCoins()
            viewModel.updateCoinStates(coinStates = coinStates)
            viewModel.addLine(
                MainProcessor.getMainLine(coinStates),
                MainProcessor.getAlternativeLine(coinStates)
            )
        },
        //yes, some of tossAll logic directly repeats tossOne
        //but we can't just repeat tossOne multiple times - it would recompose on each of them, which
        //is suboptimal. Instead we update data in a bunch; that way recompose would happens once
        //per tossAll, which is good for performance purposes
        tossAllAction = {
            val count = MainProcessor.LINE_COUNT - uiState.nextLineIndex
            var coinStates: List<CoinState> = listOf()
            val mainLines: MutableList<LineState> = mutableListOf()
            val altLines: MutableList<LineState> = mutableListOf()
            repeat(times = count) {
                coinStates = MainProcessor.tossCoins()
                mainLines.add(MainProcessor.getMainLine(coinStates))
                altLines.add(MainProcessor.getAlternativeLine(coinStates))
            }
            viewModel.addLines(
                mainStates = mainLines,
                altStates = altLines
            )
            viewModel.updateCoinStates(coinStates = coinStates)
        },
        clearAction = {
            viewModel.clear()
        },
        hexagramProvider = viewModel::getHexagram,
        trigramProvider = viewModel::getTrigram
    )
}
@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    uiState: UIState,
    tossOneAction: () -> Unit = {},
    tossAllAction: () -> Unit = {},
    clearAction: () -> Unit = {},
    hexagramProvider: (Int) -> Hexagram? = { null },
    trigramProvider: (Int) -> Trigram? = { null }
) {
    Box(contentAlignment = Alignment.Center) {
        Column(
            modifier = modifier
                .fillMaxSize(1f)
                .background(color = LocalAppColors.current.sectionDivision)
                .padding(all = dimensionResource(R.dimen.universal_padding))
        ) {
            HexagramSection(
                modifier = Modifier.weight(1f),
                mainLines = uiState.mainLineStates,
                altLines = uiState.altLineStates,
                hexagramProvider = hexagramProvider,
                trigramProvider = trigramProvider
            )
            Spacer(
                modifier = Modifier
                    .fillMaxWidth(1f)
                    .background(color = LocalAppColors.current.sectionDivision)
                    .height(height = dimensionResource(R.dimen.universal_padding))
            )
            CoinSection(coins = uiState.coinStates)
            Spacer(
                modifier = Modifier
                    .fillMaxWidth(1f)
                    .background(color = LocalAppColors.current.sectionDivision)
                    .height(height = dimensionResource(R.dimen.universal_padding))
            )
            ButtonSection(
                tossMode = uiState.tossMode,
                tossOneAction = tossOneAction,
                tossAllAction = tossAllAction,
                clearAction = clearAction
            )
        }
        if (uiState.isLoading) {
            Box(
                modifier = Modifier.wrapContentSize(Alignment.Center)
            ) {
                CircularProgressIndicator()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    val mockRepository = MockRepository()
    A9IKIChingTheme {
        MainScreen(
            uiState = UIState(
                tossMode = true,
                nextLineIndex = 3,
                coinStates = PreviewData.coins101,
                mainLineStates = PreviewData.lines110011,
                altLineStates = PreviewData.lines001100
            ),
            hexagramProvider = {
                mockRepository.getHexagram(it)
            },
            trigramProvider = {
                mockRepository.getTrigram(it)
            }
        )
    }
}


//TODO
//TERTIARY
//1. Transform two line sets into one; track 5 states instead of 3