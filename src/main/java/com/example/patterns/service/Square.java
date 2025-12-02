package com.example.patterns.service;

import com.example.patterns.interfaces.Shape;
import org.springframework.stereotype.Service;

@Service
public class Square implements Shape {
    @Override
    public String draw() {
        return "Drawing square";
    }
}
