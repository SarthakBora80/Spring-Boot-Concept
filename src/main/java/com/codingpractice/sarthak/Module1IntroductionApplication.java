package com.codingpractice.sarthak;

import com.codingpractice.sarthak.Impl.EmailNotificationService;
import com.codingpractice.sarthak.Impl.SmsNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {

	@Autowired
	PaymentService paymentServiceObj;


    /* Field Level Injection*/

	/*
	@Autowired
	NotificationService notificationService;
    */


	/* Constructor Injection */

	final NotificationService notificationServiceObj; // Declare

	public Module1IntroductionApplication(NotificationService notificationServiceObj){
      this.notificationServiceObj = notificationServiceObj; //Constructor DI - Preferred way Initialize
		//this.notificationServiceObj - This one is class level Field
		//notificationServiceObj - This one is constructor parameter
		//This Means take a notificationServiceObj pass here and store it inside this

	}

	/*To Get all the Beans of the class*/
	@Autowired
	Map<String , NotificationService> notificationServiceMap = new HashMap<>();

	public static void main(String[] args) {
		SpringApplication.run(Module1IntroductionApplication.class, args);

		/* Here we are creating Java object using new keyword so this is not a beans */

		/*
		PaymentService paymentServiceobj = new PaymentService();
		paymentServiceobj.pay();
	    */
	}

	/* This Below Method is from CommandLineRunner and this is executed by Spring on our behalf */

	@Override
	public void run(String...args) throws Exception{
		//paymentServiceObj.pay();

		//NotificationService notificationServiceobj = new EmailNotificationService();
		//notificationServiceobj.send("hello");

		//notificationService = new SmsNotificationService();
		//notificationService.send("Hey");
		//notificationServiceObj.send("Hello");

		/* Print all Bean Details */

		for(var notificationService : notificationServiceMap.entrySet()){
         System.out.println(notificationService.getKey());
		 notificationService.getValue().send("Hello");
		}


	}

}
