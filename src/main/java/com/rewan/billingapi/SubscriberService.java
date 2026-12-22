package com.rewan.billingapi;

import org.springframework.stereotype.Service;
import java.util.*;

import com.rewan.billingapi.Subscriber;
import com.rewan.billingapi.SubscriberRepository;

@Service
public class SubscriberService {
    
    private SubscriberRepository repository = new SubscriberRepository();

    public SubscriberService(SubscriberRepository repository){
        this.repository = repository;
    }

    public List<Subscriber> getAllSubscribers(){
        return repository.findAll();
    }

    public Optional<Subscriber> getSubscriberById(long id){
        return repository.findById(id);
    }

    public Subscriber creatSubscriber(Subscriber subscriber){
        return repository.save(subscriber);
    }

    public Optional<Subscriber> updateSubscriber(long id, Subscriber updatedSubscriber){
        Optional<Subscriber> existingOpt = repository.findById(id);
        if ( existingOpt.isEmpty()){
            return Optional.empty();
        }
        Subscriber existing = existingOpt.get();
        existing.setId(updatedSubscriber.getId());
        existing.setName(updatedSubscriber.getName());
        existing.setPhoneNumber(updatedSubscriber.getPhoneNumber());
        return Optional.of(existing);
    }
    public boolean deleteSubscriber(long id){
        return repository.deleteById(id);
    }




}
