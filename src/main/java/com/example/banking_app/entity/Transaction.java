package com.example.banking_app.entity;


import com.example.banking_app.enums.TransactionType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name="transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long accountId;

    private double amount;

    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;

    private String referenceId;

    private LocalDateTime timestamp;
}
