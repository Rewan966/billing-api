package com.rewan.billingapi;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.beans.factory.xml.ResourceEntityResolver;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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

    @GetMapping("/{id}")
    public ResponseEntity<Subscriber> getSubscriberById(@PathVariable long id){
        return subscribers.stream().
        filter(s -> s.getId() == id)
        .findFirst()
        .map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
        
    }

    @PostMapping 
    public ResponseEntity<Subscriber> createSubscribers(@RequestBody Subscriber newSubscriber){
        newSubscriber.setId(idCounter.getAndIncrement());
        subscribers.add(newSubscriber);
        return ResponseEntity.status(HttpStatus.CREATED).body(newSubscriber);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Subscriber> updateSubscriber(
        @RequestBody Subscriber updatedSubscriber ,
        @PathVariable Long id){
        Optional<Subscriber> existingList = subscribers.stream()
        .filter(s -> s.getId() == id).findFirst();

        if (existingList.isEmpty() ) {
            return ResponseEntity.notFound().build();
        }
        Subscriber existing = existingList.get();
        existing.setName(updatedSubscriber.getName());
        existing.setBalance(updatedSubscriber.getBalance());
        existing.setPhoneNumber(updatedSubscriber.getPhoneNumber());
        return ResponseEntity.ok(existing);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Subscriber> deleteSubscriber(
        @PathVariable long id){
        boolean removed = subscribers.removeIf(s-> s.getId() == id);
        if (!removed){
            return ResponseEntity.notFound().build();
        }else{
            return ResponseEntity.noContent().build();
        }
        }
}
