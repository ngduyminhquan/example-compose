package com.android.examplecompose.channel.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.android.examplecompose.channel.domain.ChannelRepository
import com.android.examplecompose.channel.domain.model.ChannelTab
import com.android.examplecompose.channel.domain.model.DataResult
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ChannelViewModel(
    private val repository: ChannelRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChannelUiState(isLoading = true))
    val uiState: StateFlow<ChannelUiState> = _uiState.asStateFlow()

    private val _sideEffect = MutableSharedFlow<ChannelSideEffect>()
    val sideEffect: SharedFlow<ChannelSideEffect> = _sideEffect.asSharedFlow()

    init {
        onIntent(ChannelIntent.LoadChannel)
    }

    fun onIntent(intent: ChannelIntent) {
        when (intent) {
            is ChannelIntent.LoadChannel -> loadChannelData()
            is ChannelIntent.SearchChanged -> handleSearch(intent.query)
            is ChannelIntent.ClearSearch -> handleSearch("")
            is ChannelIntent.SelectTab -> handleSelectTab(intent.tab)
            is ChannelIntent.AddChannelClicked -> handleAddChannel()
            is ChannelIntent.VideoClicked -> emitToast("Opening ${intent.videoId}")
            is ChannelIntent.CategoryClicked -> emitToast("Opening category ${intent.categoryId}")
            is ChannelIntent.FavoriteClicked -> handleToggleFavorite(intent.videoId)
            is ChannelIntent.VideoMenuClicked -> emitToast("More options for ${intent.videoId}")
        }
    }

    private fun loadChannelData() {
        viewModelScope.launch {
            repository.observeVideos().collectLatest { result ->
                when (result) {
                    is DataResult.Success -> {
                        val isEmpty = result.data.isEmpty()
                        _uiState.update { it.copy(isLoading = false, videos = result.data, isEmpty = isEmpty, errorMessage = null) }
                    }
                    is DataResult.Error -> _uiState.update { it.copy(isLoading = false, errorMessage = result.exception.message) }
                    DataResult.Loading -> _uiState.update { it.copy(isLoading = true) }
                }
            }
        }

        viewModelScope.launch {
            repository.observeCategories().collectLatest { result ->
                if (result is DataResult.Success) {
                    _uiState.update { it.copy(categories = result.data) }
                }
            }
        }
    }

    private fun handleSearch(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        // For a more advanced setup, the search would be a derived state or combine flow,
        // but simple filtering can be done in the UI. Alternatively, we filter in ViewModel.
    }

    private fun handleSelectTab(tab: ChannelTab) {
        _uiState.update { it.copy(selectedTab = tab) }
        viewModelScope.launch {
            val flow = when (tab) {
                ChannelTab.All -> repository.observeVideos()
                ChannelTab.Recent -> repository.observeRecentVideos()
                ChannelTab.Category -> null // Categories are already collected
            }
            flow?.collectLatest { result ->
                if (result is DataResult.Success) {
                    _uiState.update { it.copy(videos = result.data) }
                }
            }
        }
    }

    private fun handleAddChannel() {
        viewModelScope.launch {
            val result = repository.addChannel()
            if (result is DataResult.Success) {
                emitToast("Add channel coming soon")
            }
        }
    }

    private fun handleToggleFavorite(videoId: String) {
        viewModelScope.launch {
            repository.toggleFavorite(videoId)
        }
    }

    private fun emitToast(message: String) {
        viewModelScope.launch {
            _sideEffect.emit(ChannelSideEffect.ShowToast(message))
        }
    }
}
