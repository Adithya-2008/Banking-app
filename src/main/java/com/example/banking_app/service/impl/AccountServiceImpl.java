package com.example.banking_app.service.impl;

import com.example.banking_app.dao.AccountDao;
import com.example.banking_app.dto.AccountDto;
import com.example.banking_app.entity.Account;
import com.example.banking_app.repository.AccountRepository;
import com.example.banking_app.service.AccountService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountDao accountDao;

    public AccountServiceImpl(AccountDao accountDao){
        this.accountDao = accountDao;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {

        Account account = new Account(
                accountDto.getId(),
                accountDto.getAccountHolderName(),
                accountDto.getBalance()
        );

        Account savedAccount = accountDao.createAccount(account);

        return new AccountDto(
                savedAccount.getId(),
                savedAccount.getAccountHolderName(),
                savedAccount.getBalance()
        );
    }

    @Override
    public AccountDto getAccountById(Long id){

        Account account = accountDao.getAccountById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        return new AccountDto(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );
    }

    @Override
    public AccountDto deposit(Long id, double amount) {

        Account account = accountDao.getAccountById(id).orElseThrow(() -> new RuntimeException("Account not found"));

        double total = account.getBalance() + amount;

        account.setBalance(total);

        Account savedAccount = accountDao.savedAccount(account);

        return new AccountDto(
                savedAccount.getId(),
                savedAccount.getAccountHolderName(),
                savedAccount.getBalance()
        );
    }

    @Override
    public AccountDto withdraw(Long id, double amount) {
        Account account=accountDao.getAccountById(id).orElseThrow(()->new RuntimeException("Account not found"));

        if(amount > account.getBalance()){
            throw new RuntimeException("Insufficient balance");
        }
        double total=account.getBalance()-amount;

        account.setBalance(total);

        Account savedAccount=accountDao.savedAccount(account);

        return new AccountDto(
                savedAccount.getId(),
                savedAccount.getAccountHolderName(),
                savedAccount.getBalance()
        );
    }

    @Override
    public List<AccountDto> getAllAccounts() {

        List<Account> accounts = accountDao.getAllAccounts();

        return accounts.stream()
                .map(account -> new AccountDto(
                        account.getId(),
                        account.getAccountHolderName(),
                        account.getBalance()
                ))
                .toList();
    }

    @Override
    public void deleteAccount(Long id) {

        accountDao.getAccountById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        accountDao.deleteAccount(id);
    }


}