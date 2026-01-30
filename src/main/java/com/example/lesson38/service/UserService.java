package com.example.lesson38.service;

import com.example.lesson38.dto.userRequest.CreateUserRequest;
import com.example.lesson38.dto.userRequest.UpdateUserRequest;
import com.example.lesson38.dto.userResponse.CreateUserResponse;
import com.example.lesson38.dto.userResponse.GetUserResponse;
import com.example.lesson38.dto.userResponse.UpdateUserResponse;
import com.example.lesson38.entity.UserEntity;
import com.example.lesson38.exception.exceptionsForUser.InvalidUserDataException;
import com.example.lesson38.exception.exceptionsForUser.UserAlreadyExistsException;
import com.example.lesson38.exception.exceptionsForUser.UserNotFoundException;
import com.example.lesson38.mapper.UserMapper;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static com.example.lesson38.util.Constant.USER_ALREADY_EXISTS_EXCEPTION;

@Service
@ComponentScan
@RequiredArgsConstructor
public class UserService {

    private static Map<Long, UserEntity> users = new HashMap<>();
    private static Long generatedID = 0L;
    private final UserMapper userMapper;


    public CreateUserResponse createUser(CreateUserRequest createUserRequest) {

        boolean emailExits = users.values().stream()
                .anyMatch(u -> u.getEmail().equals(createUserRequest.getEmail()));

        if (emailExits) {
            throw new UserAlreadyExistsException(USER_ALREADY_EXISTS_EXCEPTION);
        }

        if (createUserRequest.getName() == null || createUserRequest.getName().isBlank()){ //*
            throw new InvalidUserDataException("Name cannot be empty!");
        }

        if (createUserRequest.getAge() < 0) {
            throw new InvalidUserDataException("Age cannot be less than zero!");
        }

        if (createUserRequest.getPassword() == null || createUserRequest.getPassword().isBlank()){
            throw new InvalidUserDataException("Password cannot be empty!");
        }

        var id = ++generatedID;
        var userEnt = userMapper.mapToEntity(createUserRequest, id);
        users.put(id, userEnt);
        var responce = userMapper.mapToResponse(createUserRequest, id);
        return responce;
    }

    public GetUserResponse getUser(Long id) {
        return userMapper.mapToGetUserResponse(
                Optional.ofNullable(users.get(id)).orElseThrow(
                        UserNotFoundException::new
                )
        );
    }

    public List<GetUserResponse> getAllUsers() {
        List<GetUserResponse> responseList = new ArrayList<>();
        for (UserEntity user : users.values()) {
            responseList.add(userMapper.mapToGetUserResponse(user));
        }
        return responseList;
    }

    public UpdateUserResponse updateUser(Long id, UpdateUserRequest updateUserRequest) {
        UserEntity user = Optional.ofNullable(users.get(id)).orElseThrow(UserNotFoundException::new);
        userMapper.mapToUpdatedEntity(user, updateUserRequest);
        users.put(id, user);
        return userMapper.mapToUpdateResponse(user);
    }

    public void deleteUser(Long id) {
        if (!users.containsKey(id)) throw new UserNotFoundException();
        users.remove(id);
    }

    public UserEntity findUserById(Long id) {
        return Optional.ofNullable(users.get(id))
                .orElseThrow(UserNotFoundException::new);
    }

    public void showUsers() {
        System.out.println("Users" + users.values());
    }

    @PostConstruct
    public void init() {
        users = Stream.of(
                new UserEntity(++generatedID, "Name1", "Surname1", "name1@examle.com", 20, "1234", true),
                new UserEntity(++generatedID, "Name2", "Surname2", "name2@examle.com", 25, "1234" , false),
                new UserEntity(++generatedID, "Name3", "Surname3", "name3@examle.com", 29, "1234", true)
        ).collect(Collectors.toMap(
                UserEntity::getId,
                Function.identity(),
                (newVal, oldVal) -> oldVal
        ));
    }
}
