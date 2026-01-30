package com.example.lesson38.dto.common;

import lombok.Builder;
import lombok.Data;

import static com.example.lesson38.util.Constant.SUCCESS_MESSAGE;

@Data
@Builder
public class ApiResponse<T> {
    private boolean success;
    private boolean fail;
    private String message;
    private String errorCode;
    private T data;

    public static <T> ApiResponse<T> success (T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(SUCCESS_MESSAGE)
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> fail(Exception e, String errorCode) {
        return ApiResponse.<T>builder()
                .success(false) /// fail(true)
                .errorCode(errorCode)
                .message(e.getMessage())
                .build();
    }
}




