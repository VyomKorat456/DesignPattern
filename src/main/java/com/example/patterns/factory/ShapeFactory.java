package com.example.patterns.factory;

import com.example.patterns.interfaces.Color;
import com.example.patterns.interfaces.Shape;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ShapeFactory implements AbstractFactory {
    private final Map<String, Shape> shapeMap = new HashMap<>();

    public ShapeFactory(List<Shape> shapes){
        for(Shape shape:shapes){
            shapeMap.put(shape.getClass().getSimpleName().toLowerCase(),shape);
        }
    }

    public Shape getShape(String type){
        Shape shape = shapeMap.get(type.toLowerCase());
        if(shape==null){
            throw new IllegalArgumentException("Invalid shape type: "+type);
        }
        return shape;
    }

    @Override
    public Color getColor(String type) {
        return null;
    }
}
