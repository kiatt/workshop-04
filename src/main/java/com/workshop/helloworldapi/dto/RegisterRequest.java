package com.workshop.helloworldapi.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@ApiModel(description = "User registration request")
public class RegisterRequest {
    
    @ApiModelProperty(value = "User email", required = true, example = "user@example.com")
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;
    
    @ApiModelProperty(value = "User password", required = true, example = "password123")
    @NotBlank(message = "Password is required")
    private String password;
    
    @ApiModelProperty(value = "User first name", required = true, example = "John")
    @NotBlank(message = "First name is required")
    private String firstname;
    
    @ApiModelProperty(value = "User last name", required = true, example = "Doe")
    @NotBlank(message = "Last name is required")
    private String lastname;
    
    @ApiModelProperty(value = "User phone number", example = "0812345678")
    private String phoneNumber;
    
    @ApiModelProperty(value = "User birthday", example = "1990-01-01")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthday;
    
    // Constructors
    public RegisterRequest() {}
    
    // Getters and Setters
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getFirstname() {
        return firstname;
    }
    
    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }
    
    public String getLastname() {
        return lastname;
    }
    
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public LocalDate getBirthday() {
        return birthday;
    }
    
    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }
}
