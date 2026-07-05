package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class FirstspringprojectApplication {

	public static void main(String[] args) {
		//Intializes the springcontainer and creates an objects requires
		ConfigurableApplicationContext context = SpringApplication.run(FirstspringprojectApplication.class, args);
		
		//getBean is used to call an created object from springcontainer
		Alien a=context.getBean(Alien.class);
		a.show();
	}

}
