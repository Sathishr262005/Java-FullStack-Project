package com.example.mobile_store_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/* ADD THESE IMPORTS */
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class MobileStoreBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(MobileStoreBackendApplication.class, args);
	}

	/* ADD THIS METHOD */
	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}