package com.example.lesson38.dto.accountRequest;

import com.example.lesson38.entity.Currency;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDate;

@ToString
@Data
public class CreateAccountRequest {
    private String cvv;
    private LocalDate cardExpiryDate;
    private String cardNumber;
    private String accountNumber;
    private Currency currency;
    private String finCode;
    private Long userId;
}
