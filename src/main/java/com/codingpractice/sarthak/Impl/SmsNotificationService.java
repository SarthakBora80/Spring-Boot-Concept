package com.codingpractice.sarthak.Impl;

import com.codingpractice.sarthak.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("Smsnoti")
public class SmsNotificationService implements NotificationService {

    public void send(String message){
    System.out.println("Sms Sending");
    }
}
