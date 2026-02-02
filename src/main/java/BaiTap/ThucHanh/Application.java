package BaiTap.ThucHanh;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController // Thêm dòng này
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	// @GetMapping("/hello") // Khi truy cập /hello sẽ chạy hàm này
	// public String sayHello() {
	// 	return "Chào ky! App Spring Boot đầu tiên của bạn đã chạy rồi nhé!";
	// }
}
