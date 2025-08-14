package javaPatterns.javaPatterns;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class JavaPatternsApplication {

	public static void main(String[] args) {
		SpringApplication.run(JavaPatternsApplication.class, args);
	}

}
