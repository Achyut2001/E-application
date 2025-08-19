package com.Version1._Recommandation.FirstLevelReccommadtionModel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class FirstLevelReccommadtionModelApplication {

	public static void main(String[] args) {
		SpringApplication.run(FirstLevelReccommadtionModelApplication.class, args);

	}
}
