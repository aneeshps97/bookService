package com.example.BookingService;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@OpenAPIDefinition(info=@Info(title="Accounts microservice api documentation",
version = "v1",
contact = @Contact(
		name = "Aneesh p s",
		email = "psaneesh010@gmail.com"
)))
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
public class BookingServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookingServiceApplication.class, args);
	}

}
