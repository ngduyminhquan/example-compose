package com.android.examplecompose.domain.model

data class ChannelVideo(
    val id: String,
    val title: String,
    val imageUrl: String,
    val isFavorite: Boolean = false
)
