package com.evservicecenter.mobile.domain.entities;

/**
 * Resend Verification Request - For resending OTP
 * Clean Architecture - Domain Layer
 */
public class ResendVerificationRequest {
    private String email;
    
    public ResendVerificationRequest() {}
    
    public ResendVerificationRequest(String email) {
        this.email = email;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
}
