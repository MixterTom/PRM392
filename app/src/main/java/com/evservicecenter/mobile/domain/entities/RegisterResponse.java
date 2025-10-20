package com.evservicecenter.mobile.domain.entities;

/**
 * Register response entity
 * Clean Architecture - Domain Layer
 */
public class RegisterResponse {
    private String email;
    private String fullName;
    private String registeredAt;
    
    public RegisterResponse() {}
    
    public RegisterResponse(String email, String fullName, String registeredAt) {
        this.email = email;
        this.fullName = fullName;
        this.registeredAt = registeredAt;
    }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public String getRegisteredAt() { return registeredAt; }
    public void setRegisteredAt(String registeredAt) { this.registeredAt = registeredAt; }
}
