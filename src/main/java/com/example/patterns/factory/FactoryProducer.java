package com.example.patterns.factory;

import org.springframework.stereotype.Service;

@Service
public class FactoryProducer {
    private final ShapeFactory shapeFactory;
    private final ColorFactory colorFactory;

    public FactoryProducer(ColorFactory colorFactory, ShapeFactory shapeFactory) {
        this.colorFactory = colorFactory;
        this.shapeFactory = shapeFactory;
    }

    public AbstractFactory getFactory(String choice){
        if(choice.equalsIgnoreCase("shape")){
            return shapeFactory;
        }
        if (choice.equalsIgnoreCase("color")){
            return colorFactory;
        }
        return null;
    }
}
