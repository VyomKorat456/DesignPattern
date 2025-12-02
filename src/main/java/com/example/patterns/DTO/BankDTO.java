package com.example.patterns.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BankDTO {
    private String name;
    private String email;

    private String address;
    private String phone;
    private String nominee;
    private String aadhaar;
    private String pan;
    private Double initialDeposit   ;
}
