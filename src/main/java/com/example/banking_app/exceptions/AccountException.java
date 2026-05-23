package com.example.banking_app.exceptions;


public class AccountException extends RuntimeException{
    public AccountException(String message){
        super(message);
    }
}
