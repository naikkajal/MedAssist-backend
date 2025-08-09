package com.backend.medassist.service;

import com.backend.medassist.dto.request.CreateUserRequest;
import com.backend.medassist.dto.request.LoginRequest;
import com.backend.medassist.dto.response.CreateUserResponse;
import com.backend.medassist.dto.response.GetAllUsersResponse;
import com.backend.medassist.dto.response.GetUserByIdResponse;
import com.backend.medassist.dto.response.LoginResponse;
import com.backend.medassist.exceptions.ResourceNotFoundException;
import com.backend.medassist.exceptions.UserNotFoundException;
import com.backend.medassist.model.Users;
import com.backend.medassist.repository.UserRepository;
import com.mysql.cj.log.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Slf4j
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public List<GetAllUsersResponse> getAllUsers() {

        try {
            List<Users> users = userRepository.findAll();
            if (users.isEmpty()) {
                throw new RuntimeException("No users found");
            }
            return users.stream()
                    .map(users1 -> {
                        GetAllUsersResponse response = new GetAllUsersResponse();
                        response.setUserid(users1.getUserid());
                        response.setName(users1.getName());
                        response.setEmail(users1.getEmail());
                        response.setMobile(users1.getMobile());
                        return response;
                    }).collect(Collectors.toList());
        }
        catch (Exception e) {
            throw e;
        }

    }

    public CreateUserResponse createUser(CreateUserRequest request) {
        try {
            Users user = new Users();
            String userId = UUID.randomUUID().toString();
            user.setUserid(userId);
            user.setName(request.getName());
            user.setPassword(request.getPassword());
            user.setDob(request.getDob());
            user.setEmail(request.getEmail());
            user.setMobile(request.getMobile());
            user.setBloodgroup(request.getBloodgroup());

            userRepository.save(user);

            return new CreateUserResponse(
                    userId
            );
        }
        catch (Exception e) {
            throw e;
        }
    }

    public GetUserByIdResponse getUserById(String userId) {
        try {
            Users user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User with userId not found"));
            GetUserByIdResponse response = new GetUserByIdResponse();
            response.setName(user.getName());
            response.setDob(user.getDob());
            response.setEmail(user.getEmail());
            response.setMobile(user.getMobile());
            response.setBloodgroup(user.getBloodgroup());

            return response;
        }
        catch (Exception e) {
            throw e;
        }
    }

    public LoginResponse login(LoginRequest request) {
        try {
            Users user = userRepository.findByEmailAndPassword(request.getEmail(), request.getPassword());
            if (user == null) {
                throw new UserNotFoundException("Invalid email or password");
            }

            return new LoginResponse(
                    user.getUserid(),
                    user.getName()
            );
        }
        catch (Exception e) {
            throw e;
        }
    }

}
