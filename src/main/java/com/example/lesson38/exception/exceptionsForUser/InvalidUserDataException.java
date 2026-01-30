package com.example.lesson38.exception.exceptionsForUser;

import java.io.Serial;

import static com.example.lesson38.util.Constant.INVALID_USER_DATA_EXCEPTION;

public class InvalidUserDataException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    public InvalidUserDataException() {
        super(INVALID_USER_DATA_EXCEPTION);
    }

    public InvalidUserDataException(String message) {
        super(message);
    }
}








