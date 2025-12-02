package com.example.patterns.service;

import com.example.patterns.interfaces.Color;
import org.springframework.stereotype.Service;

@Service
public class Yellow implements Color {
    @Override
    public String fill() {
        return "Yellow is here";
    }
}
