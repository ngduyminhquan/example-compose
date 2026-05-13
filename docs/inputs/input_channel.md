# Yêu cầu tính năng: Channel

## Tổng quan
Màn hình "Channel" là nơi người dùng có thể xem, tìm kiếm và quản lý các kênh/video của họ. Màn hình bao gồm một thanh tìm kiếm, các tab để chuyển đổi giữa các chế độ hiển thị, và danh sách các kênh hoặc danh mục.

## Thiết kế màn hình (Dựa trên 4 ảnh đính kèm)

### 1. Trạng thái trống (Empty State)
- **Top App Bar**: Tiêu đề "Channel" ở giữa. Có icon "Crown" ở bên trái và icon "Question mark" (Help/Info) ở bên phải.
- **Search Bar**: Ô tìm kiếm với placeholder là "Search" và icon kính lúp.
- **Nội dung**:
  - Icon dạng danh sách (Playlist) ở giữa màn hình.
  - Tiêu đề: "No channels available".
  - Mô tả phụ: "Import playlist to discover new channels".
  - Nút bấm (Button): "Add Channel" (Có icon dấu `+`, màu xanh tím).

### 2. Trạng thái danh sách kênh (Tab 1 - Grid Icon)
- **Search Bar**: Vẫn hiển thị ô tìm kiếm.
- **Tab Row**: Chứa 3 tab. Tab đầu tiên (Icon Grid/Square) đang được chọn (active).
- **Nội dung danh sách**:
  - Hiển thị danh sách các kênh (dạng card lớn).
  - Mỗi item bao gồm:
    - Ảnh thumbnail bao phủ toàn bộ card.
    - Tiêu đề (VD: "Demo Video 1") nằm ở góc dưới bên trái của ảnh.
    - Icon trái tim (Yêu thích) ở góc trên bên phải.
    - Icon ba chấm (Options menu) ở góc dưới bên phải.

### 3. Trạng thái lịch sử/đã xem (Tab 2 - Clock/History Icon)
- **Search Bar**: Có thể chứa từ khóa tìm kiếm (VD: "Demo Video 1") kèm theo icon `X` để xóa tìm kiếm.
- **Tab Row**: Tab thứ 2 (Icon Clock/History) đang được chọn.
- **Nội dung danh sách**: 
  - Hiển thị danh sách tương tự như Tab 1, có thể là lịch sử xem hoặc các video đã phát gần đây.

### 4. Trạng thái danh mục (Tab 3 - Layers/Category Icon)
- **Search Bar**: Hiển thị từ khóa tìm kiếm (VD: "Demo Video 1").
- **Tab Row**: Tab thứ 3 (Icon Stack/Layers) đang được chọn.
- **Nội dung danh sách**:
  - Hiển thị danh sách các danh mục.
  - Mỗi item danh mục bao gồm:
    - Ảnh vuông đại diện ở bên trái.
    - Tên danh mục (VD: "Meat", "Vegetables", "Bread"...) ở bên phải.
    - Số lượng kênh trong danh mục đó (VD: "2 channels", "3 channels"...).

## Tương tác người dùng
- Nhập từ khóa vào thanh tìm kiếm để lọc kết quả. Có thể nhấn `X` để xóa từ khóa.
- Nhấn vào các tab để chuyển đổi nội dung bên dưới (All Channels, History/Recent, Categories).
- Tại trạng thái trống, nhấn "Add Channel" để thực hiện thêm mới.
- Tại danh sách kênh, nhấn icon trái tim để thích/bỏ thích, nhấn icon ba chấm để mở menu lựa chọn.

---
*Lưu ý: Do hạn chế của hệ thống không thể tải và nhúng trực tiếp file ảnh từ khung chat vào project, nội dung UI đã được mô tả chi tiết bằng văn bản thay cho ảnh nhúng.*
