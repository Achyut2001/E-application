package com.tdit;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.openfeign.EnableFeignClients;

import java.util.logging.Logger;

@EnableFeignClients(basePackages = "com.tdit.feignclient")
@SpringBootApplication
public class LocationAvailabilityServiceApplication {
   	public static void main(String[] args) {

		Logger log = Logger.getLogger("LocationAvailabilityServiceApplication.class");

		log.info("Test message");
		SpringApplication.run(LocationAvailabilityServiceApplication.class, args);

	}
}
