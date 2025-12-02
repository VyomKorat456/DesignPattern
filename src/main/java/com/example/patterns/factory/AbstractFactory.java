package com.example.patterns.factory;

import com.example.patterns.interfaces.Color;
import com.example.patterns.interfaces.Shape;

public interface AbstractFactory {
    Shape getShape(String type);
    Color getColor(String type);
}
