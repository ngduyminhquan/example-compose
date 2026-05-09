package com.android.examplecompose.channel.domain

import com.android.examplecompose.channel.domain.model.ChannelCategory
import com.android.examplecompose.channel.domain.model.ChannelVideo
import com.android.examplecompose.channel.domain.model.DataResult
import kotlinx.coroutines.flow.Flow

interface ChannelRepository {
    fun observeVideos(): Flow<DataResult<List<ChannelVideo>>>

    fun observeRecentVideos(): Flow<DataResult<List<ChannelVideo>>>

    fun observeCategories(): Flow<DataResult<List<ChannelCategory>>>

    suspend fun addChannel(): DataResult<Unit>

    suspend fun toggleFavorite(videoId: String): DataResult<Unit>
}
