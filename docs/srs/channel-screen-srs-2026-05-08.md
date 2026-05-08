# Đặc tả Chức năng (SRS): Màn hình Channel

## 1. Tổng quan
Tài liệu này mô tả chi tiết các thành phần giao diện và chức năng tương tác của màn hình **Channel**. Màn hình này cho phép người dùng quản lý và duyệt các kênh video được chia thành các tab: Tất cả kênh, Lịch sử xem và Danh mục.

## 2. Các thành phần chung và Trạng thái trống (Empty State)

### 2.1. Thanh điều hướng và Tìm kiếm (Top Bar & Search)
- **Thành phần UI:** 
  - Tiêu đề màn hình "Channel".
  - Ô nhập văn bản tìm kiếm (Search bar) có chữ mờ "Search".
  - Biểu tượng `X` ở góc phải thanh tìm kiếm (chỉ xuất hiện khi có văn bản).
- **Hành động của Người dùng & Phản hồi của Hệ thống:**
  - **Nhập từ khóa:** Khi người dùng nhập ký tự, hệ thống lập tức lọc kết quả danh sách bên dưới theo thời gian thực (real-time filtering).
  - **Bấm vào nút `X`:** Hệ thống xóa toàn bộ nội dung trong ô tìm kiếm và đặt danh sách trở lại trạng thái hiển thị mặc định.

### 2.2. Trạng thái trống (Empty State - Khi chưa thêm kênh)
- **Thành phần UI:** 
  - Biểu tượng danh sách trống lớn ở giữa màn hình.
  - Dòng chữ "No channels available. Import playlist to discover new channels."
  - Nút bấm `+ Add Channel`.
- **Hành động của Người dùng & Phản hồi của Hệ thống:**
  - **Bấm nút `+ Add Channel`:** Hệ thống hiển thị một Toast thông báo nội dung `added` (hiện chưa có chức năng chuyển trang).

## 3. Thanh điều hướng Tab và Tương tác danh sách

### 3.1. Thanh điều hướng Tab (Tab Bar / Segmented Control)
- **Thành phần UI:** Một thanh ngang ngay dưới ô tìm kiếm chứa 3 biểu tượng (icon) đại diện cho 3 danh sách: Danh sách tất cả kênh (Grid icon), Lịch sử xem (Clock icon), và Danh mục nhóm (Stack icon). Tab đang được chọn sẽ có nền màu nổi bật.
- **Hành động của Người dùng & Phản hồi của Hệ thống:**
  - **Chuyển Tab:** Người dùng có thể bấm trực tiếp vào từng icon hoặc **vuốt (swipe) sang trái/phải** ở phần màn hình bên dưới.
  - **Phản hồi:** Hệ thống cập nhật danh sách hiển thị tương ứng với Tab được chọn, kèm theo hiệu ứng chuyển cảnh mượt mà.

### 3.2. Danh sách kênh (Nội dung của Tab 1 và Tab 2)
- **Thành phần UI (Trên mỗi thẻ kênh):** 
  - Ảnh nền đại diện.
  - Tên kênh (ví dụ: "Demo Video 1").
  - Biểu tượng Trái tim (Favorites) ở góc trên bên phải.
  - Biểu tượng 3 chấm (Tùy chọn) ở góc dưới bên phải.
- **Hành động của Người dùng & Phản hồi của Hệ thống:**
  - **Bấm vào thẻ kênh (không chạm vào các icon):** Hệ thống hiển thị Toast thông báo `Đã chọn [Tên kênh]`.
  - **Bấm vào biểu tượng Trái tim:** Hệ thống thay đổi màu sắc/trạng thái của trái tim ngay lập tức (không hiển thị thêm thông báo).
  - **Bấm vào biểu tượng 3 chấm:** Hệ thống hiển thị Toast thông báo `Tính năng đang phát triển`.

### 3.3. Danh mục nhóm (Nội dung của Tab 3)
- **Thành phần UI (Trên mỗi thẻ danh mục):** 
  - Ảnh đại diện nhỏ bên trái.
  - Tên danh mục (ví dụ: "Meat").
  - Văn bản phụ mô tả số lượng kênh (ví dụ: "2 channels").
- **Hành động của Người dùng & Phản hồi của Hệ thống:**
  - **Bấm vào thẻ danh mục:** Hệ thống hiển thị Toast thông báo `Đã chọn danh mục [Tên danh mục]`.
