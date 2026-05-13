package com.android.examplecompose

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.android.examplecompose.data.repository.ChannelRepositoryImpl
import com.android.examplecompose.data.source.FakeChannelDataSource
import com.android.examplecompose.ui.channel.ChannelScreen
import com.android.examplecompose.ui.channel.ChannelSideEffect
import com.android.examplecompose.ui.channel.ChannelViewModel
import com.android.examplecompose.ui.channel.ChannelViewModelFactory

class MainActivity : ComponentActivity() {

    private val dataSource = FakeChannelDataSource()
    private val repository = ChannelRepositoryImpl(dataSource)
    private val factory = ChannelViewModelFactory(repository)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: ChannelViewModel = viewModel(factory = factory)
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            LaunchedEffect(Unit) {
                viewModel.sideEffect.collect { effect ->
                    when (effect) {
                        is ChannelSideEffect.ShowToast -> {
                            Toast.makeText(this@MainActivity, effect.message, Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }

            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                Box(modifier = Modifier.padding(innerPadding)) {
                    ChannelScreen(
                        uiState = uiState,
                        onIntent = viewModel::onIntent
                    )
                }
            }
        }
    }
}