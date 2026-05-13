# Đặc tả Yêu cầu Phần mềm (SRS) - Màn hình Channel

## 1. Giới thiệu
Tài liệu này đặc tả các yêu cầu chức năng cho màn hình Channel. Mục tiêu của màn hình này là cho phép người dùng quản lý, tìm kiếm và xem danh sách các video, cũng như các danh mục video của họ.

## 2. Các thành phần Giao diện (UI Components)

### 2.1. Top App Bar
- **Icon Trái**: Icon "Crown" (Vương miện).
- **Tiêu đề**: Hiển thị text "Channel" ở giữa.
- **Icon Phải**: Icon "Question mark" (Trợ giúp/Thông tin).

### 2.2. Search Bar
- Ô nhập liệu văn bản với placeholder là "Search".
- Có icon kính lúp ở đầu ô nhập.
- Có icon "X" ở cuối ô nhập (hiển thị khi có văn bản) để xóa nhanh nội dung tìm kiếm.

### 2.3. Tab Row
- Gồm 3 tab để chuyển đổi nội dung:
  - **Tab 1**: Icon Grid/Square (Danh sách tất cả video).
  - **Tab 2**: Icon Clock/History (Danh sách video đã xem/lịch sử).
  - **Tab 3**: Icon Stack/Layers (Danh mục video).

### 2.4. Vùng nội dung chính (Content Area)

#### 2.4.1. Trạng thái Trống (Empty State)
- Hiển thị khi không có kênh/video nào trong danh sách.
- Icon: Hình danh sách (Playlist).
- Tiêu đề: "No channels available".
- Mô tả phụ: "Import playlist to discover new channels".
- Nút bấm (Button): Nút "Add Channel" có màu xanh tím và kèm icon dấu `+`.

#### 2.4.2. Danh sách Video (Hiển thị ở Tab 1 và Tab 2)
- Danh sách cuộn dọc chứa các thẻ (card) video lớn.
- Mỗi thẻ video bao gồm:
  - **Ảnh Thumbnail**: Hình nền bao phủ toàn bộ thẻ.
  - **Tiêu đề**: Tên của video (VD: "Demo Video 1") nằm ở góc dưới bên trái.
  - **Icon Trái tim**: Nằm ở góc trên bên phải (hiển thị trạng thái yêu thích).
  - **Icon Ba chấm**: Nằm ở góc dưới bên phải (menu tùy chọn).

#### 2.4.3. Danh sách Danh mục (Hiển thị ở Tab 3)
- Danh sách cuộn dọc chứa các thẻ (card) danh mục.
- Mỗi thẻ danh mục bao gồm:
  - **Ảnh đại diện**: Ảnh vuông bo góc nằm bên trái thẻ.
  - **Tên danh mục**: Nằm bên phải ảnh (VD: "Meat", "Vegetables").
  - **Số lượng kênh**: Nằm dưới tên danh mục (VD: "2 channels").

## 3. Tương tác Người dùng và Phản hồi Hệ thống (User & System Actions)

| Tương tác của Người dùng (User Action) | Phản hồi của Hệ thống (System Action) |
| :--- | :--- |
| Nhập từ khóa vào **Search Bar** | Lọc danh sách hiện tại theo từ khóa ngay lập tức (Search as you type). |
| Nhấn vào **Icon "X"** trên Search Bar | Xóa trống từ khóa đang nhập và khôi phục hiển thị toàn bộ danh sách. |
| Nhấn vào một trong các **Tab** | Chuyển đổi vùng nội dung hiển thị bên dưới tương ứng với tab được chọn. |
| Nhấn nút **"Add Channel"** (Empty State) | Hiển thị thông báo (Toast) "Add thành công" (chức năng thêm thực tế chưa triển khai). |
| Nhấn vào một **Thẻ Video** (Tab 1, Tab 2) | Hiển thị thông báo (Toast) chứa tên video tương ứng. |
| Nhấn vào **Icon Trái tim** (trên Thẻ Video) | Cập nhật và thay đổi trạng thái Yêu thích/Bỏ yêu thích (Favorite/Unfavorite) của video đó. |
| Nhấn vào **Icon Ba chấm** (trên Thẻ Video)| Hiển thị thông báo (Toast) báo hiệu mở menu tùy chọn. |
| Nhấn vào một **Thẻ Danh mục** (Tab 3) | Hiển thị thông báo (Toast) chứa tên danh mục tương ứng. |
