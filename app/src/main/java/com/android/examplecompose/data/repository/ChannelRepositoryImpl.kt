package com.android.examplecompose.data.repository

import com.android.examplecompose.data.source.FakeChannelDataSource
import com.android.examplecompose.domain.model.ChannelCategory
import com.android.examplecompose.domain.model.ChannelVideo
import com.android.examplecompose.domain.model.DataResult
import com.android.examplecompose.domain.repository.ChannelRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart

class ChannelRepositoryImpl(
    private val dataSource: FakeChannelDataSource
) : ChannelRepository {

    override fun observeAllChannels(searchQuery: String): Flow<DataResult<List<ChannelVideo>>> {
        return dataSource.videos
            .map { list ->
                val filtered = if (searchQuery.isBlank()) {
                    list
                } else {
                    list.filter { it.title.contains(searchQuery, ignoreCase = true) }
                }
                DataResult.Success(filtered) as DataResult<List<ChannelVideo>>
            }
            .onStart { emit(DataResult.Loading) }
            .catch { emit(DataResult.Error(Exception(it))) }
    }

    override fun observeHistoryChannels(searchQuery: String): Flow<DataResult<List<ChannelVideo>>> {
        return dataSource.videos
            .map { list ->
                val history = list.take(2) // Fake history logic
                val filtered = if (searchQuery.isBlank()) {
                    history
                } else {
                    history.filter { it.title.contains(searchQuery, ignoreCase = true) }
                }
                DataResult.Success(filtered) as DataResult<List<ChannelVideo>>
            }
            .onStart { emit(DataResult.Loading) }
            .catch { emit(DataResult.Error(Exception(it))) }
    }

    override fun observeCategories(searchQuery: String): Flow<DataResult<List<ChannelCategory>>> {
        return dataSource.categories
            .map { list ->
                val filtered = if (searchQuery.isBlank()) {
                    list
                } else {
                    list.filter { it.name.contains(searchQuery, ignoreCase = true) }
                }
                DataResult.Success(filtered) as DataResult<List<ChannelCategory>>
            }
            .onStart { emit(DataResult.Loading) }
            .catch { emit(DataResult.Error(Exception(it))) }
    }

    override suspend fun toggleFavorite(videoId: String): DataResult<Unit> {
        return try {
            delay(300) // Simulate network
            dataSource.toggleFavorite(videoId)
            DataResult.Success(Unit)
        } catch (e: Exception) {
            DataResult.Error(e)
        }
    }

    override suspend fun addChannel(url: String): DataResult<Unit> {
        return try {
            delay(500)
            dataSource.addVideo(url)
            DataResult.Success(Unit)
        } catch (e: Exception) {
            DataResult.Error(e)
        }
    }
}
