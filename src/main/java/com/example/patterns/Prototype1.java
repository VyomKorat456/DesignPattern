package com.example.patterns;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.Random;

@Scope("prototype")
@Component
public class Prototype1 {
    private String id;

    public String getId() {
        return id;
    }

    public Prototype1() {
        this.id = "ID :- " + Math.random();
    }
}
