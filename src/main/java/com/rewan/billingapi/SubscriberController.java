package com.rewan.billingapi;

import java.util.*;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping("/Subscribers")
public class SubscriberController {

    private final List<Subscriber> subscribers = new ArrayList<>();

    SubscriberController(){
        subscribers.add(new Subscriber((long) 12342 , "Rewan" , "07733102200", 12.3));
        subscribers.add(new Subscriber(1L , "Ali" , "07501520109", 1));
    }
    @GetMapping
    public List<Subscriber> getSubscribers(){
        return subscribers;
    }
    
}
