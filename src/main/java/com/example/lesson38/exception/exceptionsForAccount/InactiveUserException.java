package com.example.lesson38.exception.exceptionsForAccount;

import static com.example.lesson38.util.Constant.INACTIVE_USER_EXCEPTION;

public class InactiveUserException extends RuntimeException {

    public InactiveUserException() {
        super(INACTIVE_USER_EXCEPTION);
    }

    public InactiveUserException(String message) {
        super(message);
    }
}


