package com.example.banking_app.service.impl;

import com.example.banking_app.dao.AccountDao;
import com.example.banking_app.dao.TransactionDao;
import com.example.banking_app.dto.AccountDto;
import com.example.banking_app.dto.TransactionDto;
import com.example.banking_app.dto.TransferFundDto;
import com.example.banking_app.entity.Account;
import com.example.banking_app.entity.Transaction;
import com.example.banking_app.enums.TransactionType;
import com.example.banking_app.exceptions.AccountException;
import com.example.banking_app.service.AccountService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountDao accountDao;
    private final TransactionDao transactionDao;

    public AccountServiceImpl(AccountDao accountDao,TransactionDao transactionDao){
        this.accountDao = accountDao;
        this.transactionDao=transactionDao;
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
                .orElseThrow(() -> new AccountException("Account not found"));

        return new AccountDto(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );
    }

    @Override
    public AccountDto deposit(Long id, double amount) {

        Account account = accountDao.getAccountById(id).orElseThrow(() -> new AccountException("Account not found"));

        double total = account.getBalance() + amount;

        account.setBalance(total);

        Account savedAccount = accountDao.savedAccount(account);

        String referenceId = UUID.randomUUID().toString();
        Transaction transaction=new Transaction();
        transaction.setAccountId(account.getId());
        transaction.setAmount(amount);
        transaction.setTransactionType(TransactionType.DEPOSIT);
        transaction.setReferenceId(referenceId);
        transaction.setTimestamp(LocalDateTime.now());

        transactionDao.savedTransaction(transaction);

        return new AccountDto(
                savedAccount.getId(),
                savedAccount.getAccountHolderName(),
                savedAccount.getBalance()
        );
    }

    @Override
    public AccountDto withdraw(Long id, double amount) {
        Account account=accountDao.getAccountById(id).orElseThrow(()->new AccountException("Account not found"));

        if(amount > account.getBalance()){
            throw new RuntimeException("Insufficient balance");
        }
        double total=account.getBalance()-amount;

        account.setBalance(total);

        Account savedAccount=accountDao.savedAccount(account);
        String referenceId = UUID.randomUUID().toString();
        Transaction transaction=new Transaction();
        transaction.setAccountId(account.getId());
        transaction.setAmount(amount);
        transaction.setTransactionType(TransactionType.WITHDRAW);
        transaction.setReferenceId(referenceId);
        transaction.setTimestamp(LocalDateTime.now());

        transactionDao.savedTransaction(transaction);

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
                .orElseThrow(() -> new AccountException("Account not found"));

        accountDao.deleteAccount(id);
    }

    @Transactional
    @Override
    public void transferFund(TransferFundDto transferFundDto){
        Account fromAccount = accountDao.getAccountById(transferFundDto.getFromAccountId()).orElseThrow(() -> new RuntimeException("From account not found"));
        if (fromAccount.getBalance()< transferFundDto.getAmount()){
            throw new AccountException("Insufficient balance");
        }
        Account toAccount =accountDao.getAccountById(transferFundDto.getToAccountId()).orElseThrow(() -> new RuntimeException("To account not found"));

        double totalFromAccount= fromAccount.getBalance()- transferFundDto.getAmount();
        fromAccount.setBalance(totalFromAccount);

        double totalToAccount=toAccount.getBalance()+ transferFundDto.getAmount();
        toAccount.setBalance(totalToAccount);

        accountDao.savedAccount(fromAccount);
        accountDao.savedAccount(toAccount);

        String referenceId = UUID.randomUUID().toString();
        LocalDateTime timestamp = LocalDateTime.now();

        Transaction fromTransaction = new Transaction();
        fromTransaction.setAccountId(fromAccount.getId());
        fromTransaction.setAmount(transferFundDto.getAmount());
        fromTransaction.setTransactionType(TransactionType.TRANSFER_OUT);
        fromTransaction.setReferenceId(referenceId);
        fromTransaction.setTimestamp(timestamp);

        transactionDao.savedTransaction(fromTransaction);

        Transaction toTransaction = new Transaction();
        toTransaction.setAccountId(toAccount.getId());
        toTransaction.setAmount(transferFundDto.getAmount());
        toTransaction.setTransactionType(TransactionType.TRANSFER_IN);
        toTransaction.setReferenceId(referenceId);
        toTransaction.setTimestamp(timestamp);

        transactionDao.savedTransaction(toTransaction);

    }

    @Override
    public List<TransactionDto> getAccountTransaction(Long accountId) {

        List<Transaction> transactions =
                transactionDao.getAccountTransaction(accountId);

        return transactions.stream()
                .map(transaction -> new TransactionDto(
                        transaction.getId(),
                        transaction.getAccountId(),
                        transaction.getAmount(),
                        transaction.getTransactionType(),
                        transaction.getReferenceId(),
                        transaction.getTimestamp()
                ))
                .toList();
    }


}