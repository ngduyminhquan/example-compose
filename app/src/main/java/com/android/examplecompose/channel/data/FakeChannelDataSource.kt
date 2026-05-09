package com.android.examplecompose.channel.data

import com.android.examplecompose.channel.domain.model.ChannelCategory
import com.android.examplecompose.channel.domain.model.ChannelVideo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

class FakeChannelDataSource {

    private val _videos = MutableStateFlow(
        listOf(
            ChannelVideo(id = "1", title = "Demo Video 1", thumbnailUrl = "", isFavorite = true, isRecent = true),
            ChannelVideo(id = "2", title = "Demo Video 2", thumbnailUrl = "", isFavorite = false, isRecent = true),
            ChannelVideo(id = "3", title = "Demo Video 3", thumbnailUrl = "", isFavorite = false, isRecent = false),
            ChannelVideo(id = "4", title = "Demo Video 4", thumbnailUrl = "", isFavorite = true, isRecent = false)
        )
    )

    private val _categories = MutableStateFlow(
        listOf(
            ChannelCategory(id = "c1", name = "Meat", thumbnailUrl = "", channelCount = 2),
            ChannelCategory(id = "c2", name = "Vegetables", thumbnailUrl = "", channelCount = 3),
            ChannelCategory(id = "c3", name = "Bread", thumbnailUrl = "", channelCount = 5),
            ChannelCategory(id = "c4", name = "Avocados", thumbnailUrl = "", channelCount = 6),
            ChannelCategory(id = "c5", name = "Fruits", thumbnailUrl = "", channelCount = 6),
            ChannelCategory(id = "c6", name = "Tarts", thumbnailUrl = "", channelCount = 6)
        )
    )

    fun observeVideos(): Flow<List<ChannelVideo>> = _videos

    fun observeCategories(): Flow<List<ChannelCategory>> = _categories

    suspend fun addChannel() {
        // Mock add channel
    }

    suspend fun toggleFavorite(videoId: String) {
        _videos.update { videos ->
            videos.map {
                if (it.id == videoId) it.copy(isFavorite = !it.isFavorite) else it
            }
        }
    }
}
