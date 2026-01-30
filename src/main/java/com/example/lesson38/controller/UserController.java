package com.example.lesson38.controller;

import com.example.lesson38.dto.common.ApiResponse;
import com.example.lesson38.dto.userRequest.CreateUserRequest;
import com.example.lesson38.dto.userRequest.UpdateUserRequest;
import com.example.lesson38.dto.userResponse.CreateUserResponse;
import com.example.lesson38.dto.userResponse.GetUserResponse;
import com.example.lesson38.dto.userResponse.UpdateUserResponse;
import com.example.lesson38.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<CreateUserResponse>> createUser(
            @Valid @RequestBody CreateUserRequest createUserRequest) {
        var response = userService.createUser(createUserRequest);
        return ResponseEntity.ok(ApiResponse.success(response)); /// URL http://localhost:8080/user/create
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GetUserResponse>> getUserById(
            @PathVariable Long id) {
        var response = userService.getUser(id);
        return ResponseEntity.ok(ApiResponse.success(response)); /// URL http://localhost:8080/user/{id}
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<GetUserResponse>>> getAllUsers() {
        var response = userService.getAllUsers();
        return ResponseEntity.ok(ApiResponse.success(response)); /// URL http://localhost:8080/user/all
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UpdateUserResponse>> updateUser(
            @Valid @PathVariable Long id,
            @RequestBody UpdateUserRequest updateUserRequest) {
        var response = userService.updateUser(id, updateUserRequest);
        return ResponseEntity.ok(ApiResponse.success(response)); /// URL http://localhost:8080/user/{id}
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(
            @PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(ApiResponse.success(null)); /// URL http://localhost:8080/user/{id}
    }
}
