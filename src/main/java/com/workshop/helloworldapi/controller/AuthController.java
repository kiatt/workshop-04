package com.workshop.helloworldapi.controller;

import com.workshop.helloworldapi.dto.LoginRequest;
import com.workshop.helloworldapi.dto.LoginResponse;
import com.workshop.helloworldapi.dto.RegisterRequest;
import com.workshop.helloworldapi.dto.UserResponse;
import com.workshop.helloworldapi.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@Api(tags = "Authentication", description = "User authentication endpoints")
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/register")
    @ApiOperation(value = "Register a new user", notes = "Create a new user account")
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = "User registered successfully"),
        @ApiResponse(code = 400, message = "Invalid input data"),
        @ApiResponse(code = 409, message = "Email already exists")
    })
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        try {
            UserResponse userResponse = userService.register(request);
            return ResponseEntity.ok(userResponse);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PostMapping("/login")
    @ApiOperation(value = "User login", notes = "Authenticate user and return JWT token")
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = "Login successful"),
        @ApiResponse(code = 401, message = "Invalid credentials")
    })
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        try {
            LoginResponse loginResponse = userService.login(request);
            return ResponseEntity.ok(loginResponse);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @GetMapping("/me")
    @ApiOperation(value = "Get current user profile", notes = "Get the profile of the authenticated user")
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = "User profile retrieved successfully"),
        @ApiResponse(code = 401, message = "Unauthorized")
    })
    public ResponseEntity<?> getCurrentUser(Authentication authentication) {
        try {
            String email = authentication.getName();
            UserResponse userResponse = userService.getUserProfile(email);
            return ResponseEntity.ok(userResponse);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
