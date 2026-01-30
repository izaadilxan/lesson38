package com.example.lesson38.controller;

import com.example.lesson38.dto.common.ApiResponse;
import com.example.lesson38.dto.accountRequest.CreateAccountRequest;
import com.example.lesson38.dto.accountRequest.UpdateAccountRequest;
import com.example.lesson38.dto.accountResponse.GetAccountResponse;
import com.example.lesson38.dto.accountResponse.UpdateAccountResponse;
import com.example.lesson38.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/account")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> createAccount(
            @Valid @RequestBody CreateAccountRequest createAccountRequest) {
        var response = accountService.createAccount(createAccountRequest);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GetAccountResponse>> getAccountById(
            @PathVariable Long userId) {
        var resoponse = accountService.getAccount(userId);
        return ResponseEntity.ok(ApiResponse.success(resoponse));
    }

    @GetMapping("/all")
    public List<GetAccountResponse> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UpdateAccountResponse>> updateAccount(
            @Valid @PathVariable Long id,
            @RequestBody UpdateAccountRequest updateAccountRequest) {
        var response = accountService.updateAccount(id, updateAccountRequest);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteAccount(
            @PathVariable Long id) {
        accountService.deleteAccount(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
