package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;


@EnableFeignClients
@EnableDiscoveryClient
@SpringBootApplication
public class BackendMicroMicroservicio1Application {

	public static void main(String[] args) {
		SpringApplication.run(BackendMicroMicroservicio1Application.class, args);
	}

}
