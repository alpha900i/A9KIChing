package com.alpha900i.a9ikiching.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.alpha900i.a9ikiching.IChingApplication
import com.alpha900i.a9ikiching.data.Repository
import com.alpha900i.a9ikiching.data.model.Hexagram
import com.alpha900i.a9ikiching.data.model.Trigram
import com.alpha900i.a9ikiching.domain.MainProcessor
import com.alpha900i.a9ikiching.ui.state.CoinState
import com.alpha900i.a9ikiching.ui.state.LineState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class UIState(
    val tossMode: Boolean,
    val nextLineIndex: Int,
    val coinStates: List<CoinState>,
    val mainLineStates: List<LineState>,
    val altLineStates: List<LineState>
)


class AppViewModel(
    val repository: Repository
) : ViewModel() {
    init {
        viewModelScope.launch {
            repository.loadData()
        }
    }

    private val _uiState = MutableStateFlow(
        UIState(
            tossMode = true,
            nextLineIndex = 0,
            coinStates = List(MainProcessor.COIN_COUNT) { CoinState.NO_COIN },
            mainLineStates = List(MainProcessor.LINE_COUNT) { LineState.NO_LINE },
            altLineStates = List(MainProcessor.LINE_COUNT) { LineState.NO_LINE }
        )
    )
    val uiState: StateFlow<UIState> = _uiState.asStateFlow()
    fun updateTossMode(tossMode: Boolean) {
        _uiState.update { currentState ->
            currentState.copy(tossMode = tossMode)
        }
    }

    private fun <T> replaceItem(original: List<T>, index: Int, item: T): List<T> {
        val mutable = original.toMutableList()
        mutable[index] = item
        return mutable
    }
    fun addLine(mainState: LineState, altState: LineState) {
        _uiState.update { currentState ->
            currentState.copy(
                tossMode = (currentState.nextLineIndex < MainProcessor.LINE_COUNT - 1),
                mainLineStates = replaceItem(
                    currentState.mainLineStates,
                    currentState.nextLineIndex,
                    mainState
                ),
                altLineStates = replaceItem(
                    currentState.altLineStates,
                    currentState.nextLineIndex,
                    altState
                ),
                nextLineIndex = currentState.nextLineIndex + 1
            )
        }
    }
    fun clear() {
        _uiState.update { currentState ->
            currentState.copy(
                tossMode = true,
                nextLineIndex = 0,
                coinStates = List(MainProcessor.COIN_COUNT) { CoinState.NO_COIN },
                mainLineStates = List(MainProcessor.LINE_COUNT) { LineState.NO_LINE },
                altLineStates = List(MainProcessor.LINE_COUNT) { LineState.NO_LINE }
            )
        }
    }

    fun updateCoinStates(coinStates: List<CoinState>) {
        _uiState.update { currentState ->
            currentState.copy(coinStates = coinStates)
        }
    }

    fun getTrigram(index: Int): Trigram? = repository.getTrigram(index)
    fun getHexagram(index: Int): Hexagram? = repository.getHexagram(index)

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as IChingApplication)
                val repository = application.container.repository
                AppViewModel(repository = repository)
            }
        }
    }
}