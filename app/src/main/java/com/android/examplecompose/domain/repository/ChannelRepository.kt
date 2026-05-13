package com.android.examplecompose.domain.repository

import com.android.examplecompose.domain.model.ChannelCategory
import com.android.examplecompose.domain.model.ChannelVideo
import com.android.examplecompose.domain.model.DataResult
import kotlinx.coroutines.flow.Flow

interface ChannelRepository {
    fun observeAllChannels(searchQuery: String = ""): Flow<DataResult<List<ChannelVideo>>>
    
    fun observeHistoryChannels(searchQuery: String = ""): Flow<DataResult<List<ChannelVideo>>>
    
    fun observeCategories(searchQuery: String = ""): Flow<DataResult<List<ChannelCategory>>>
    
    suspend fun toggleFavorite(videoId: String): DataResult<Unit>
    
    suspend fun addChannel(url: String): DataResult<Unit>
}
