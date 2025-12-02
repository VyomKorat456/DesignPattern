package com.example.patterns.factory;

import com.example.patterns.interfaces.Color;
import com.example.patterns.interfaces.Shape;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ColorFactory implements AbstractFactory{

    private final Map<String,Color> colorMap;

    public ColorFactory(Map<String, Color> colorMap) {
        this.colorMap = colorMap;
    }

    @Override
    public Shape getShape(String type) {
        return null;
    }

    @Override
    public Color getColor(String type) {
            return colorMap.get(type.toLowerCase());
    }
}
