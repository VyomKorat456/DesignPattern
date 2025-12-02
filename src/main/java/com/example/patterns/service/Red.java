package com.example.patterns.service;

import com.example.patterns.interfaces.Color;
import org.springframework.stereotype.Service;

@Service
public class Red implements Color {
    @Override
    public String fill() {
        return "Red is here";
    }
}
