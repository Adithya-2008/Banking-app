package com.example.banking_app.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TransferFundDto {
    private Long fromAccountId;
    private Long toAccountId;
    private double amount;
}
