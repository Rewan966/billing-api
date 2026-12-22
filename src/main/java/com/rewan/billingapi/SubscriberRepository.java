package com.rewan.billingapi;
import java.util.*;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

@Repository
public class SubscriberRepository {
    private final List<Subscriber> subscribers = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(3);
    public SubscriberRepository(){
        subscribers.add(new Subscriber((long) 12342 , "Rewan" , "07733102200", 12.3));
        subscribers.add(new Subscriber(1L , "Ali" , "07501520109", 1));

    }

    public List<Subscriber> findAll(){
        return subscribers;
    }

    public Optional<Subscriber> findById(long id){
        return subscribers.stream()
        .filter(s-> s.getId() == id).findFirst();

    }

    public Subscriber save(Subscriber subscriber){
        if(subscriber.getId() == 0L){
            subscriber.setId(idCounter.getAndIncrement());
            subscribers.add(subscriber);
        }
        return subscriber;   
    }

    public boolean deleteById(long id){
        if(subscribers.removeIf(s-> s.getId() == id)){
            return true;
        }else{
            return false;
        }
    }
    
}
