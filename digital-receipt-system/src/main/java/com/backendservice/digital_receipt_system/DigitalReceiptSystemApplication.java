package com.backendservice.digital_receipt_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class DigitalReceiptSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(DigitalReceiptSystemApplication.class, args);
	}

}
