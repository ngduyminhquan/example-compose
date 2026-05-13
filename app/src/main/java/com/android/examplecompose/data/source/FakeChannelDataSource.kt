package com.android.examplecompose.data.source

import com.android.examplecompose.domain.model.ChannelCategory
import com.android.examplecompose.domain.model.ChannelVideo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class FakeChannelDataSource {
    private val _videos = MutableStateFlow(
        listOf(
            ChannelVideo("1", "Demo Video 1", "https://picsum.photos/id/237/400/200", false),
            ChannelVideo("2", "Demo Video 2", "https://picsum.photos/id/238/400/200", true),
            ChannelVideo("3", "Demo Video 3", "https://picsum.photos/id/239/400/200", false)
        )
    )
    val videos: StateFlow<List<ChannelVideo>> = _videos.asStateFlow()

    private val _categories = MutableStateFlow(
        listOf(
            ChannelCategory("1", "Meat", "https://picsum.photos/id/10/100/100", 2),
            ChannelCategory("2", "Vegetables", "https://picsum.photos/id/20/100/100", 3),
            ChannelCategory("3", "Bread", "https://picsum.photos/id/30/100/100", 5),
            ChannelCategory("4", "Avocados", "https://picsum.photos/id/40/100/100", 6),
            ChannelCategory("5", "Fruits", "https://picsum.photos/id/50/100/100", 6),
            ChannelCategory("6", "Tarts", "https://picsum.photos/id/60/100/100", 6)
        )
    )
    val categories: StateFlow<List<ChannelCategory>> = _categories.asStateFlow()

    fun toggleFavorite(videoId: String) {
        _videos.update { currentList ->
            currentList.map {
                if (it.id == videoId) it.copy(isFavorite = !it.isFavorite) else it
            }
        }
    }

    fun addVideo(url: String) {
        val newId = (_videos.value.size + 1).toString()
        _videos.update {
            it + ChannelVideo(newId, "New Video $newId", "https://picsum.photos/seed/$newId/400/200", false)
        }
    }
}
