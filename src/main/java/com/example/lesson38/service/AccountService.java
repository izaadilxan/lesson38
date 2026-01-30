package com.example.lesson38.service;

import com.example.lesson38.dto.accountRequest.CreateAccountRequest;
import com.example.lesson38.dto.accountRequest.UpdateAccountRequest;
import com.example.lesson38.dto.accountResponse.CreateAccountResponse;
import com.example.lesson38.dto.accountResponse.GetAccountResponse;
import com.example.lesson38.dto.accountResponse.UpdateAccountResponse;
import com.example.lesson38.entity.AccountEntity;
import com.example.lesson38.entity.UserEntity;
import com.example.lesson38.exception.exceptionsForAccount.AccountNotFoundException;
import com.example.lesson38.exception.exceptionsForAccount.InactiveUserException;
import com.example.lesson38.mapper.AccountMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class AccountService {

    private static Map<Long, AccountEntity> accounts = new HashMap<>();
    private static Long generatedID = 0L;

    private final AccountMapper accountMapper;
    private final UserService userService;

    public CreateAccountResponse createAccount(CreateAccountRequest createAccountRequest) {
        UserEntity user = userService.findUserById(createAccountRequest.getUserId());

        if (!user.isActive()) {
            throw new InactiveUserException();
        }

        var id = ++generatedID;
        var accountEntity = AccountMapper.toEntity(createAccountRequest, user);
        accountEntity.setId(id);
        accounts.put(id, accountEntity);
        return AccountMapper.toCreateResponse(accountEntity);
    }

    public GetAccountResponse getAccount(Long id) {
        return accountMapper.toGetResponse(
                Optional.ofNullable(accounts.get(id)).orElseThrow(
                        AccountNotFoundException::new
                )
        );
    }

    public List<GetAccountResponse> getAllAccounts() {
        List<GetAccountResponse> list = new ArrayList<>();
        for (AccountEntity account : accounts.values()) {
            list.add(AccountMapper.toGetResponse(account));
        }
        return list;
    }

    public UpdateAccountResponse updateAccount(Long id, UpdateAccountRequest updateAccountRequest) {
        AccountEntity account = Optional.ofNullable(accounts.get(id))
                .orElseThrow(AccountNotFoundException::new);

        accountMapper.updateEntity(account, updateAccountRequest);
        accounts.put(id, account);
        return accountMapper.toUpdateResponse(account);
    }

    public void deleteAccount(Long id) {
        if (accounts.containsKey(id)) throw new AccountNotFoundException();
            accounts.remove(id);
    }

    public AccountEntity findById(Long id) {
        return Optional.ofNullable(accounts.get(id))
                .orElseThrow(AccountNotFoundException::new);
    }

    public void showAccounts() {
        System.out.println("Accounts: " + accounts.values());
    }
}
