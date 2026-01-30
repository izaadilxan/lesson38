package com.example.lesson38.dto.userRequest;

import lombok.Data;
import lombok.ToString;

@ToString
@Data
public class CreateUserRequest {
    private String name;
    private String surname;
    private String email;
    private int age;
    private String password;
}




