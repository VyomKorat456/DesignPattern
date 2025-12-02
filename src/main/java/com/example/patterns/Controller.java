package com.example.patterns;

import com.example.patterns.DTO.BankDTO;
import com.example.patterns.factory.AbstractFactory;
import com.example.patterns.factory.FactoryProducer;
import com.example.patterns.factory.ShapeFactory;
import com.example.patterns.interfaces.Shape;
import com.example.patterns.service.BankAccountService;
import com.example.patterns.service.RandomService;
import com.example.patterns.service.Singleton;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/con")
@RequiredArgsConstructor
public class Controller {

    private final ShapeFactory shapeFactory;
    private final FactoryProducer factoryProducer;
    private final BankAccountService bankAccountService;
    private final RandomService randomService;

    //Single factory
    @GetMapping("/{type}")
    public String drow(@PathVariable String type){
        Shape shape = shapeFactory.getShape(type);
        return shape.draw();
    }

    //Abstract factory
    @GetMapping("/shape/{type}")
    public String drowWithAbstract(@PathVariable String type){
        AbstractFactory factory = factoryProducer.getFactory("shape");
        return factory.getShape(type).draw();
    }

    @GetMapping("/color/{type}")
    public String fillWithAbstract(@PathVariable String type){
        AbstractFactory factory = factoryProducer.getFactory("color");
        return factory.getColor(type).fill();
    }

    //singleton
    @GetMapping("/Singleton")
    public String getSingleton(){
        return Singleton.getInstance().getValue();
    }

    //builder
    @PostMapping("/create")
    public String creatAccount(@RequestBody BankDTO bankDTO){
        return bankAccountService.createAccount(bankDTO);
    }

    @GetMapping("/id")
    public String id(){
        return randomService.getNewId();
    }
}
