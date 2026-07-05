package com.webapp.mscomm;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.hystrix.EnableHystrix;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.netflix.hystrix.contrib.javanica.annotation.HystrixCommand;

@SpringBootApplication
@RestController
@EnableHystrix
public class BookmyshowServiceApplication {
	
	@Autowired
	RestTemplate resttemplate;
	
	@GetMapping("/bookshow")
	@HystrixCommand(fallbackMethod="bookMyShowFallback")
	public String bookmyshow() {
		String res1=resttemplate.getForObject("http://localhost:8181/notification/send",String.class);
		String res2=resttemplate.getForObject("http://localhost:7171/payment/pay",String.class);
		return res1+" "+res2;
	}
	
	public String bookMyShowFallback() {
		return "Internal Server Error";
	}
	
	@Bean
	public RestTemplate getRestTemplate() {
		return new RestTemplate();
	}

	public static void main(String[] args) {
		SpringApplication.run(BookmyshowServiceApplication.class, args);
	}

}
