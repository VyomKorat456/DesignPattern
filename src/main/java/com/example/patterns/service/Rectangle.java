package com.example.patterns.service;

import com.example.patterns.interfaces.Shape;
import org.springframework.stereotype.Service;

@Service
public class Rectangle implements Shape {
    @Override
    public String draw() {
        return "Drawing Rectangle";
    }
}
