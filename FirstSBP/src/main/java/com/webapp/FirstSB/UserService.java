package com.webapp.FirstSB;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserService {
	
	private EmailService emailservice;
	
    @Autowired
	public UserService(EmailService emailservice) {
		this.emailservice = emailservice;
	}
	public void registeruser() {
		System.out.println("User Registered Successfully");
		emailservice.sendEmail("n.akhilla");
	}
}
