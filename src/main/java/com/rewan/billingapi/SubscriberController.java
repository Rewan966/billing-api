package com.rewan.billingapi;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping("/Subscribers")
public class SubscriberController {

    private final List<Subscriber> subscribers = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(3);

    SubscriberController(){
        subscribers.add(new Subscriber((long) 12342 , "Rewan" , "07733102200", 12.3));
        subscribers.add(new Subscriber(1L , "Ali" , "07501520109", 1));
    }
    @GetMapping
    public List<Subscriber> getSubscribers(){
        return subscribers;
    }

    @PostMapping 
    public ResponseEntity<Subscriber> createSubscribers(@RequestBody Subscriber newSubscriber){
        newSubscriber.setId(idCounter.getAndIncrement());
        subscribers.add(newSubscriber);
        return ResponseEntity.status(HttpStatus.CREATED).body(newSubscriber);
    }
    
}
