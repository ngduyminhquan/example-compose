package com.android.examplecompose.channel.ui

sealed class ChannelSideEffect {
    data class ShowToast(val message: String) : ChannelSideEffect()
}
