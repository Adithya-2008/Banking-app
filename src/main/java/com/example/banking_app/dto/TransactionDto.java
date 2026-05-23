package com.example.banking_app.dto;

import com.example.banking_app.enums.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDto {

    private Long id;

    private Long accountId;

    private double amount;

    private TransactionType transactionType;

    private String referenceId;

    private LocalDateTime timestamp;
}
