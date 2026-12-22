package com.rewan.billingapi;

import java.util.List;

import org.springframework.http.HttpStatus;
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

    private final SubscriberService service;

    SubscriberController(SubscriberService service){
        this.service = service;
    }
    @GetMapping
    public List<Subscriber> getSubscribers(){
        return service.getAllSubscribers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Subscriber> getSubscriberById(@PathVariable long id){
        return service.getSubscriberById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
        
    }

    @PostMapping 
    public ResponseEntity<Subscriber> createSubscribers(@RequestBody Subscriber newSubscriber){
        Subscriber created = service.creatSubscriber(newSubscriber);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Subscriber> updateSubscriber(
        @RequestBody Subscriber updatedSubscriber ,
        @PathVariable Long id){
        return service.updateSubscriber(id, updatedSubscriber)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Subscriber> deleteSubscriber(
        @PathVariable long id){
        if(!service.deleteSubscriber(id)){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build(); 
        }
}
