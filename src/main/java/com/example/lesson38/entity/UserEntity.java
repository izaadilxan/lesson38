package com.example.lesson38.entity;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@AllArgsConstructor
@Data
@Builder
public class UserEntity {
    private Long id;
    @NotBlank
    private String name;
    @NotBlank
    private String surname;
    @Email
    private String email;
    @NotNull
    @Max(value = 90)
    @Min(value = 18)
    private int age;
    @NotBlank
    private String password;
    private boolean active;
}





