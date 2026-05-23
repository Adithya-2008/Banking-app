package com.example.banking_app.controller;


import com.example.banking_app.dto.*;
import com.example.banking_app.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/createAccount")
    public ResponseEntity<AccountDto> createAccount(@RequestBody AccountDto accountDto){
        AccountDto savedAccount=accountService.createAccount(accountDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAccount);
    }

    @GetMapping("/getAccountById/{id}")
    public ResponseEntity<AccountDto> getAccountById(@PathVariable Long id){
        AccountDto account=accountService.getAccountById(id);
        return ResponseEntity.ok(account);
    }

    @PutMapping("/deposit/{id}")
    public ResponseEntity<AccountDto> deposit(@PathVariable Long id, @RequestBody DepositDto depositDto){
        AccountDto accountDto = accountService.deposit(id, depositDto.getAmount());
        return ResponseEntity.ok(accountDto);
    }

    @PutMapping("/withdraw/{id}")
    public ResponseEntity<AccountDto> withdraw(@PathVariable Long id, @RequestBody WithdrawDto withdrawDto){
        AccountDto accountDto = accountService.withdraw(id, withdrawDto.getAmount());
        return ResponseEntity.ok(accountDto);
    }

    @GetMapping("/getAllAccounts")
    public ResponseEntity<List<AccountDto>> getAllAccounts(){

        List<AccountDto> accounts = accountService.getAllAccounts();

        return ResponseEntity.ok(accounts);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id){

        accountService.deleteAccount(id);

        return ResponseEntity.ok("Account deleted successfully");
    }

    @PutMapping("/transferFunds")
    public ResponseEntity<String> transferFund(@RequestBody TransferFundDto transferFundDto){
        accountService.transferFund(transferFundDto);
        return ResponseEntity.ok("Funds Transferred Successfully");
    }

    @GetMapping("/getAccountTransaction/{id}")
    public ResponseEntity<List<TransactionDto>>getAccountTransaction(@PathVariable Long id){
        List<TransactionDto> transactions=accountService.getAccountTransaction(id);

        return ResponseEntity.ok(transactions);
    }
}
