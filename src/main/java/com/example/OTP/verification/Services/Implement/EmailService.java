package com.example.OTP.verification.Services.Implement;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService extends Thread {
private final JavaMailSender javamailsender;
public EmailService(JavaMailSender javamailsender)
{
	this.javamailsender=javamailsender;
}
public void sendEmail(String to,String subject,String body)
{
	
//	for(int i=0;i<11;i++) {
	//try {
	MimeMessage message=javamailsender.createMimeMessage();
	MimeMessageHelper helper;
	try {
		helper = new MimeMessageHelper(message,true);
	
	helper.setTo(to);
	helper.setSubject(subject);
	helper.setText(body);
	javamailsender.send(message);
	//thread.sleep(5000);
//	}
	//catch(MessagingException e) {
	//	throw new RuntimeException(e);
	//} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		//e.printStackTrace();
} catch (MessagingException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
}
}


