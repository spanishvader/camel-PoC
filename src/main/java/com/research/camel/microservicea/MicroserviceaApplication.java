package com.research.camel.microservicea;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.research.camel.microservicea")
public class MicroserviceaApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroserviceaApplication.class, args);
	}

}
