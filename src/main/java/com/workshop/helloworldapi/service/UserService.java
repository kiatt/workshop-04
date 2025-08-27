package com.workshop.helloworldapi.service;

import com.workshop.helloworldapi.dto.LoginRequest;
import com.workshop.helloworldapi.dto.LoginResponse;
import com.workshop.helloworldapi.dto.RegisterRequest;
import com.workshop.helloworldapi.dto.UserResponse;
import com.workshop.helloworldapi.entity.User;
import com.workshop.helloworldapi.repository.UserRepository;
import com.workshop.helloworldapi.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    public UserResponse register(RegisterRequest request) {
        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        
        // Create new user
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFirstname(request.getFirstname());
        user.setLastname(request.getLastname());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setBirthday(request.getBirthday());
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        
        user = userRepository.save(user);
        
        return new UserResponse(
            user.getId(),
            user.getEmail(),
            user.getFirstname(),
            user.getLastname(),
            user.getPhoneNumber(),
            user.getBirthday()
        );
    }
    
    public LoginResponse login(LoginRequest request) {
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());
        
        if (!userOptional.isPresent()) {
            throw new RuntimeException("Invalid email or password");
        }
        
        User user = userOptional.get();
        
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }
        
        String token = jwtUtil.generateToken(user.getEmail());
        
        return new LoginResponse(token, user.getEmail());
    }
    
    public UserResponse getUserProfile(String email) {
        Optional<User> userOptional = userRepository.findByEmail(email);
        
        if (!userOptional.isPresent()) {
            throw new RuntimeException("User not found");
        }
        
        User user = userOptional.get();
        
        return new UserResponse(
            user.getId(),
            user.getEmail(),
            user.getFirstname(),
            user.getLastname(),
            user.getPhoneNumber(),
            user.getBirthday()
        );
    }
}
