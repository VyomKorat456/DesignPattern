package com.example.patterns.service;

import org.springframework.stereotype.Service;

@Service
public class Singleton {
    private static Singleton instance;

    private Singleton(){}

    public static Singleton getInstance(){
        if (instance==null){
            instance=new Singleton();
        }
        return instance;
    }

    public String getValue(){
        return "singleton instance hash: "+this.hashCode();
    }
}
