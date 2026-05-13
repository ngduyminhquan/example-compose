package com.android.examplecompose.ui.channel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.android.examplecompose.domain.model.ChannelTab
import com.android.examplecompose.domain.model.DataResult
import com.android.examplecompose.domain.repository.ChannelRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ChannelViewModel(
    private val repository: ChannelRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChannelUiState())
    val uiState: StateFlow<ChannelUiState> = _uiState.asStateFlow()

    private val _sideEffect = MutableSharedFlow<ChannelSideEffect>()
    val sideEffect: SharedFlow<ChannelSideEffect> = _sideEffect.asSharedFlow()

    private var dataJob: Job? = null

    init {
        loadData()
    }

    fun onIntent(intent: ChannelIntent) {
        when (intent) {
            is ChannelIntent.Search -> {
                _uiState.update { it.copy(searchQuery = intent.query) }
                loadData()
            }
            is ChannelIntent.ClearSearch -> {
                _uiState.update { it.copy(searchQuery = "") }
                loadData()
            }
            is ChannelIntent.ChangeTab -> {
                _uiState.update { it.copy(activeTab = intent.tab) }
                loadData()
            }
            is ChannelIntent.ClickAddChannel -> {
                viewModelScope.launch {
                    _sideEffect.emit(ChannelSideEffect.ShowToast("Add thành công"))
                }
            }
            is ChannelIntent.ClickVideo -> {
                viewModelScope.launch {
                    _sideEffect.emit(ChannelSideEffect.ShowToast("Mở video: ${intent.video.title}"))
                }
            }
            is ChannelIntent.ToggleFavorite -> {
                viewModelScope.launch {
                    val result = repository.toggleFavorite(intent.video.id)
                    // Flow will auto-update the list, so we don't strictly need to do anything here, 
                    // but we could handle errors.
                    if (result is DataResult.Error) {
                        _sideEffect.emit(ChannelSideEffect.ShowToast("Failed to toggle favorite"))
                    }
                }
            }
            is ChannelIntent.ClickVideoOptions -> {
                viewModelScope.launch {
                    _sideEffect.emit(ChannelSideEffect.ShowToast("Mở menu cho: ${intent.video.title}"))
                }
            }
            is ChannelIntent.ClickCategory -> {
                viewModelScope.launch {
                    _sideEffect.emit(ChannelSideEffect.ShowToast("Mở danh mục: ${intent.category.name}"))
                }
            }
        }
    }

    private fun loadData() {
        dataJob?.cancel()
        dataJob = viewModelScope.launch {
            val currentState = _uiState.value
            val query = currentState.searchQuery
            when (currentState.activeTab) {
                ChannelTab.ALL_CHANNELS -> {
                    repository.observeAllChannels(query).collect { result ->
                        handleVideoResult(result)
                    }
                }
                ChannelTab.HISTORY -> {
                    repository.observeHistoryChannels(query).collect { result ->
                        handleVideoResult(result)
                    }
                }
                ChannelTab.CATEGORIES -> {
                    repository.observeCategories(query).collect { result ->
                        handleCategoryResult(result)
                    }
                }
            }
        }
    }

    private fun handleVideoResult(result: DataResult<List<com.android.examplecompose.domain.model.ChannelVideo>>) {
        when (result) {
            is DataResult.Loading -> _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            is DataResult.Success -> _uiState.update { it.copy(isLoading = false, channels = result.data, errorMessage = null) }
            is DataResult.Error -> _uiState.update { it.copy(isLoading = false, errorMessage = result.exception.message) }
        }
    }

    private fun handleCategoryResult(result: DataResult<List<com.android.examplecompose.domain.model.ChannelCategory>>) {
        when (result) {
            is DataResult.Loading -> _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            is DataResult.Success -> _uiState.update { it.copy(isLoading = false, categories = result.data, errorMessage = null) }
            is DataResult.Error -> _uiState.update { it.copy(isLoading = false, errorMessage = result.exception.message) }
        }
    }
}

class ChannelViewModelFactory(
    private val repository: ChannelRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ChannelViewModel(repository) as T
    }
}
