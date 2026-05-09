package com.android.examplecompose.channel.ui

import com.android.examplecompose.channel.domain.model.ChannelTab

sealed class ChannelIntent {
    data object LoadChannel : ChannelIntent()
    data class SearchChanged(val query: String) : ChannelIntent()
    data object ClearSearch : ChannelIntent()
    data class SelectTab(val tab: ChannelTab) : ChannelIntent()
    data object AddChannelClicked : ChannelIntent()
    data class VideoClicked(val videoId: String) : ChannelIntent()
    data class CategoryClicked(val categoryId: String) : ChannelIntent()
    data class FavoriteClicked(val videoId: String) : ChannelIntent()
    data class VideoMenuClicked(val videoId: String) : ChannelIntent()
}
