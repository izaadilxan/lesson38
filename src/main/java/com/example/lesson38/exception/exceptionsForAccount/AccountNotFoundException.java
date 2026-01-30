package com.example.lesson38.exception.exceptionsForAccount;

import static com.example.lesson38.util.Constant.ACCOUNT_NOT_FOUND_EXCEPTION;

public class AccountNotFoundException extends RuntimeException {

    public AccountNotFoundException(){
        super(ACCOUNT_NOT_FOUND_EXCEPTION);
    }

    public AccountNotFoundException(String message) {
        super(message);
    }
}
