package com.project2.projectcart;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
public class ProjectcartApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectcartApplication.class, args);
	}

}
