# Demo Nhóm 7: Tìm kiếm, Sắp xếp và Phân trang (Spring Boot)

## 1. Môi trường & Công nghệ sử dụng
- **Java:** 21
- **Spring Boot:** 4.2.0
- **Dependencies:** Spring Web, Spring Data JPA, Thymeleaf, MySQL Connector/J
- **Cơ sở dữ liệu:** MySQL (Database: `bookdb`, Bảng: `books`)
- **Cổng chạy ứng dụng:** `8081`

## 2. Hướng dẫn chạy chương trình
1. Khởi động MySQL (Laragon/XAMPP) và tạo database tên `bookdb`.
2. Nạp dữ liệu mẫu 28 cuốn sách vào bảng `books`.
3. Mở dự án bằng IntelliJ IDEA và chạy file `DemoApplication.java`.
4. Truy cập trình duyệt tại địa chỉ: `http://localhost:8081/books`

## 3. Các kịch bản kiểm thử (Demo)
- **Phân trang mặc định:** `http://localhost:8081/books` (hiển thị 5 bản ghi/trang, sắp xếp giá tăng dần).
- **Tìm kiếm & Sắp xếp:** Nhập từ khóa tên sách, chọn sắp xếp giá tăng/giảm và bấm lọc.
- **Chuyển trang giữ bộ lọc:** Bấm sang trang 2, 3... vẫn giữ nguyên từ khóa tìm kiếm và thứ tự sắp xếp.
- **Xử lý ngoại lệ tham số sai:** Truy cập `http://localhost:8081/books?page=-1` hoặc `http://localhost:8081/books?size=50` để kiểm tra thông báo lỗi.