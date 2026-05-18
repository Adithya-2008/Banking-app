package com.example.banking_app.dao;

import com.example.banking_app.entity.Account;
import com.example.banking_app.repository.AccountRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class AccountDao{

    private final AccountRepository accountRepository;

    public AccountDao(AccountRepository accountRepository){
        this.accountRepository=accountRepository;
    }

    public Account createAccount(Account account){
        return accountRepository.save(account);
    }

    public Optional<Account> getAccountById(Long id){
        return accountRepository.findById(id);
    }

    public Account savedAccount(Account account){ return accountRepository.save(account);}

    public List<Account> getAllAccounts(){
        return accountRepository.findAll();
    }

    public void deleteAccount(Long id){
        accountRepository.deleteById(id);
    }

}
