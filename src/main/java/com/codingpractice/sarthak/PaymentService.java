package com.codingpractice.sarthak;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {

    public void pay(){
        System.out.println("Paying..");
    }

    @PostConstruct
    public void afterInitaa(){
       System.out.println("Before Paying");
    }

    @PreDestroy
    public void beforeDestroyaa(){
       System.out.println("After payment is done");
    }
}
