package com.example.lesson38.entity;

import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.hibernate.validator.constraints.CreditCardNumber;

import java.time.LocalDate;

@AllArgsConstructor
@Data
@Builder
public class AccountEntity {
    private Long id;

    private String cvv;
    private String cardNumber;
    @NotNull
    @Future
    private LocalDate cardExpiryDate; // kartın son istifaadə tarixi
    @CreditCardNumber
    private String accountNumber;
    private Currency currency; // valyuta
    @NotNull
    @Size(min = 6, max = 8)
    private String finCode;
    private boolean active;

    @ManyToOne // yalnız bir müştəriyə aiddir.
    private UserEntity user;
}
