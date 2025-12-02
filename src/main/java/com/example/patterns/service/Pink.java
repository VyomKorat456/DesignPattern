package com.example.patterns.service;

import com.example.patterns.interfaces.Color;
import org.springframework.stereotype.Service;

@Service
public class Pink implements Color {
    @Override
    public String fill() {
        return "Pink is here";
    }
}
