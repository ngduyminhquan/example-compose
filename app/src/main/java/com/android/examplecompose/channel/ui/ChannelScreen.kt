package com.android.examplecompose.channel.ui

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.examplecompose.R
import com.android.examplecompose.channel.domain.model.ChannelCategory
import com.android.examplecompose.channel.domain.model.ChannelTab
import com.android.examplecompose.channel.domain.model.ChannelVideo

@Composable
fun ChannelScreen(
    viewModel: ChannelViewModel
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(viewModel) {
        viewModel.sideEffect.collect { effect ->
            when (effect) {
                is ChannelSideEffect.ShowToast -> {
                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    ChannelScreenContent(
        uiState = uiState,
        onIntent = viewModel::onIntent
    )
}

@Composable
fun ChannelScreenContent(
    uiState: ChannelUiState,
    onIntent: (ChannelIntent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ChannelColors.Background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        TopBar()

        SearchBar(
            query = uiState.searchQuery,
            onQueryChange = { onIntent(ChannelIntent.SearchChanged(it)) },
            onClear = { onIntent(ChannelIntent.ClearSearch) }
        )

        if (!uiState.isEmpty) {
            TabBar(
                selectedTab = uiState.selectedTab,
                onTabSelected = { onIntent(ChannelIntent.SelectTab(it)) }
            )
        }

        Box(modifier = Modifier.weight(1f)) {
            if (uiState.isEmpty) {
                EmptyState(onAddClick = { onIntent(ChannelIntent.AddChannelClicked) })
            } else {
                // Filter the list based on search query
                val query = uiState.searchQuery.lowercase()

                if (uiState.selectedTab == ChannelTab.Category) {
                    val filteredCategories = uiState.categories.filter {
                        it.name.lowercase().contains(query)
                    }
                    CategoryList(
                        categories = filteredCategories,
                        onCategoryClick = { onIntent(ChannelIntent.CategoryClicked(it.id)) }
                    )
                } else {
                    val filteredVideos = uiState.videos.filter {
                        it.title.lowercase().contains(query)
                    }
                    VideoList(
                        videos = filteredVideos,
                        onVideoClick = { onIntent(ChannelIntent.VideoClicked(it.id)) },
                        onFavoriteClick = { onIntent(ChannelIntent.FavoriteClicked(it.id)) },
                        onMenuClick = { onIntent(ChannelIntent.VideoMenuClicked(it.id)) }
                    )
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
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_channel),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier.size(24.dp)
        )

        Text(
            text = stringResource(id = R.string.channel_title),
            color = ChannelColors.PrimaryBlue,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Icon(
            painter = painterResource(id = R.drawable.ic_help),
            contentDescription = stringResource(id = R.string.channel_help),
            tint = ChannelColors.TabInactiveIcon,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
private fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onClear: () -> Unit
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .height(56.dp),
        placeholder = {
            Text(
                text = stringResource(id = R.string.channel_search_placeholder),
                color = ChannelColors.TabInactiveIcon
            )
        },
        leadingIcon = {
            Icon(
                painter = painterResource(id = R.drawable.ic_search),
                contentDescription = null,
                tint = ChannelColors.TabInactiveIcon
            )
        },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = onClear) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_close_circle),
                        contentDescription = stringResource(id = R.string.channel_clear_search),
                        tint = ChannelColors.TabInactiveIcon
                    )
                }
            }
        },
        shape = RoundedCornerShape(28.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = ChannelColors.SearchBorder,
            unfocusedBorderColor = ChannelColors.SearchBorder,
            focusedContainerColor = ChannelColors.CardBackground,
            unfocusedContainerColor = ChannelColors.CardBackground
        ),
        singleLine = true
    )
}

@Composable
private fun TabBar(
    selectedTab: ChannelTab,
    onTabSelected: (ChannelTab) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .background(ChannelColors.CardBackground, RoundedCornerShape(28.dp))
            .padding(4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        TabItem(
            iconRes = R.drawable.ic_all,
            isSelected = selectedTab == ChannelTab.All,
            onClick = { onTabSelected(ChannelTab.All) },
            modifier = Modifier.weight(1f)
        )
        TabItem(
            iconRes = R.drawable.ic_recent,
            isSelected = selectedTab == ChannelTab.Recent,
            onClick = { onTabSelected(ChannelTab.Recent) },
            modifier = Modifier.weight(1f)
        )
        TabItem(
            iconRes = R.drawable.ic_category,
            isSelected = selectedTab == ChannelTab.Category,
            onClick = { onTabSelected(ChannelTab.Category) },
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun TabItem(
    iconRes: Int,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(40.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(if (isSelected) ChannelColors.TabActiveBackground else Color.Transparent)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            tint = if (isSelected) ChannelColors.PrimaryBlue else ChannelColors.TabInactiveIcon,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
private fun EmptyState(
    onAddClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_list),
            contentDescription = null,
            tint = ChannelColors.TabInactiveIcon,
            modifier = Modifier.size(64.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(id = R.string.channel_empty_title),
            color = ChannelColors.TextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = stringResource(id = R.string.channel_empty_message),
            color = ChannelColors.TextSecondary,
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onAddClick,
            colors = ButtonDefaults.buttonColors(containerColor = ChannelColors.PrimaryBlue),
            shape = RoundedCornerShape(24.dp),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_add),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(id = R.string.channel_add_channel),
                color = Color.White,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun VideoList(
    videos: List<ChannelVideo>,
    onVideoClick: (ChannelVideo) -> Unit,
    onFavoriteClick: (ChannelVideo) -> Unit,
    onMenuClick: (ChannelVideo) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(videos, key = { it.id }) { video ->
            VideoItem(
                video = video,
                onClick = { onVideoClick(video) },
                onFavoriteClick = { onFavoriteClick(video) },
                onMenuClick = { onMenuClick(video) }
            )
        }
    }
}

@Composable
private fun VideoItem(
    video: ChannelVideo,
    onClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    onMenuClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Placeholder for thumbnail, normally uses AsyncImage
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(ChannelColors.TextSecondary)
            )

            // Bottom Gradient for Text Readability
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .align(Alignment.BottomCenter)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f))
                        )
                    )
            )

            // Title
            Text(
                text = video.title,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
            )

            // Favorite Icon
            IconButton(
                onClick = onFavoriteClick,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .background(Color.Black.copy(alpha = 0.3f), CircleShape)
                    .size(36.dp)
            ) {
                Icon(
                    painter = painterResource(id = if (video.isFavorite) R.drawable.ic_favorite else R.drawable.property_1_outline), // assuming property_1_outline is unselected heart
                    contentDescription = stringResource(id = R.string.channel_favorite),
                    tint = if (video.isFavorite) Color.Red else Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }

            // Menu Icon
            IconButton(
                onClick = onMenuClick,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(8.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_list), // Use More options if available, placeholder list icon
                    contentDescription = stringResource(id = R.string.channel_more_options),
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@Composable
private fun CategoryList(
    categories: List<ChannelCategory>,
    onCategoryClick: (ChannelCategory) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(categories, key = { it.id }) { category ->
            CategoryItem(
                category = category,
                onClick = { onCategoryClick(category) }
            )
        }
    }
}

@Composable
private fun CategoryItem(
    category: ChannelCategory,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = ChannelColors.CardBackground),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            // Thumbnail Placeholder
            Box(
                modifier = Modifier
                    .width(100.dp)
                    .fillMaxSize()
                    .background(ChannelColors.TextSecondary)
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp)
                    .align(Alignment.CenterVertically),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = category.name,
                    color = ChannelColors.TextPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(id = R.string.channel_count, category.channelCount),
                    color = ChannelColors.TextSecondary,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChannelScreenEmptyPreview() {
    ChannelScreenContent(
        uiState = ChannelUiState(isEmpty = true),
        onIntent = {}
    )
}

@Preview(showBackground = true)
@Composable
fun ChannelScreenVideosPreview() {
    ChannelScreenContent(
        uiState = ChannelUiState(
            isEmpty = false,
            selectedTab = ChannelTab.All,
            videos = listOf(
                ChannelVideo("1", "Demo Video 1", "", true, true),
                ChannelVideo("2", "Demo Video 2", "", false, true)
            )
        ),
        onIntent = {}
    )
}

@Preview(showBackground = true)
@Composable
fun ChannelScreenCategoriesPreview() {
    ChannelScreenContent(
        uiState = ChannelUiState(
            isEmpty = false,
            selectedTab = ChannelTab.Category,
            categories = listOf(
                ChannelCategory("c1", "Meat", "", 2),
                ChannelCategory("c2", "Vegetables", "", 3)
            )
        ),
        onIntent = {}
    )
}
