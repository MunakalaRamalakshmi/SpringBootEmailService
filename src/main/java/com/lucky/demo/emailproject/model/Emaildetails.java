package com.lucky.demo.emailproject.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Emaildetails{

	private String recipient;
	private String message;
	private String subject;
	private String attachement;
}
