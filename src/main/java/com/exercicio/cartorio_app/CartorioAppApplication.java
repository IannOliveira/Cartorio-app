package com.exercicio.cartorio_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.exercicio.cartorio_app")
public class CartorioAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(CartorioAppApplication.class, args);
	}

}
