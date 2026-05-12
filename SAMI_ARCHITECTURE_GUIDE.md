# 📖 Hướng Dẫn Toàn Tập: Kiến Trúc SAMI PoC (Dành cho Người mới bắt đầu)

Chào mừng bạn đến với **SAMI PoC (Proof of Concept)** - Dự án mẫu được xây dựng với chuẩn **Clean Architecture** (Kiến trúc Sạch) và **Domain-Driven Design (DDD)**. 

Tài liệu này được viết với ngôn ngữ cực kỳ bình dân, nhằm giúp bất kỳ ai (dù mới học code) cũng có thể hiểu được cách một hệ thống Doanh nghiệp (Enterprise) hoạt động.

---

## 1. 🛠 Các công nghệ "Vũ khí" được sử dụng

| Công nghệ | Vai trò trong dự án | Ví dụ thực tế |
| :--- | :--- | :--- |
| **Java 17** | Ngôn ngữ lập trình cốt lõi. Phiên bản 17 là bản LTS (hỗ trợ dài hạn) chuẩn mực hiện nay. | Gạch và xi măng để xây nhà. |
| **Spring Boot 3** | Framework mạnh mẽ giúp tạo Web API nhanh chóng mà không cần cấu hình rườm rà. | Bộ khung nhà thép tiền chế, có sẵn điện nước. |
| **Gradle** | Công cụ Build. Tự động chạy đi gom thư viện trên mạng về máy và đóng gói code thành file chạy được. | Quản đốc công trình + Thủ kho. |
| **H2 Database** | Cơ sở dữ liệu lưu trong RAM (Bộ nhớ tạm). Phục vụ test nhanh, tắt app là mất dữ liệu. | Sổ nháp, xé bỏ đi khi dùng xong. |
| **Spring Data JPA** | Công cụ giúp code Java tự động sinh ra các câu lệnh SQL để nói chuyện với Database. | Phiên dịch viên giữa người Nhật (Java) và người Ả rập (SQL). |
| **Log4j2 & MDC** | Công cụ ghi nhật ký (Log) tốc độ cao và Truy vết (TraceId) cho từng người dùng. | Camera an ninh siêu nét ghi lại mọi hoạt động. |
| **Jakarta Validation** | Thư viện chặn dữ liệu rác (ví dụ: Số âm, để trống) ngay từ cửa ngõ. | Bảo vệ gác cổng, không có vé cấm vào. |

---

## 2. 🏛 Cấu trúc 4 Tầng (Clean Architecture)

Tại sao lại chia thành 4 thư mục (module) mà không vứt tất cả vào 1 chỗ? 
Vì chúng ta muốn **"Độc lập"**. Ngày mai sếp bắt đổi Database từ MySQL sang Oracle, hoặc đổi Framework từ Spring sang cái khác, chúng ta không cần đập nhà đi xây lại, chỉ cần thay đúng 1 căn phòng.

### 🧩 Tầng 1: `domain` (Trái Tim)
- **Tác dụng:** Nơi chứa các quy luật kinh doanh cốt lõi (Ví dụ: "Diện tích phòng trọ không được nhỏ hơn 0").
- **Nguyên tắc:** **TUYỆT ĐỐI** không chứa bất kỳ mã code nào liên quan đến Spring, Database hay Web. Nó là mã Java thuần khiết 100%.
- **Các file bên trong:**
  - `Room.java`: (Entity) Đối tượng chứa thông tin phòng trọ.
  - `Area.java`, `Price.java`: (Value Object) Các đơn vị đo lường nhỏ bé được tách ra để tự kiểm tra tính hợp lệ của chính nó.

### 🧩 Tầng 2: `application` (Não Bộ)
- **Tác dụng:** Chứa các quy trình nghiệp vụ (Use Case).
- **Nguyên tắc:** Chỉ được phép chơi với tầng `domain`. Không biết Database là gì.
- **Các file bên trong:**
  - `RoomService.java`: Class xử lý logic. Nó nhận lệnh tạo phòng, nhào nặn ra `Room`, và gọi Database để lưu xuống.
  - `RoomRepository.java` (Interface): Một cái "Ổ cắm điện" (Port). Nó chỉ yêu cầu: *"Tôi cần một cái kho để cất Room"*, chứ nó không quan tâm cái kho đó là MySQL hay ổ cứng.

### 🧩 Tầng 3: `infrastructure` (Chân Tay)
- **Tác dụng:** Làm việc với thế giới bên ngoài (Database, API đối tác, File Server).
- **Nguyên tắc:** Hiện thực hóa (Implement) các "Ổ cắm" do tầng `application` định nghĩa.
- **Các file bên trong:**
  - `RoomJpaEntity.java`: Ánh xạ thành cái Bảng trong Database.
  - `RoomRepositoryImpl.java`: Cái "Phích cắm" (Adapter). Nó cắm vào ổ cắm `RoomRepository`, lấy `Room` chuyển thành `RoomJpaEntity` rồi nhét vào DB.

### 🧩 Tầng 4: `presentation` (Mặt Tiền)
- **Tác dụng:** Đón khách hàng (Trình duyệt, Mobile App) gọi tới thông qua HTTP API.
- **Nguyên tắc:** Nhận Request (JSON) -> Gọi xuống Application -> Bọc Response (JSON) trả về. Không chứa logic tính toán.
- **Các file bên trong:**
  - `RoomController.java`: Lễ tân.
  - Các file cấu hình `ApiResponse`, `GlobalExceptionHandler`: Phủ bộ giáp bảo vệ và trang điểm cho dữ liệu chuẩn mực nhất (RFC 9457).

---

## 3. 🔄 Luồng Dữ Liệu (Data Flow) Hoạt Động Ra Sao?

Hãy tưởng tượng luồng đi của một tính năng: **"Tạo Phòng Trọ Mới"**.

1. **Khách hàng (Postman)** gửi một gói hàng (JSON) `{"roomNumber": "101", "area": 25, "price": 3000}` tới Cửa ngõ.
2. **`TraceIdFilter`** đón lấy, dán ngay một con tem `[Req-abc]` lên trán khách hàng để camera dễ theo dõi.
3. Thư viện **Jakarta Validation** kiểm tra túi đồ. Nếu `price = -100`, bảo vệ đạp ra ngoài ngay, trả về lỗi chuẩn `RFC 9457`.
4. Nếu hợp lệ, **`RoomController`** (Lễ tân) nhận gói hàng, chuyển thành tờ phiếu `CreateRoomCommand` và ném cho Não bộ (`RoomService`).
5. **`RoomService`** cầm tờ phiếu, dùng gạch vữa của tầng Domain để đúc ra đối tượng `Room`. (Nếu diện tích < 0, `Area.java` sẽ ném lỗi ngay).
6. Sau khi có `Room` xịn, Service gọi ổ cắm `RoomRepository.save()`.
7. Dưới tầng Hầm (`infrastructure`), anh công nhân **`RoomRepositoryImpl`** tháo cái ổ cắm ra, dịch đối tượng `Room` thành `RoomJpaEntity` rồi cất vào tủ sắt **H2 Database**. Xong việc, anh ta hô vọng lên "Xong!".
8. `RoomService` trả về đối tượng `Room`. Lễ tân `RoomController` nhận lấy, dịch nó thành thiệp mừng `RoomResponse`.
9. Trước khi thiệp được giao cho khách, lưới lọc **`GlobalResponseHandler`** chộp lấy, bọc nó vào cái hộp quà `ApiResponse` sang trọng (có dán kèm con tem `[Req-abc]`).
10. Khách hàng nhận được gói quà HTTP 201 (Created) cực kỳ đẹp mắt. Giao dịch thành công rực rỡ!
