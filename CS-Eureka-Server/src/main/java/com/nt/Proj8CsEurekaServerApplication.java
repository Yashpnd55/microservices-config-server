package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class Proj8CsEurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(Proj8CsEurekaServerApplication.class, args);
	}

}
