package BaiTap.ThucHanh;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import BaiTap.ThucHanh.entities.Book;

@Configuration
public class AppConfig {

    @Bean
    public List<Book> getBooks() {
        var books = new ArrayList<Book>();
        books.add(new Book(1L, "Lập trình Web Spring Framework", "Ánh Nguyễn", 29.99, "Công nghệ thông tin"));
        books.add(new Book(2L, "Lập trình ứng dụng Java", "Huy Cường", 45.63, "Công nghệ thông tin"));
        books.add(new Book(3L, "Lập trình Web Spring Boot", "XuânNhân ", 12., "Công nghệ thông tin"));
        books.add(new Book(4L, "Lập trình Web Spring MVC", "ÁnhNguyễn ", .12, "Công nghệ thông tin "));
        return books;
    }

}
