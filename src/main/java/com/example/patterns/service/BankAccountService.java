package com.example.patterns.service;

import com.example.patterns.DTO.BankDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class BankAccountService {

    public String createAccount(BankDTO bankDTO){
        BankDTO bankDTO1 = BankDTO.builder()
                .name("vyom")
                .email("vm@gmail.com")
                .phone("9999999")
                .address("gandhinagar")
                .initialDeposit(500000.00)
                .build();
        return "Account created for: " + bankDTO.getName()+" with email: "+bankDTO.getEmail();
    }

}
