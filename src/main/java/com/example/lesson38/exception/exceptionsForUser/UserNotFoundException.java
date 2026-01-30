package com.example.lesson38.exception.exceptionsForUser;

import java.io.Serial;

import static com.example.lesson38.util.Constant.USER_NOT_FOUND_EXCEPTION;

public class UserNotFoundException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    public UserNotFoundException() {
        super(USER_NOT_FOUND_EXCEPTION);
    }
}


