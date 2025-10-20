package com.evservicecenter.mobile.domain.entities;

/**
 * Verify Email Request - For OTP verification
 * Clean Architecture - Domain Layer
 */
public class VerifyEmailRequest {
    private int userId;
    private String otpCode;
    
    public VerifyEmailRequest() {}
    
    public VerifyEmailRequest(int userId, String otpCode) {
        this.userId = userId;
        this.otpCode = otpCode;
    }
    
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public String getOtpCode() {
        return otpCode;
    }
    
    public void setOtpCode(String otpCode) {
        this.otpCode = otpCode;
    }
}
