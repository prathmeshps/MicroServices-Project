package com.sathy.microservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class SpringSecurityConfServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityConfServerApplication.class, args);
	}

}
