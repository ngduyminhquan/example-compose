package com.android.examplecompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.android.examplecompose.channel.data.ChannelRepositoryImpl
import com.android.examplecompose.channel.data.FakeChannelDataSource
import com.android.examplecompose.channel.ui.ChannelScreen
import com.android.examplecompose.channel.ui.ChannelViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: ChannelViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val dataSource = FakeChannelDataSource()
                val repository = ChannelRepositoryImpl(dataSource)
                @Suppress("UNCHECKED_CAST")
                return ChannelViewModel(repository) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChannelScreen(viewModel = viewModel)
        }
    }
}
