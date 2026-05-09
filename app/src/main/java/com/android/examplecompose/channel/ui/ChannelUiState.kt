package com.android.examplecompose.channel.ui

import com.android.examplecompose.channel.domain.model.ChannelCategory
import com.android.examplecompose.channel.domain.model.ChannelTab
import com.android.examplecompose.channel.domain.model.ChannelVideo

data class ChannelUiState(
    val isLoading: Boolean = false,
    val selectedTab: ChannelTab = ChannelTab.All,
    val searchQuery: String = "",
    val videos: List<ChannelVideo> = emptyList(),
    val categories: List<ChannelCategory> = emptyList(),
    val hasNoResults: Boolean = false,
    val isEmpty: Boolean = false,
    val errorMessage: String? = null,
)
