package Webapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"Webapp", "webthuedocuoi"}) // Quét tất cả Controller và Service
@EnableJpaRepositories(basePackages = "webthuedocuoi.repository") // Quét các file Repository
@EntityScan(basePackages = "webthuedocuoi.model") // Quét các file Entity (KhachHang, Product)
public class WebThueDoCuoiApplication {

	public static void main(String[] args) {
		SpringApplication.run(WebThueDoCuoiApplication.class, args);
	}

}