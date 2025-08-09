package com.backend.medassist.controller;

import com.backend.medassist.dto.request.CreateUserRequest;
import com.backend.medassist.dto.request.LoginRequest;
import com.backend.medassist.dto.response.CreateUserResponse;
import com.backend.medassist.dto.response.GetAllUsersResponse;
import com.backend.medassist.dto.response.GetUserByIdResponse;
import com.backend.medassist.dto.response.LoginResponse;
import com.backend.medassist.model.Users;
import com.backend.medassist.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user/")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("")
    public ResponseEntity<List<GetAllUsersResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PostMapping("")
    public ResponseEntity<CreateUserResponse> createUser(@RequestBody CreateUserRequest request) {
        return ResponseEntity.ok(userService.createUser(request));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<GetUserByIdResponse> getUserById(@PathVariable String userId) {
        return ResponseEntity.ok(userService.getUserById(userId));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(userService.login(request));
    }
}
