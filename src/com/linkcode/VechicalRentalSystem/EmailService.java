package com.linkcode.VechicalRentalSystem;

import java.util.Properties;
import java.util.Scanner;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class EmailService {
	
	//sender mail receiver mail
	final static String sender_mail="avishkarpawar2414@gmail.com";
	//app password - temp
	final static String sender_pass="ztrs fplb jbof blpk";

	public static void sendBookingconfirmation(Vehicle vechicle, Customer customer) {
		Scanner sc=new Scanner(System.in);
		String subject="Vehicle Rental Confirmation";
		String msg="hello "+customer.name+","
				+"\n Vechicle Id :"+vechicle.getVehicleId()
				+"\n Rental Rate :"+vechicle.getRentalRate()
				+"\n Total Bill :"+(vechicle.getRentalRate()*vechicle.getRentedDays());
		System.out.println("Enter Your email");
		String receiver_mail=sc.next();
		
		//properties rules -

		 Properties properties =new Properties();

		 properties.put("mail.smtp.auth", "true");

		 properties.put("mail.smtp.starttls.enable", "true");

		 properties.put("mail.smtp.host", "smtp.gmail.com");

		 properties.put("mail.smtp.port", "587");
		 
		 //session - java mail permantelly session ---> receiver 

		 Session session=Session.getInstance(properties,new Authenticator() {


		 @Override

		 protected PasswordAuthentication getPasswordAuthentication() {

		 return new PasswordAuthentication(sender_mail, sender_pass);

		 }

		 });

		 //sendmessage

		 //shahinmomin010@

		 try {

		 Message message =new MimeMessage(session); 

		 message.setFrom(new InternetAddress(sender_mail));

		 message.setRecipient(Message.RecipientType.TO, new InternetAddress(receiver_mail)); //astha

		 message.setSubject(subject);

		 message.setText(msg);

		 Transport.send(message);

		 } catch (MessagingException e) {

		 e.printStackTrace();

		 } //shahin.....

		 System.out.println("Email send to"+receiver_mail);
			
		System.out.println(msg);
	}

}
