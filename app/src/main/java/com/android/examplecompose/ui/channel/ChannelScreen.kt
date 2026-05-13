package com.android.examplecompose.ui.channel

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.android.examplecompose.R
import com.android.examplecompose.domain.model.ChannelCategory
import com.android.examplecompose.domain.model.ChannelTab
import com.android.examplecompose.domain.model.ChannelVideo
import com.android.examplecompose.ui.theme.*

@Composable
fun ChannelScreen(
    uiState: ChannelUiState,
    onIntent: (ChannelIntent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundSurface)
    ) {
        TopBar()
        SearchBar(
            query = uiState.searchQuery,
            onQueryChange = { onIntent(ChannelIntent.Search(it)) },
            onClearSearch = { onIntent(ChannelIntent.ClearSearch) }
        )
        TabRowView(
            activeTab = uiState.activeTab,
            onTabSelected = { onIntent(ChannelIntent.ChangeTab(it)) }
        )

        Box(modifier = Modifier.fillMaxSize()) {
            if (uiState.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                when (uiState.activeTab) {
                    ChannelTab.ALL_CHANNELS, ChannelTab.HISTORY -> {
                        if (uiState.channels.isEmpty()) {
                            if (uiState.searchQuery.isEmpty() && uiState.activeTab == ChannelTab.ALL_CHANNELS) {
                                EmptyStateView(onAddClick = { onIntent(ChannelIntent.ClickAddChannel) })
                            } else {
                                Text(
                                    text = stringResource(R.string.channel_search_results_empty),
                                    modifier = Modifier.align(Alignment.Center)
                                )
                            }
                        } else {
                            VideoListView(
                                videos = uiState.channels,
                                onVideoClick = { onIntent(ChannelIntent.ClickVideo(it)) },
                                onFavoriteClick = { onIntent(ChannelIntent.ToggleFavorite(it)) },
                                onOptionsClick = { onIntent(ChannelIntent.ClickVideoOptions(it)) }
                            )
                        }
                    }
                    ChannelTab.CATEGORIES -> {
                        if (uiState.categories.isEmpty()) {
                            Text(
                                text = stringResource(R.string.channel_search_results_empty),
                                modifier = Modifier.align(Alignment.Center)
                            )
                        } else {
                            CategoryListView(
                                categories = uiState.categories,
                                onCategoryClick = { onIntent(ChannelIntent.ClickCategory(it)) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_channel),
            contentDescription = null,
            tint = PurplePrimary,
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = stringResource(id = R.string.channel_title),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = PurplePrimary
        )
        Icon(
            painter = painterResource(id = R.drawable.ic_help),
            contentDescription = stringResource(id = R.string.channel_help),
            tint = TextSecondary,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
private fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onClearSearch: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .height(48.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(BackgroundCard)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(id = R.drawable.ic_search),
                contentDescription = null,
                tint = TextSecondary,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Box(modifier = Modifier.weight(1f)) {
                if (query.isEmpty()) {
                    Text(
                        text = stringResource(id = R.string.channel_search_placeholder),
                        color = TextSecondary,
                        fontSize = 14.sp
                    )
                }
                BasicTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
            if (query.isNotEmpty()) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_close_circle),
                    contentDescription = stringResource(id = R.string.channel_clear_search),
                    tint = TextSecondary,
                    modifier = Modifier
                        .size(20.dp)
                        .clickable { onClearSearch() }
                )
            }
        }
    }
}

@Composable
private fun TabRowView(
    activeTab: ChannelTab,
    onTabSelected: (ChannelTab) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .height(48.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(BackgroundCard),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TabItem(
            modifier = Modifier.weight(1f),
            iconRes = R.drawable.ic_all,
            isSelected = activeTab == ChannelTab.ALL_CHANNELS,
            onClick = { onTabSelected(ChannelTab.ALL_CHANNELS) }
        )
        TabItem(
            modifier = Modifier.weight(1f),
            iconRes = R.drawable.ic_recent,
            isSelected = activeTab == ChannelTab.HISTORY,
            onClick = { onTabSelected(ChannelTab.HISTORY) }
        )
        TabItem(
            modifier = Modifier.weight(1f),
            iconRes = R.drawable.ic_category,
            isSelected = activeTab == ChannelTab.CATEGORIES,
            onClick = { onTabSelected(ChannelTab.CATEGORIES) }
        )
    }
}

@Composable
private fun TabItem(
    modifier: Modifier = Modifier,
    iconRes: Int,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .padding(4.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(if (isSelected) PurpleLight else Color.Transparent)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            tint = if (isSelected) PurplePrimary else TextSecondary,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
private fun EmptyStateView(onAddClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_list),
            contentDescription = null,
            tint = TextSecondary.copy(alpha = 0.5f),
            modifier = Modifier.size(64.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(id = R.string.channel_empty_title),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = stringResource(id = R.string.channel_empty_message),
            fontSize = 14.sp,
            color = TextSecondary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onAddClick,
            colors = ButtonDefaults.buttonColors(containerColor = PurplePrimary),
            shape = RoundedCornerShape(24.dp),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_add),
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = stringResource(id = R.string.channel_add_channel))
        }
    }
}

@Composable
private fun VideoListView(
    videos: List<ChannelVideo>,
    onVideoClick: (ChannelVideo) -> Unit,
    onFavoriteClick: (ChannelVideo) -> Unit,
    onOptionsClick: (ChannelVideo) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(videos, key = { it.id }) { video ->
            VideoCardItem(
                video = video,
                onClick = { onVideoClick(video) },
                onFavoriteClick = { onFavoriteClick(video) },
                onOptionsClick = { onOptionsClick(video) }
            )
        }
    }
}

@Composable
private fun VideoCardItem(
    video: ChannelVideo,
    onClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    onOptionsClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() }
    ) {
        AsyncImage(
            model = video.imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        
        // Gradient overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.3f))
        )

        // Favorite icon
        Icon(
            painter = painterResource(id = R.drawable.ic_favorite),
            contentDescription = null,
            tint = if (video.isFavorite) Color.Red else Color.White,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(12.dp)
                .size(24.dp)
                .clickable { onFavoriteClick() }
        )

        // Title
        Text(
            text = video.title,
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        )

        // Options icon
        Icon(
            imageVector = Icons.Default.MoreVert,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(12.dp)
                .clickable { onOptionsClick() }
        )
    }
}

@Composable
private fun CategoryListView(
    categories: List<ChannelCategory>,
    onCategoryClick: (ChannelCategory) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(categories, key = { it.id }) { category ->
            CategoryCardItem(
                category = category,
                onClick = { onCategoryClick(category) }
            )
        }
    }
}

@Composable
private fun CategoryCardItem(
    category: ChannelCategory,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(BackgroundCard)
            .clickable { onClick() }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = category.imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(64.dp)
                .clip(RoundedCornerShape(8.dp))
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(
                text = category.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = stringResource(id = R.string.channel_count, category.channelCount),
                fontSize = 14.sp,
                color = TextSecondary
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ChannelScreenEmptyPreview() {
    ChannelScreen(
        uiState = ChannelUiState(activeTab = ChannelTab.ALL_CHANNELS),
        onIntent = {}
    )
}

@Preview(showBackground = true)
@Composable
private fun ChannelScreenListPreview() {
    ChannelScreen(
        uiState = ChannelUiState(
            activeTab = ChannelTab.ALL_CHANNELS,
            channels = listOf(
                ChannelVideo("1", "Demo Video 1", "", false),
                ChannelVideo("2", "Demo Video 2", "", true)
            )
        ),
        onIntent = {}
    )
}

@Preview(showBackground = true)
@Composable
private fun ChannelScreenCategoriesPreview() {
    ChannelScreen(
        uiState = ChannelUiState(
            activeTab = ChannelTab.CATEGORIES,
            categories = listOf(
                ChannelCategory("1", "Meat", "", 2),
                ChannelCategory("2", "Vegetables", "", 3)
            )
        ),
        onIntent = {}
    )
}
