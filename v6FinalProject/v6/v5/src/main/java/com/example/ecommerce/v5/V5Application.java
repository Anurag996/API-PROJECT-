package com.example.ecommerce.v5;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
public class V5Application {

	public static void main(String[] args) {
		SpringApplication.run(V5Application.class, args);
	}

}
