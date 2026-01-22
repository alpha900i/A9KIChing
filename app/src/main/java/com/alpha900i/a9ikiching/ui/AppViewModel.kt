package com.alpha900i.a9ikiching.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.alpha900i.a9ikiching.IChingApplication
import com.alpha900i.a9ikiching.data.Repository
import kotlinx.coroutines.launch

class AppViewModel(
    val repository: Repository
): ViewModel() {
    init {
        viewModelScope.launch {
            repository.loadData()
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