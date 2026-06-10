package com.lucky.demo.emailproject.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import java.io.File;
import com.lucky.demo.emailproject.model.Emaildetails;

import jakarta.annotation.PostConstruct;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailServiceImpl implements EmailService {

	@Autowired
	private JavaMailSender javamailsender;
	
	@Value("${spring.mail.username}")
	private String sender;
	
	@PostConstruct
	public void init() {
		System.out.println(sender);
	}
	
	
	public String sendSimpleMail(Emaildetails details) {
		
		try {
			SimpleMailMessage simplemsg = new SimpleMailMessage();
			
			simplemsg.setTo(details.getRecipient());
			simplemsg.setFrom(sender);
			simplemsg.setSubject(details.getSubject());
			simplemsg.setText(details.getMessage());
			
			javamailsender.send(simplemsg);
			return "Mail Sent Successfully ";
		}catch(Exception e){
			System.out.println(e.getMessage());
			
			return "Error while sending mail "+e.getMessage();
		}
		
	}

	public String sendMailWithAttachment(Emaildetails details) {
		MimeMessage message = javamailsender.createMimeMessage();
		
		MimeMessageHelper helper;
		try {
			helper = new MimeMessageHelper(message, true);
			helper.setTo(details.getRecipient());
			helper.setFrom(sender);
			helper.setSubject(details.getSubject());
			helper.setText(details.getMessage());
			
			
			FileSystemResource file = new FileSystemResource(new File(details.getAttachement()));
			
			helper.addAttachment(file.getFilename(), file);
			javamailsender.send(message);
			
			return "Mail With Attachment sent successfully";
			
		} catch (MessagingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return "Error occured while sending mail with attachment";
		}
		
	}

	
}
