package com.webapp.FirstSB;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FirstSbpApplication {

	public static void main(String[]	 args) {
		ApplicationContext context=SpringApplication.run(FirstSbpApplication.class, args);
		System.out.println("Hello World");
		
		UserService userservice=context.getBean(UserService.class);
		userservice.registeruser();
	}

}
