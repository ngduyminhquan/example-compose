package com.android.examplecompose.channel.domain.model

data class ChannelVideo(
    val id: String,
    val title: String,
    val thumbnailUrl: String,
    val isFavorite: Boolean,
    val isRecent: Boolean,
)
