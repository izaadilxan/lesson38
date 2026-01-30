package com.example.lesson38.exception.exceptionsForUser;

import java.io.Serial;

import static com.example.lesson38.util.Constant.USER_ALREADY_EXISTS_EXCEPTION;

public class UserAlreadyExistsException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    public UserAlreadyExistsException() {
        super(USER_ALREADY_EXISTS_EXCEPTION);
    }

    public UserAlreadyExistsException(String message) {
        super(message);
    }

}


