package com.lucky.demo.emailproject.service;



import com.lucky.demo.emailproject.model.Emaildetails;


public interface EmailService {

	String sendSimpleMail(Emaildetails details);
	
	String sendMailWithAttachment(Emaildetails details);
}
