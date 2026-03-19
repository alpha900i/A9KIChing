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
import com.alpha900i.a9ikiching.util.replaceAt
import com.alpha900i.a9ikiching.util.replaceRange
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class UIState(
    //is active loading happening right now?
    val isLoading: Boolean = false,
    //are we tossing coins (true) or we tossed all 6 sets already (false)
    val tossMode: Boolean = true,
    //what would be index of next line, when we toss coins for it?
    val nextLineIndex: Int = 0,
    //what are results of last coin tosses?
    val coinStates: List<CoinState> = List(MainProcessor.COIN_COUNT) { CoinState.NO_COIN },
    //what main lines we formed so far?
    val mainLineStates: List<LineState> = List(MainProcessor.LINE_COUNT) { LineState.NO_LINE },
    //what alt lines we formed so far?
    val altLineStates: List<LineState> = List(MainProcessor.LINE_COUNT) { LineState.NO_LINE }
)


class AppViewModel(
    val repository: Repository
) : ViewModel() {
    private val _uiState = MutableStateFlow(
        UIState()
    )
    init {
        viewModelScope.launch {
            //there would be no race condition here - inside coroutine
            //suspends are executed sequentially
            //so, if repository is not loaded, we set isLoading to false and activate load; next step wouldn't happen
            //until loading is complete
            //when loading is complete - or skipped, if it already happened - isLoading state is set to false
            if (!repository.isLoaded()) {
                _uiState.update { currentState ->
                    currentState.copy(isLoading = true)
                }
                repository.ensureLoaded()
            }
            _uiState.update { currentState ->
                currentState.copy(isLoading = false)
            }
        }
    }

    val uiState: StateFlow<UIState> = _uiState.asStateFlow()

    //adding pair of main and alt lines to end of respective lists
    //recount indices, update ui state and (if lines are ALL done) tossMode
    fun addLine(mainState: LineState, altState: LineState) {
        _uiState.update { currentState ->
            currentState.copy(
                tossMode = (currentState.nextLineIndex < MainProcessor.LINE_COUNT - 1),
                mainLineStates = currentState.mainLineStates.replaceAt(
                    currentState.nextLineIndex,
                    mainState
                ),
                altLineStates = currentState.altLineStates.replaceAt(
                    currentState.nextLineIndex,
                    altState
                ),
                nextLineIndex = currentState.nextLineIndex + 1
            )
        }
    }

    //adding set of pairs of main and alt lines to end of respective lists
    //recount indices, update ui state and (if lines are ALL done) tossMode
    //mass operations, so updates wouldn't happen on each line added
    fun addLines(mainStates: List<LineState>, altStates: List<LineState>) {
        _uiState.update { currentState ->
            currentState.copy(
                tossMode = (currentState.nextLineIndex < MainProcessor.LINE_COUNT - mainStates.size),
                mainLineStates = currentState.mainLineStates.replaceRange(
                    currentState.nextLineIndex,
                    mainStates
                ),
                altLineStates = currentState.altLineStates.replaceRange(
                    currentState.nextLineIndex,
                    altStates
                ),
                nextLineIndex = currentState.nextLineIndex + mainStates.size
            )
        }
    }

    //set view model to clean, "no coins have been tossed yet" state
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