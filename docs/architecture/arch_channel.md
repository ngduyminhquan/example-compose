# Tài Liệu Thiết Kế Kiến Trúc - Màn hình Channel

## 1. Cấu trúc thư mục (Tree)
```text
app/src/main/java/com/android/examplecompose/
├── domain/
│   ├── model/
│   │   ├── ChannelVideo.kt         // Data class mô tả video
│   │   └── ChannelCategory.kt      // Data class mô tả danh mục
│   └── repository/
│       └── ChannelRepository.kt    // Interface cho tầng Data
├── data/
│   ├── source/
│   │   └── FakeChannelDataSource.kt // Nguồn cấp data giả (mock)
│   └── repository/
│       └── ChannelRepositoryImpl.kt // Implement của ChannelRepository
└── ui/
    └── channel/
        ├── ChannelScreen.kt        // UI hiển thị (Compose)
        ├── ChannelContract.kt      // Định nghĩa MVI: UiState, Intent, SideEffect
        └── ChannelViewModel.kt     // Xử lý logic MVI
```

## 2. Thiết Kế UI Layer (MVI)
Thực hiện theo kiến trúc MVI. Tất cả các thành phần được định nghĩa trong `ChannelContract.kt`.

### UiState
Quản lý toàn bộ trạng thái hiển thị của màn hình.
- `isLoading`: Boolean (hiển thị vòng xoay tải dữ liệu nếu cần).
- `searchQuery`: String (nội dung đang tìm kiếm).
- `activeTab`: Enum hoặc Sealed Class (chỉ định tab đang chọn: All Channels, History, Categories).
- `channels`: List<ChannelVideo> (danh sách video hiển thị cho Tab 1 & Tab 2).
- `categories`: List<ChannelCategory> (danh sách danh mục hiển thị cho Tab 3).
- `errorMessage`: String? (hiển thị lỗi nếu có).

### Intent
Các sự kiện người dùng tương tác:
- `Search(query: String)`: Gõ vào ô tìm kiếm.
- `ClearSearch`: Nhấn nút X trên thanh tìm kiếm.
- `ChangeTab(tab)`: Đổi sang tab khác.
- `ClickAddChannel`: Nhấn nút Add ở Empty state.
- `ClickVideo(video)`: Nhấn vào 1 video trong danh sách.
- `ToggleFavorite(video)`: Nhấn nút trái tim.
- `ClickVideoOptions(video)`: Nhấn icon 3 chấm.
- `ClickCategory(category)`: Nhấn vào một danh mục ở Tab 3.

### SideEffect
Các sự kiện chỉ xảy ra một lần (One-shot event):
- `ShowToast(message: String)`: Hiện Toast thông báo.

## 3. Thiết Kế Data Layer
- **FakeChannelDataSource**: Đóng vai trò cung cấp dữ liệu cứng (mock data) thay cho API thực tế.
- **ChannelRepositoryImpl**: Triển khai `ChannelRepository`, nhận data từ DataSource và trả về dữ liệu dưới dạng `Flow<DataResult<T>>` và `DataResult<T>`.

## 4. Định nghĩa Repository Interface
```kotlin
package com.android.examplecompose.domain.repository

import com.android.examplecompose.domain.model.ChannelCategory
import com.android.examplecompose.domain.model.ChannelVideo
import com.android.examplecompose.domain.model.DataResult
import kotlinx.coroutines.flow.Flow

interface ChannelRepository {
    /**
     * Lấy danh sách tất cả kênh/video. Hỗ trợ lọc theo searchQuery.
     */
    fun observeAllChannels(searchQuery: String = ""): Flow<DataResult<List<ChannelVideo>>>
    
    /**
     * Lấy danh sách video đã xem/lịch sử. Hỗ trợ lọc theo searchQuery.
     */
    fun observeHistoryChannels(searchQuery: String = ""): Flow<DataResult<List<ChannelVideo>>>
    
    /**
     * Lấy danh sách danh mục. Hỗ trợ lọc theo searchQuery.
     */
    fun observeCategories(searchQuery: String = ""): Flow<DataResult<List<ChannelCategory>>>
    
    /**
     * Thay đổi trạng thái yêu thích của một video.
     */
    suspend fun toggleFavorite(videoId: String): DataResult<Unit>
    
    /**
     * Thêm một kênh mới từ URL.
     */
    suspend fun addChannel(url: String): DataResult<Unit>
}
```
