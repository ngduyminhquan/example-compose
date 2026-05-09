package com.android.examplecompose.channel.data

import com.android.examplecompose.channel.domain.ChannelRepository
import com.android.examplecompose.channel.domain.model.ChannelCategory
import com.android.examplecompose.channel.domain.model.ChannelVideo
import com.android.examplecompose.channel.domain.model.DataResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

class ChannelRepositoryImpl(
    private val dataSource: FakeChannelDataSource
) : ChannelRepository {

    override fun observeVideos(): Flow<DataResult<List<ChannelVideo>>> {
        return dataSource.observeVideos()
            .map { DataResult.Success(it) }
            .catch<DataResult<List<ChannelVideo>>> { emit(DataResult.Error(Exception(it))) }
    }

    override fun observeRecentVideos(): Flow<DataResult<List<ChannelVideo>>> {
        return dataSource.observeVideos()
            .map { videos -> DataResult.Success(videos.filter { it.isRecent }) }
            .catch<DataResult<List<ChannelVideo>>> { emit(DataResult.Error(Exception(it))) }
    }

    override fun observeCategories(): Flow<DataResult<List<ChannelCategory>>> {
        return dataSource.observeCategories()
            .map { DataResult.Success(it) }
            .catch<DataResult<List<ChannelCategory>>> { emit(DataResult.Error(Exception(it))) }
    }

    override suspend fun addChannel(): DataResult<Unit> {
        return try {
            dataSource.addChannel()
            DataResult.Success(Unit)
        } catch (e: Exception) {
            DataResult.Error(e)
        }
    }

    override suspend fun toggleFavorite(videoId: String): DataResult<Unit> {
        return try {
            dataSource.toggleFavorite(videoId)
            DataResult.Success(Unit)
        } catch (e: Exception) {
            DataResult.Error(e)
        }
    }
}
