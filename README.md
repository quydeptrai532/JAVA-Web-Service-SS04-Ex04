Phần 1 – Phân tích bẫy logic của Junior Dev
Đoạn code của bạn Junior:

Java
@PostMapping("/products/{productId}")
public Product updateProduct(@PathVariable String productId, @RequestBody Product p) { ... }
Có 2 lỗi nghiêm trọng về mặt thiết kế RESTful API trong khai báo này:

Sai HTTP Method (Dùng POST thay vì PUT):

Theo tiêu chuẩn RESTful, POST dùng để tạo mới một tài nguyên (và thường server sẽ tự sinh ID).

Khi bạn muốn cập nhật toàn bộ một tài nguyên đã tồn tại, bạn phải sử dụng method PUT. Do đó, annotation đúng ở đây phải là @PutMapping.

Vi phạm tính luỹ đẳng (Idempotent):

Cập nhật một sản phẩm là một hành động mang tính luỹ đẳng: dù bạn gửi request cập nhật tên sản phẩm thành "Bàn phím cơ" 1 lần hay 100 lần, kết quả cuối cùng trên database vẫn chỉ là "Bàn phím cơ" (trạng thái hệ thống không đổi sau lần request đầu tiên).

HTTP POST theo định nghĩa là không luỹ đẳng (non-idempotent), gửi nhiều lần có thể tạo ra nhiều bản ghi mới hoặc gây ra các side-effect (tác dụng phụ) không mong muốn. Dùng POST cho một hành động có bản chất luỹ đẳng như Update là thiết kế sai chuẩn.