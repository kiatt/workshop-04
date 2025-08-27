package com.workshop.helloworldapi.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.time.LocalDate;

@ApiModel(description = "User profile information")
public class UserResponse {
    
    @ApiModelProperty(value = "User ID", example = "1")
    private Long id;
    
    @ApiModelProperty(value = "User email", example = "user@example.com")
    private String email;
    
    @ApiModelProperty(value = "User first name", example = "John")
    private String firstname;
    
    @ApiModelProperty(value = "User last name", example = "Doe")
    private String lastname;
    
    @ApiModelProperty(value = "User phone number", example = "0812345678")
    private String phoneNumber;
    
    @ApiModelProperty(value = "User birthday", example = "1990-01-01")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthday;
    
    // Constructors
    public UserResponse() {}
    
    public UserResponse(Long id, String email, String firstname, String lastname, String phoneNumber, LocalDate birthday) {
        this.id = id;
        this.email = email;
        this.firstname = firstname;
        this.lastname = lastname;
        this.phoneNumber = phoneNumber;
        this.birthday = birthday;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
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
