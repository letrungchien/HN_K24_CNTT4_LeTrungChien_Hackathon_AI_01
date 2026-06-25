Phần 1

Prompt 1:
đoạn code trên đang vi phạm thiết kế phần mềm đặc biệt là Open /closed Principle mỗi lần mảketing tung ra một loại giảm giá mới team dev đểu phải sửa trực tiếp hàm check out dẫn đến rủi ro hỏng logic cũ tái câu trúc lại hệ thống tính toán và thanh toán mã nguồn phải đảm bảo thêm voucher mới một Payment methode hoặc thay đổi hình thức thông báo từ Email sang sms sẽ không phải cần chạm vào hay sửa đổi hàm tính toán cốt lõi  viết lại câu prompt cho rõ ràng hơn đáp ứng được các yêu cầu 



Prompt 2:
Đoạn mã `OrderService` hiện tại đang vi phạm nguyên lý **Open/Closed Principle (OCP)** trong SOLID. Mỗi khi bộ phận Marketing triển khai một loại voucher mới, bổ sung phương thức thanh toán mới hoặc thay đổi hình thức thông báo, nhóm phát triển phải sửa trực tiếp phương thức `checkout()`. Điều này làm tăng rủi ro phát sinh lỗi và ảnh hưởng đến các chức năng đã hoạt động ổn định.

**Yêu cầu:**

Hãy tiến hành tái cấu trúc (refactor) hệ thống xử lý đơn hàng nhằm đáp ứng các yêu cầu sau:

1. Tuân thủ nguyên lý **Open/Closed Principle (OCP)**.
2. Việc bổ sung voucher mới không yêu cầu chỉnh sửa mã nguồn của phương thức `checkout()`.
3. Việc thêm phương thức thanh toán mới (ví dụ: ZaloPay, Credit Card...) không cần sửa đổi logic cốt lõi.
4. Việc thay đổi hình thức thông báo (Email, SMS, Push Notification...) không làm ảnh hưởng đến quá trình xử lý đơn hàng.
5. Áp dụng các Design Pattern phù hợp (ví dụ: Strategy Pattern, Dependency Injection).
6. Phân tách rõ trách nhiệm của từng thành phần theo nguyên lý SOLID.
7. Cung cấp mã nguồn sau khi refactor kèm giải thích kiến trúc và lợi ích của giải pháp.

**Kết quả mong muốn:**

Hệ thống có khả năng mở rộng dễ dàng, giảm thiểu việc sửa đổi mã nguồn hiện có, hạn chế rủi ro làm hỏng logic cũ và nâng cao khả năng bảo trì trong tương lai.


Phần 2:

Hệ thống backend đang gặp sự cố không trả về lỗi HTTP 401 Unauthorized cùng thông báo JSON chuẩn khi người dùng sử dụng token đã hết hạn ,server lại bị crash và quăng ra lỗi HTTP 500 internal Server error như đoạn lỗi trên 
1 tìm ra nguyên nhân gốc rễ trong luồng hoạt động của Security Filter
2 tìm ra giải pháp để bắt lỗi một cách tập trung ở tầng cao nhất của ứng dụng đảm bao lỗi trả về một format Json đồng nhất 
3 đưa ra code giải pháp và giải thích tại sao không nên chỉ dùng try catch đơn thuần trong hàm filter

Phần 3:
nhiêm vụ 2 
xác đinh các thực thể
Các thực thể (Entities) cốt lõi của cơ sở dữ liệu cho hệ thống Rikkei Logistics là:

STT	Thực thể	Mô tả
1	User	Tài khoản đăng nhập của hệ thống
2	Customer	Thông tin khách hàng
3	Driver	Thông tin tài xế
4	Admin	Thông tin quản trị viên/điều phối
5	Order (DeliveryOrder)	Đơn giao hàng
1. User

Lưu thông tin đăng nhập.

Thuộc tính:

user_id (PK)
username
password
role
status
created_at
2. Customer

Lưu thông tin khách hàng.

Thuộc tính:

customer_id (PK)
full_name
phone
address
is_vip
user_id (FK)
3. Driver

Lưu thông tin tài xế.

Thuộc tính:

driver_id (PK)
full_name
phone
vehicle_type
license_plate
status
user_id (FK)
4. Admin

Lưu thông tin nhân viên điều phối/quản trị.

Thuộc tính:

admin_id (PK)
full_name
email
position
user_id (FK)
5. DeliveryOrder

Lưu thông tin đơn giao hàng.

Thuộc tính:

order_id (PK)
pickup_address
delivery_address
distance_km
weight_kg
distance_fee
weight_fee
total_fee
status
created_at
customer_id (FK)
driver_id (FK)
Quan hệ giữa các thực thể
User (1) — (1) Customer
User (1) — (1) Driver
User (1) — (1) Admin
Customer (1) — (N) DeliveryOrder
Driver (1) — (N) DeliveryOrder
Nhiệm vụ 3:hãy viết code cho plant UML vẽ sơ đồ erd dựa trên các thực thể trên 