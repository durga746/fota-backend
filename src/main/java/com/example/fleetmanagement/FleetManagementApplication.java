package com.example.fleetmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@EnableJpaRepositories
@SpringBootApplication
public class FleetManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(FleetManagementApplication.class, args);
	}

	@Bean
	public OpenAPI openApi() {
		Contact c = new Contact().name("Durga Patil").email("patil_dur@fev.com");
		Info info = new Info().description("Swagger configuration for Fleet Management ").title("Fleet Management").version("V1").contact(c);
		return new OpenAPI().info(info);
	}
}
