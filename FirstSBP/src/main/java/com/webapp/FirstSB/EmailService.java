package com.webapp.FirstSB;

import org.springframework.stereotype.Component;

@Component
public class EmailService {
	public void sendEmail(String to) {
		System.out.println("Sending Email to:"+to);
	}
}
