package com.a1biux.pizza;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories
@EnableJpaAuditing
public class A1biuxPizzeriaApplication {

	public static void main(String[] args) {
		SpringApplication.run(A1biuxPizzeriaApplication.class, args);
	}

}
