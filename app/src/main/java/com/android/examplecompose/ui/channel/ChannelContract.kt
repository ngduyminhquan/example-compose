package com.android.examplecompose.ui.channel

import com.android.examplecompose.domain.model.ChannelCategory
import com.android.examplecompose.domain.model.ChannelTab
import com.android.examplecompose.domain.model.ChannelVideo

data class ChannelUiState(
    val isLoading: Boolean = false,
    val searchQuery: String = "",
    val activeTab: ChannelTab = ChannelTab.ALL_CHANNELS,
    val channels: List<ChannelVideo> = emptyList(),
    val categories: List<ChannelCategory> = emptyList(),
    val errorMessage: String? = null
)

sealed class ChannelIntent {
    data class Search(val query: String) : ChannelIntent()
    object ClearSearch : ChannelIntent()
    data class ChangeTab(val tab: ChannelTab) : ChannelIntent()
    object ClickAddChannel : ChannelIntent()
    data class ClickVideo(val video: ChannelVideo) : ChannelIntent()
    data class ToggleFavorite(val video: ChannelVideo) : ChannelIntent()
    data class ClickVideoOptions(val video: ChannelVideo) : ChannelIntent()
    data class ClickCategory(val category: ChannelCategory) : ChannelIntent()
}

sealed class ChannelSideEffect {
    data class ShowToast(val message: String) : ChannelSideEffect()
}
