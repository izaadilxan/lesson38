package com.example.lesson38.dto.accountRequest;

import com.example.lesson38.entity.Currency;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateAccountRequest {
    private String cvv;
    private String cardExpiryDate;
    private Currency currency;
    private boolean active;
}
