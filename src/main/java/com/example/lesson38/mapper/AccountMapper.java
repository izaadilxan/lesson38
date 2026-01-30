package com.example.lesson38.mapper;

import com.example.lesson38.dto.accountRequest.CreateAccountRequest;
import com.example.lesson38.dto.accountRequest.UpdateAccountRequest;
import com.example.lesson38.dto.accountResponse.CreateAccountResponse;
import com.example.lesson38.dto.accountResponse.GetAccountResponse;
import com.example.lesson38.dto.accountResponse.UpdateAccountResponse;
import com.example.lesson38.entity.AccountEntity;
import com.example.lesson38.entity.UserEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class AccountMapper {
    public static AccountEntity toEntity(CreateAccountRequest createAccountRequest, UserEntity user) { //create
        return AccountEntity.builder()
                .cvv(createAccountRequest.getCvv())
                .cardNumber(createAccountRequest.getCardNumber())
                .cardExpiryDate(createAccountRequest.getCardExpiryDate())
                .accountNumber(createAccountRequest.getAccountNumber())
                .currency(createAccountRequest.getCurrency())
                .finCode(createAccountRequest.getFinCode())
                .active(true)
                .user(user)
                .build();
    }

    public static CreateAccountResponse toCreateResponse(AccountEntity account) {
        return CreateAccountResponse.builder()
                .id(account.getId())
                .accountNumber(account.getAccountNumber())
                .currency(account.getCurrency())
                .finCode(account.getFinCode())
                .active(account.isActive())
                .build();
    }

    public static GetAccountResponse toGetResponse(AccountEntity account) {
        return GetAccountResponse.builder()
                .id(account.getId())
                .accountNumber(account.getAccountNumber())
                .currency(account.getCurrency())
                .finCode(account.getFinCode())
                .active(account.isActive())
                .build();
    }

    public static void updateEntity(AccountEntity account, UpdateAccountRequest request) {
        account.setCvv(request.getCvv());
        account.setCardExpiryDate(LocalDate.parse(request.getCardExpiryDate()));
        account.setCurrency(request.getCurrency());
        account.setActive(request.isActive());
    }

    public static UpdateAccountResponse toUpdateResponse(AccountEntity account) {
        return UpdateAccountResponse.builder()
                .id(account.getId())
                .accountNumber(account.getAccountNumber())
                .currency(account.getCurrency())
                .active(account.isActive())
                .build();
    }
}
