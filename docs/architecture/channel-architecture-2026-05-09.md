# Channel Screen Architecture

## 1. Source SRS

This design is based on `docs/srs/channel-screen-srs-2026-05-09.md`.

## 2. Current Project Context

- The app currently has a minimal Compose entry point in `MainActivity`.
- No existing feature package structure is present for the Channel screen.
- No dependency injection framework is currently configured.
- Repository Pattern is used as the base architecture.
- Manual dependency injection is used by creating dependencies outside consumers and passing them through constructors.

## 3. Proposed Package Structure

```text
app/src/main/java/com/android/examplecompose/
  channel/
    data/
      ChannelRepositoryImpl.kt
      FakeChannelDataSource.kt
    domain/
      ChannelRepository.kt
      model/
        ChannelCategory.kt
        ChannelTab.kt
        ChannelVideo.kt
        DataResult.kt
    ui/
      ChannelIntent.kt
      ChannelScreen.kt
      ChannelSideEffect.kt
      ChannelUiState.kt
      ChannelViewModel.kt
```

## 4. Domain Layer

The domain layer defines screen data models and the repository contract used by the UI layer.

### 4.1 Models

```kotlin
sealed interface DataResult<out T> {
    data class Success<out T>(val data: T) : DataResult<T>
    data class Error(val exception: Exception) : DataResult<Nothing>
    data object Loading : DataResult<Nothing>
}

enum class ChannelTab {
    All,
    Recent,
    Category,
}

data class ChannelVideo(
    val id: String,
    val title: String,
    val thumbnailUrl: String,
    val isFavorite: Boolean,
    val isRecent: Boolean,
)

data class ChannelCategory(
    val id: String,
    val name: String,
    val thumbnailUrl: String,
    val channelCount: Int,
)
```

### 4.2 Repository Interface

```kotlin
interface ChannelRepository {
    fun observeVideos(): Flow<DataResult<List<ChannelVideo>>>

    fun observeRecentVideos(): Flow<DataResult<List<ChannelVideo>>>

    fun observeCategories(): Flow<DataResult<List<ChannelCategory>>>

    suspend fun addChannel(): DataResult<Unit>

    suspend fun toggleFavorite(videoId: String): DataResult<Unit>
}
```

### 4.3 Interface Mapping To SRS

| SRS behavior | Repository function |
| --- | --- |
| Display all videos | `observeVideos()` |
| Display recent videos | `observeRecentVideos()` |
| Display category list | `observeCategories()` |
| Tap Add Channel and show success toast | `addChannel()` |
| Toggle favorite icon state | `toggleFavorite(videoId)` |

Search, tab selection, item click toast, category click toast, and menu toast are UI-state or one-time UI events. They do not require data-layer calls.

## 5. Data Layer

### 5.1 Responsibilities

- Provide fake in-memory video and category data for the Channel screen.
- Expose observable screen data through the repository.
- Update favorite state in memory when requested.
- Return all repository results through `DataResult`.

### 5.2 Components

- `FakeChannelDataSource`: owns in-memory video and category lists.
- `ChannelRepositoryImpl`: implements `ChannelRepository` and delegates data operations to `FakeChannelDataSource`.

### 5.3 Data Source Contract

```kotlin
class FakeChannelDataSource {
    fun observeVideos(): Flow<List<ChannelVideo>>

    fun observeCategories(): Flow<List<ChannelCategory>>

    suspend fun addChannel()

    suspend fun toggleFavorite(videoId: String)
}
```

## 6. UI Layer

The UI layer follows MVI.

### 6.1 UiState

```kotlin
data class ChannelUiState(
    val isLoading: Boolean = false,
    val selectedTab: ChannelTab = ChannelTab.All,
    val searchQuery: String = "",
    val videos: List<ChannelVideo> = emptyList(),
    val categories: List<ChannelCategory> = emptyList(),
    val hasNoResults: Boolean = false,
    val isEmpty: Boolean = false,
    val errorMessage: String? = null,
)
```

### 6.2 Intent

```kotlin
sealed class ChannelIntent {
    data object LoadChannel : ChannelIntent()
    data class SearchChanged(val query: String) : ChannelIntent()
    data object ClearSearch : ChannelIntent()
    data class SelectTab(val tab: ChannelTab) : ChannelIntent()
    data object AddChannelClicked : ChannelIntent()
    data class VideoClicked(val videoId: String) : ChannelIntent()
    data class CategoryClicked(val categoryId: String) : ChannelIntent()
    data class FavoriteClicked(val videoId: String) : ChannelIntent()
    data class VideoMenuClicked(val videoId: String) : ChannelIntent()
}
```

### 6.3 SideEffect

```kotlin
sealed class ChannelSideEffect {
    data class ShowToast(val message: String) : ChannelSideEffect()
}
```

### 6.4 ViewModel Responsibilities

- Expose `StateFlow<ChannelUiState>` for screen rendering.
- Expose `SharedFlow<ChannelSideEffect>` for toast messages.
- Handle intents directly through `onIntent(intent: ChannelIntent)` and a `when` block.
- Observe repository data for all videos, recent videos, and categories.
- Apply search filtering to the currently selected tab content.
- Update `selectedTab`, `searchQuery`, `hasNoResults`, and `isEmpty` in `ChannelUiState`.
- Emit toast side effects for Add Channel, video click, category click, and video menu click.
- Call `toggleFavorite(videoId)` when the favorite icon is tapped.

## 7. Manual Dependency Injection

Because no dependency injection framework is configured, dependencies should be created at the app composition boundary and passed through constructors.

```kotlin
val dataSource = FakeChannelDataSource()
val repository: ChannelRepository = ChannelRepositoryImpl(dataSource)
val viewModel = ChannelViewModel(repository)
```

No class should create its own repository dependency internally.

## 8. Implementation Notes

- The UI layer must not call `FakeChannelDataSource` directly.
- The UI layer communicates with the data layer only through `ChannelRepository`.
- List and object data exposed to the UI use `Flow<DataResult<T>>`.
- One-shot commands use `suspend fun` with `DataResult<T>`.
- Intents are not modeled as flows.
- Toasts are emitted through side effects.
