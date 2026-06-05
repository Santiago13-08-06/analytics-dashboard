package com.dashboard.analytics_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class AnalyticsBackendApplication {

	public static void main(String[] args) {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		System.out.println("Hash admin123: " + encoder.encode("admin123"));
		System.out.println("Hash user123:  " + encoder.encode("user123"));
		System.out.println("Hash password: " + encoder.encode("password"));
		SpringApplication.run(AnalyticsBackendApplication.class, args);
	}
}