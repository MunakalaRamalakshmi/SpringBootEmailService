package com.lucky.demo.emailproject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lucky.demo.emailproject.model.Emaildetails;
import com.lucky.demo.emailproject.service.EmailServiceImpl;

@RestController
@RequestMapping("/mail")
public class MailController {
	@Autowired 
	private EmailServiceImpl emailService;

	@PostMapping("/sendmail")
	public String sendSimplemail(@RequestBody Emaildetails details) {
		return emailService.sendSimpleMail(details);
	}
	
	@PostMapping("/attachmail")
	public String sendAttachmail(@RequestBody Emaildetails details) {
		
		return emailService.sendMailWithAttachment(details);
	}
	
	
	
}
