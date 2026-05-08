# Thiết kế Kiến trúc: Màn hình Channel

## 1. Cấu trúc thư mục (Packages)
Dự án được phân chia theo Repository Pattern và các nguyên tắc Clean Architecture cơ bản.

```text
com.android.examplecompose
 ┣ 📂 data
 ┃ ┣ 📂 model
 ┃ ┃ ┣ 📜 Channel.kt
 ┃ ┃ ┗ 📜 Category.kt
 ┃ ┣ 📂 repository
 ┃ ┃ ┣ 📜 ChannelRepository.kt
 ┃ ┃ ┗ 📜 ChannelRepositoryImpl.kt
 ┃ ┗ 📂 source
 ┃   ┗ 📜 MockChannelDataSource.kt
 ┗ 📂 ui
   ┗ 📂 channel
     ┣ 📜 ChannelScreen.kt
     ┣ 📜 ChannelViewModel.kt
     ┗ 📜 ChannelContract.kt
```

## 2. Thiết kế UI Layer (Chuẩn MVI)
Theo quy tắc MVI (`viewmodel-mvi-rule.md`), trạng thái và sự kiện của màn hình Channel được thiết kế trong `ChannelContract.kt`:

### 2.1. UiState
Quản lý toàn bộ dữ liệu hiển thị trên màn hình.
```kotlin
data class ChannelUiState(
    val isLoading: Boolean = false,
    val searchKeyword: String = "",
    val currentTab: ChannelTab = ChannelTab.ALL,
    val channels: List<Channel> = emptyList(),
    val categories: List<Category> = emptyList()
)

enum class ChannelTab { ALL, HISTORY, CATEGORIES }
```

### 2.2. Intent
Định nghĩa các hành động từ người dùng (User Actions) gửi tới ViewModel.
```kotlin
sealed class ChannelIntent {
    data class OnSearch(val keyword: String) : ChannelIntent()
    data class OnTabChanged(val tab: ChannelTab) : ChannelIntent()
    object OnAddChannelClicked : ChannelIntent()
    data class OnChannelClicked(val channel: Channel) : ChannelIntent()
    data class OnFavoriteClicked(val channelId: String) : ChannelIntent()
    data class OnCategoryClicked(val category: Category) : ChannelIntent()
    data class OnMoreOptionsClicked(val channel: Channel) : ChannelIntent()
}
```

### 2.3. SideEffect
Xử lý các sự kiện xảy ra một lần (như hiển thị Toast).
```kotlin
sealed class ChannelSideEffect {
    data class ShowToast(val message: String) : ChannelSideEffect()
}
```

## 3. Thiết kế Data Layer & Interfaces
Theo quy tắc Data Layer (`repository-rule.md`), các phương thức trong Repository bắt buộc trả về `DataResult<T>`. Tạm thời dữ liệu sẽ được cung cấp từ `MockChannelDataSource`.

### 3.1. Models
```kotlin
data class Channel(
    val id: String, 
    val title: String, 
    val thumbnailUrl: String, 
    val isFavorite: Boolean
)

data class Category(
    val id: String, 
    val name: String, 
    val thumbnailUrl: String, 
    val channelCount: Int
)
```

### 3.2. Repository Interface
Interface được sử dụng bởi ViewModel để tương tác với Data Layer.

```kotlin
import kotlinx.coroutines.flow.Flow

interface ChannelRepository {
    // Lấy toàn bộ danh sách kênh (Tab 1)
    suspend fun getChannels(): DataResult<List<Channel>>
    
    // Lấy danh sách kênh đã xem (Tab 2)
    suspend fun getHistoryChannels(): DataResult<List<Channel>>
    
    // Lấy danh sách danh mục (Tab 3)
    suspend fun getCategories(): DataResult<List<Category>>
    
    // Tìm kiếm kênh theo từ khóa
    suspend fun searchChannels(keyword: String): DataResult<List<Channel>>
    
    // Chuyển đổi trạng thái Yêu thích của một kênh
    suspend fun toggleFavorite(channelId: String): DataResult<Unit>
}
```
