package com.example.lesson38.dto.accountResponse;

import com.example.lesson38.entity.Currency;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateAccountResponse {
    private Long id;
    private String accountNumber;
    private Currency currency;
    private String finCode;
    private boolean active;
}
