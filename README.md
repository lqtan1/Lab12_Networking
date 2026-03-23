# Lab12_Networking

Dự án này là một ứng dụng Android được phát triển bằng **Java**, minh họa các khái niệm cơ bản về tương tác với API REST và phân tích cú pháp JSON cơ bản bằng cách sử dụng các thư viện tích hợp sẵn của Android/Java.

## Mục tiêu
Mục tiêu chính của ứng dụng này là lấy một danh sách bài đăng (posts) từ một API công khai, miễn phí và hiển thị động tiêu đề của bài đăng đầu tiên cho người dùng.

## Các Tính năng Chính
1.  **Tiêu thụ API REST:** Gửi **Yêu cầu GET** đến `https://jsonplaceholder.typicode.com/posts`.
2.  **Triển khai Mạng:** Sử dụng lớp **`HttpURLConnection`** tiêu chuẩn của Java để giao tiếp mạng.
3.  **Phân tích cú pháp JSON:** Tự tay phân tích chuỗi JSON trả về bằng cách sử dụng gói **`org.json`** (`JSONObject` và `JSONArray`) để trích xuất dữ liệu cần thiết (`title`).
4.  **Xử lý Bất đồng bộ:** Tất cả các hoạt động mạng được thực thi an toàn bên ngoài luồng chính bằng **`ExecutorService`** để ngăn chặn lỗi ANR (Application Not Responding). Các cập nhật giao diện người dùng được điều phối về luồng chính bằng **`Handler`**.
5.  **UI Hiện đại (Material 3 & Edge-to-Edge):**
    *   Giao diện người dùng được xây dựng bằng **Hệ thống View Android (XML)** và được tạo kiểu theo hướng dẫn của **Material Design 3**, có bảng màu sống động.
    *   Bố cục hỗ trợ hiển thị **Edge-to-Edge**, đảm bảo nội dung mở rộng xuống dưới các thanh hệ thống.

## Yêu cầu Tiên quyết
*   Đã cài đặt Android Studio.
-   `minSdk` được đặt thành **API Cấp 27** (Cần thiết cho một số tính năng M3/Theming được sử dụng).

## Cách Chạy
1.  Mở dự án trong Android Studio.
2.  Đảm bảo đồng bộ hóa Gradle thành công (nó sẽ tự động phân giải các phần phụ thuộc).
3.  Triển khai ứng dụng lên trình giả lập hoặc thiết bị vật lý chạy Android 5.0 (Lollipop) trở lên.

Ứng dụng sẽ tự động lấy và hiển thị tiêu đề bài đăng đầu tiên khi khởi chạy. Bạn có thể nhấp vào nút **"Refresh Data"** để tải lại dữ liệu.

---
*Dự án này được hoàn thành như một phần của bài tập Phòng thí nghiệm Mạng Android.*
"