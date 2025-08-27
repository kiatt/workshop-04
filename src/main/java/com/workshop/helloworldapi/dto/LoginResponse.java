package com.workshop.helloworldapi.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(description = "Login response with JWT token")
public class LoginResponse {
    
    @ApiModelProperty(value = "JWT access token", example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
    private String token;
    
    @ApiModelProperty(value = "Token type", example = "Bearer")
    private String type = "Bearer";
    
    @ApiModelProperty(value = "User email", example = "user@example.com")
    private String email;
    
    // Constructors
    public LoginResponse() {}
    
    public LoginResponse(String token, String email) {
        this.token = token;
        this.email = email;
    }
    
    // Getters and Setters
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
}
