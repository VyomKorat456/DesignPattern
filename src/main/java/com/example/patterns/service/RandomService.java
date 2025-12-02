package com.example.patterns.service;

import com.example.patterns.Prototype1;
import org.springframework.beans.factory.ObjectFactory;
import org.springframework.stereotype.Service;

@Service
public class RandomService {
    private final ObjectFactory<Prototype1> factory;

    public RandomService(ObjectFactory<Prototype1> factory) {
        this.factory = factory;
    }

    public String getNewId(){
        Prototype1 prototype1 = factory.getObject();
        return prototype1.getId();
    }
}
