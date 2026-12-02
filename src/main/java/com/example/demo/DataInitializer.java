package com.example.demo;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private BookRepository bookRepository;

    @Override
    public void run(String... args) {
        if (bookRepository.count() == 0) {
            List<Book> sampleBooks = List.of(
                    createBook("Lập trình Java cơ bản", "Nguyễn Văn A", "120000"),
                    createBook("Lập trình Java nâng cao", "Trần Thị B", "185000"),
                    createBook("Spring Boot thực chiến", "Lê Văn C", "250000"),
                    createBook("Cấu trúc dữ liệu và giải thuật", "Phạm Văn D", "150000"),
                    createBook("Cơ sở dữ liệu SQL Server", "Hoàng Thị E", "135000"),
                    createBook("Nhập môn Trí tuệ nhân tạo", "Vũ Văn F", "210000"),
                    createBook("Học máy Machine Learning", "Đặng Thị G", "290000"),
                    createBook("Lập trình Web với HTML CSS", "Bùi Văn H", "95000"),
                    createBook("JavaScript hiện đại ES6", "Đỗ Thị I", "160000"),
                    createBook("Phát triển ứng dụng Flutter", "Ngô Văn K", "230000"),
                    createBook("Thiết kế hệ thống hướng đối tượng", "Dương Thị L", "175000"),
                    createBook("Kiến trúc Microservices với Java", "Lý Văn M", "310000"),
                    createBook("Bảo mật ứng dụng Web", "Trịnh Thị N", "220000"),
                    createBook("Mạng máy tính căn bản", "Đinh Văn O", "110000"),
                    createBook("Hệ điều hành Linux", "Lâm Thị P", "145000"),
                    createBook("Lập trình Python cho người mới", "Mai Văn Q", "130000"),
                    createBook("Phân tích dữ liệu với Python", "Trương Thị R", "240000"),
                    createBook("Thuật toán ứng dụng", "Phan Văn S", "195000"),
                    createBook("Kiểm thử phần mềm tự động", "Võ Thị T", "170000"),
                    createBook("Quản lý dự án Agile Scrum", "Tạ Văn U", "140000"),
                    createBook("Lập trình C# Windows Forms", "Châu Thị V", "155000"),
                    createBook("ASP.NET Core Web API", "Tô Văn X", "260000"),
                    createBook("Docker và Kubernetes cơ bản", "Hồ Thị Y", "275000"),
                    createBook("Thiết kế giao diện UI/UX", "Kiều Văn Z", "165000"),
                    createBook("Clean Code - Mã sạch", "Robert C. Martin", "320000")
            );
            bookRepository.saveAll(sampleBooks);
        }
    }

    private Book createBook(String title, String author, String price) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setPrice(new BigDecimal(price));
        return book;
    }
}