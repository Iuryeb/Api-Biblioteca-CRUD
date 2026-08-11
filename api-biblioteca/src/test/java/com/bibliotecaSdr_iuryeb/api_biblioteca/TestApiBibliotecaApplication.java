package com.bibliotecaSdr_iuryeb.api_biblioteca;

import org.springframework.boot.SpringApplication;

public class TestApiBibliotecaApplication {

	public static void main(String[] args) {
		SpringApplication.from(ApiBibliotecaApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
