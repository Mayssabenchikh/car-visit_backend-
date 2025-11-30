package com.carvisit.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CenterCreateRequest {
    @NotBlank
    private String name;
    
    @NotBlank
    private String address;
    
    @NotBlank
    private String city;
    
    private Double latitude;
    
    private Double longitude;
    
    // User information for the center
    @NotBlank
    private String userName;
    
    @NotBlank
    @Email
    private String userEmail;
    
    // Password is optional for updates (can be null/empty to keep current password)
    private String userPassword;
    
    private String userPhone;
}

