package com.example.banking_app.dao;

import com.example.banking_app.entity.Transaction;
import com.example.banking_app.repository.TransactionRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TransactionDao {

    private final TransactionRepository transactionRepository;

    public TransactionDao(TransactionRepository transactionRepository){
        this.transactionRepository=transactionRepository;
    }

    public List<Transaction>Transactions(Long accountId){
        return transactionRepository.findByAccountIdOrderByTimestampDesc(accountId);
    }

    public Transaction savedTransaction(Transaction transaction){
        return transactionRepository.save(transaction);
    }

    public List<Transaction>getAccountTransaction(Long accountId){
        return transactionRepository.findByAccountIdOrderByTimestampDesc(accountId);
    }
}
