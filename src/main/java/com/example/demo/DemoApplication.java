package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@GetMapping("/hello")
	public String hello() {
		return "<html><body>" +
				"<div style='font-family: Arial, sans-serif; padding: 20px;'>" +
				"<h2>Witaj w aplikacji Spring Boot! (Zadanie publiczny hosting)</h2>" +
				"<p>To jest prosty endpoint wystawiony w internecie.</p>" +
				"</div>" +
				"<hr>" +
				"<footer>" +
				"Zespół: hello-dev-artem | Indeksy: pl75663" +
				"</footer>" +
				"</body></html>";
	}
}