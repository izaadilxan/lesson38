package com.example.lesson38.dto.userResponse;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetUserResponse {
    private Long id;
    private String name;
    private String surname;
    private String email;
    private int age;
    private String password; /// ???
}


