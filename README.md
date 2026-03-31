# THIẾT KẾ HỆ THỐNG QUẢN LÝ CYBER GAMING (JAVA CORE + JDBC)
**Mã dự án:** PRJ-CYBER-JAVA-04  
**Tác giả:** Đặng Quốc Toàn  
**Kiến trúc:** 3-Tier Architecture (Presentation - Service - DAO)

---

## I. THIẾT KẾ CƠ SỞ DỮ LIỆU (DATABASE SCHEMA)
Hệ thống sử dụng MySQL với các bảng được chuẩn hóa để đảm bảo tính toàn vẹn dữ liệu.

### 1. Bảng users (Người dùng & Phân quyền)

- `user_id` (INT, PK, AUTO_INCREMENT)
- `username` (VARCHAR, UNIQUE)
- `password_hash` (VARCHAR) - Đáp ứng yêu cầu bảo mật
- `full_name` (VARCHAR)
- `phone` (VARCHAR)
- `balance` (DECIMAL) - Cho tính năng Ví điện tử nội bộ
- `role` (ENUM: 'ADMIN', 'STAFF', 'CUSTOMER')

### 2. Bảng pc_zones (Khu vực máy)

- `zone_id` (INT, PK, AUTO_INCREMENT)
- `zone_name` (VARCHAR) - Ví dụ: Standard, VIP, Stream Room
- `price_per_hour` (DECIMAL)

### 3. Bảng pcs (Máy trạm)

- `pc_id` (INT, PK, AUTO_INCREMENT)
- `pc_name` (VARCHAR)
- `zone_id` (INT, FK)
- `status` (ENUM: 'AVAILABLE', 'IN_USE', 'MAINTENANCE', 'BOOKED')

### 4. Bảng products (Sản phẩm F&B & Dịch vụ)

- `product_id` (INT, PK, AUTO_INCREMENT)
- `product_name` (VARCHAR)
- `description` (TEXT)
- `price` (DECIMAL)
- `stock_quantity` (INT) - Cho tính năng Quản lý kho
- `category` (ENUM: 'FOOD', 'DRINK', 'CARD')

### 5. Bảng bookings (Đặt máy & Sử dụng máy)

- `customer_id` (INT, FK)
- `pc_id` (INT, FK)
- `start_time` (DATETIME)
- `expected_end_time` (DATETIME)
- `actual_end_time` (DATETIME, NULLABLE)
- `status` (ENUM: 'PENDING', 'ACTIVE', 'COMPLETED', 'CANCELLED')
- `total_fee` (DECIMAL) - Tính toán khi kết thúc

### 6. Bảng orders (Hóa đơn F&B)

- `order_id` (INT, PK, AUTO_INCREMENT)
- `booking_id` (INT, FK, NULLABLE) - Liên kết với phiên chơi máy hiện tại
- `customer_id` (INT, FK)
- `order_time` (DATETIME)
- `status` (ENUM: 'PENDING', 'PREPARING', 'SERVED', 'PAID')
- `total_amount` (DECIMAL)
- `discount_code` (VARCHAR, NULLABLE) - Cho tính năng Khuyến mãi

### 7. Bảng order_details (Chi tiết hóa đơn)

- `detail_id` (INT, PK, AUTO_INCREMENT)
- `order_id` (INT, FK)
- `product_id` (INT, FK)
- `quantity` (INT)
- `unit_price` (DECIMAL) - Lưu giá tại thời điểm mua, tránh việc đổi giá sau này làm sai báo cáo

### 8. Bảng transactions (Lịch sử giao dịch ví điện tử)

- `transaction_id` (INT, PK, AUTO_INCREMENT)
- `user_id` (INT, FK)
- `amount` (DECIMAL)
- `transaction_type` (ENUM: 'DEPOSIT', 'PAYMENT', 'REFUND')
- `description` (VARCHAR)
- `created_at` (DATETIME)

## II. CẤU TRÚC DỰ ÁN (PROJECT TREE)
Tổ chức code theo chuẩn Clean Code giúp dễ dàng quản lý và nâng cấp.

```text
Cyber_Center_Management_System/
├── lib/                        # Chứa file mysql-connector-java.jar
├── sql/
│   └── init_database.sql       # File script tạo table và data mẫu
└── src/
    └── main/
        └── java/
            └── com.cyber/           # Package theo chuẩn (domain ngược)
                ├── Main.java   # Điểm chạy chương trình (Main menu)
                ├── config/
                │   └── DBConnection.java   # Singleton kết nối JDBC
                ├── model/                   # Các lớp Model (POJO)
                │   ├── User.java
                │   ├── PCZone.java
                │   ├── PC.java
                │   ├── Product.java
                │   ├── Booking.java
                │   ├── Order.java
                │   ├── OrderDetail.java
                │   └── Transaction.java
                ├── dao/                      # Data Access Object (Chỉ SQL)
                │   ├── UserDAO.java
                │   ├── PCZoneDAO.java
                │   ├── PCDAO.java
                │   ├── ProductDAO.java
                │   ├── BookingDAO.java
                │   ├── OrderDAO.java
                │   ├── OrderDetailDAO.java
                │   └── TransactionDAO.java
                ├── dao/impl/                 # Implement các interface DAO
                │   ├── UserDAOImpl.java
                │   ├── PCZoneDAOImpl.java
                │   ├── PCDAOImpl.java
                │   ├── ProductDAOImpl.java
                │   ├── BookingDAOImpl.java
                │   ├── OrderDAOImpl.java
                │   ├── OrderDetailDAOImpl.java
                │   └── TransactionDAOImpl.java
                ├── service/                  # Business Logic (Tính toán, check logic)
                │   ├── AuthService.java
                │   ├── PCService.java
                │   ├── ProductService.java
                │   ├── BookingService.java
                │   ├── OrderService.java
                │   ├── WalletService.java
                │   └── ReportService.java
                ├── service/impl/
                │   ├── AuthServiceImpl.java
                │   ├── PCServiceImpl.java
                │   ├── ProductServiceImpl.java
                │   ├── BookingServiceImpl.java
                │   ├── OrderServiceImpl.java
                │   ├── WalletServiceImpl.java
                │   └── ReportServiceImpl.java
                ├── controller/               # Điều phối View và Service
                │   ├── controller/
                │   ├── AuthController.java
                │   ├── AdminController.java
                │   ├── StaffController.java
                │   └── CustomerController.java
                ├── view/                     # Hiển thị Console
                │   ├── MenuUI.java
                │   ├── AuthView.java
                │   ├── AdminView.java
                │   ├── StaffView.java
                │   ├── CustomerView.java
                │   └── ComponentView.java        # Giao diện quản trị
                ├── util/                     # Công cụ hỗ trợ
                │   ├── DBConnection.java
                │   ├── PasswordHasher.java
                │   ├── InputValidator.java
                │   ├── ColorConsole.java
                │   ├── TablePrinter.java
                │   └── DateFormatter.java
                └── exception/                # Custom Exceptions
                    ├── DatabaseConnectionException.java
                    ├── AuthenticationException.java
                    ├── InsufficientBalanceException.java
                    ├── OutOfStockException.java
                    └── UnauthorizedException.java
```

## III. LUỒNG XỬ LÝ (FLOW)

### 1. Luồng Khởi động & Xác thực (Authentication Flow)
**Đây là "cửa ngõ" vào hệ thống, áp dụng cho mọi user.**
- Khởi động: Main.java gọi DBConfig để mở kết nối JDBC. Hiển thị Menu Login/Register.
- Đăng ký (Customer): * Nhập thông tin -> InputValidator check định dạng (SĐT, Email...).
  - AuthService băm mật khẩu (SHA-256).
  - UserDAO thực hiện INSERT INTO users.
- Đăng nhập: * Nhập Username/Password -> AuthService băm mật khẩu nhập vào để so sánh với bản ghi trong DB.
  - Nếu khớp, trả về đối tượng User kèm theo Role.
  - Controller dựa vào Role để điều hướng sang AdminView, StaffView hoặc CustomerView.

### 2. Luồng Khách hàng (Customer Workflow) - Trọng tâm dự án
**Đây là luồng phức tạp nhất vì liên quan đến Tiền và Kho.**
- A. Nạp tiền & Ví điện tử:
  - Khách chọn "Nạp tiền" (Giả lập) -> Nhập số tiền.
  - Service gọi UserDAO cập nhật balance.
  - Ghi log vào bảng transactions (Type: DEPOSIT).
- B. Đặt máy (Booking):
  - Hiển thị: PCDAO lấy danh sách máy có status = 'AVAILABLE'.
  - Chọn máy: Khách nhập ID máy và số giờ dự kiến ($H$).
  - Kiểm tra (Logic): BookingService tính: $Total = H \times price\_per\_hour$.
  - Nếu balance < Total: Thông báo lỗi, yêu cầu nạp tiền.
  - Nếu balance >= Total:
    - Bắt đầu Transaction JDBC (setAutoCommit(false)):
    - UserDAO: Trừ balance.
    - PCDAO: Cập nhật status = 'BOOKED'.
    - BookingDAO: Tạo bản ghi mới trạng thái PENDING.
    - TransactionDAO: Ghi log trừ tiền.
    - Commit Transaction.
- C. Gọi món (Ordering):
  - Khách xem Menu F&B (Lọc các món có stock_quantity > 0).
  - Chọn món & số lượng ($Q$).
  - Kiểm tra kho: ProductService check stock_quantity >= Q.
  - Thanh toán: Trừ tiền trong ví (tương tự luồng đặt máy) + Trừ stock_quantity trong bảng products.
  - Tạo orders với trạng thái PENDING.

### 3. Luồng Nhân viên (Staff Workflow)
**Nhân viên đóng vai trò "người điều phối" (Workflow Controller).**
- Xác nhận đặt máy: * Staff xem danh sách bookings PENDING.
  - Nhấn "Xác nhận" -> PCDAO đổi trạng thái máy sang IN_USE (Bắt đầu tính giờ thật).
- Xử lý đơn hàng F&B:
  - Staff thấy đơn hàng mới -> Chuyển sang PREPARING (Đang chế biến).
  - Giao món xong -> Chuyển sang SERVED (Hoàn thành).
- Kết thúc phiên chơi:
  - Khi khách nhấn "Trả máy" hoặc hết giờ -> Staff kiểm tra, chuyển máy về AVAILABLE.

### 4. Luồng Quản trị viên (Admin Workflow)
**Tập trung vào CRUD và Thống kê.**
- Quản lý tài nguyên: Thêm/Sửa/Xóa Máy, Khu vực, Món ăn (CRUD qua DAO).
- Thống kê (Reporting):
  - AdminService gọi OrderDAO và BookingDAO dùng câu lệnh SUM(total_amount) kèm GROUP BY.
  - Tính doanh thu theo ngày/tháng.
  - Tìm "Món ăn bán chạy nhất" (Top Selling).
- Quản lý kho: Nhập thêm số lượng cho products.

### 5. Luồng xử lý kỹ thuật (Technical Logic - Để lấy điểm 10)
- Validation Layer: Mọi input từ bàn phím đều đi qua một lớp kiểm tra. Nếu nhập sai, dùng while bắt nhập lại, không để App văng lỗi.
- Exception Handling: * Dùng Custom Exception (ví dụ: BalanceInsufficientException) để ném lỗi từ lớp Service ra View.
  - View sẽ catch lỗi này và in thông báo màu đỏ (ANSI Red) cho khách hàng.
- Data Consistency: Luôn sử dụng Transaction khi một hành động ảnh hưởng đến >= 2 bảng (Ví dụ: Đặt món ảnh hưởng đến orders, products và users).

