package com.example.lesson38.mapper;

import com.example.lesson38.dto.userRequest.CreateUserRequest;
import com.example.lesson38.dto.userRequest.UpdateUserRequest;
import com.example.lesson38.dto.userResponse.CreateUserResponse;
import com.example.lesson38.dto.userResponse.GetUserResponse;
import com.example.lesson38.dto.userResponse.UpdateUserResponse;
import com.example.lesson38.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserEntity mapToEntity(CreateUserRequest createUserRequest, Long id) {
        return UserEntity.builder()
                .id(id)
                .name(createUserRequest.getName())
                .surname(createUserRequest.getSurname())
                .age(createUserRequest.getAge())
                .email(createUserRequest.getEmail())
                .password(createUserRequest.getPassword())
                .build();
    }

    public CreateUserResponse mapToResponse(CreateUserRequest createUserRequest, Long id) {
        return CreateUserResponse.builder()
                .id(id)
                .name(createUserRequest.getName())
                .surname(createUserRequest.getSurname())
                .email(createUserRequest.getEmail())
                .age(createUserRequest.getAge())
                .password(createUserRequest.getPassword()) /// ????
                .build();
    }

    public GetUserResponse mapToGetUserResponse(UserEntity user) {
        return GetUserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .surname(user.getSurname())
                .email(user.getEmail())
                .age(user.getAge())
                .password(user.getPassword())
                .build();
    }

    public UserEntity mapToUpdatedEntity(UserEntity user, UpdateUserRequest updateUserRequest) {
        user.setName(updateUserRequest.getName());
        user.setSurname(updateUserRequest.getSurname());
        user.setEmail(updateUserRequest.getEmail());
        user.setAge(updateUserRequest.getAge());
        user.setPassword(updateUserRequest.getPassword());
        return user;
    }

    public UpdateUserResponse mapToUpdateResponse(UserEntity user) {
        return UpdateUserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .surname(user.getSurname())
                .email(user.getEmail())
                .age(user.getAge())
                .build();
    }
}
