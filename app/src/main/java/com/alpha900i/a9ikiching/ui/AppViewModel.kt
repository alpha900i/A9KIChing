package com.alpha900i.a9ikiching.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.alpha900i.a9ikiching.IChingApplication
import com.alpha900i.a9ikiching.data.Repository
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
    val coinStates: List<CoinState>,
    val lineStates: List<LineState>
)


class AppViewModel(
    val repository: Repository
): ViewModel() {
    init {
        viewModelScope.launch {
            repository.loadData()
        }
    }

    private val _uiState = MutableStateFlow(
        UIState(
        tossMode = true,
        coinStates = List(MainProcessor.COIN_COUNT) { CoinState.NO_COIN },
        lineStates = List(MainProcessor.LINE_COUNT) { LineState.NO_LINE }
    )
    )
    val uiState: StateFlow<UIState> = _uiState.asStateFlow()
    fun updateTossMode(tossMode: Boolean) {
        _uiState.update { currentState ->
            currentState.copy(tossMode = tossMode)
        }
    }
    fun updateLineStates(lineStates: List<LineState>) {
        _uiState.update { currentState ->
            currentState.copy(lineStates = lineStates)
        }
    }
    fun updateCoinStates(coinStates: List<CoinState>) {
        _uiState.update { currentState ->
            currentState.copy(coinStates = coinStates)
        }
    }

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