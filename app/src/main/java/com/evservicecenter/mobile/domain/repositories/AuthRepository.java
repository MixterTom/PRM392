package com.evservicecenter.mobile.domain.repositories;

import com.evservicecenter.mobile.domain.entities.ApiResponse;
import com.evservicecenter.mobile.domain.entities.LoginRequest;
import com.evservicecenter.mobile.domain.entities.LoginResponse;
import com.evservicecenter.mobile.domain.entities.RegisterRequest;
import com.evservicecenter.mobile.domain.entities.RegisterResponse;
import com.evservicecenter.mobile.domain.entities.User;

/**
 * Authentication repository interface
 * Clean Architecture - Domain Layer
 */
public interface AuthRepository {
    
    /**
     * Login user with email/phone and password
     * @param loginRequest Login credentials
     * @return API response with user data and token
     */
    ApiResponse<LoginResponse> login(LoginRequest loginRequest);
    
    /**
     * Register new user
     * @param registerRequest User registration data
     * @return API response with registration result
     */
    ApiResponse<RegisterResponse> register(RegisterRequest registerRequest);
    
    /**
     * Login with Google
     * @param googleToken Google authentication token
     * @return API response with user data and token
     */
    ApiResponse<LoginResponse> loginWithGoogle(String googleToken);
    
    /**
     * Logout current user
     * @return API response with logout result
     */
    ApiResponse<Void> logout();
    
    /**
     * Get current user profile
     * @return API response with user profile
     */
    ApiResponse<User> getProfile();
    
    /**
     * Verify email with OTP
     * @param email User email
     * @param otp OTP code
     * @return API response with verification result
     */
    ApiResponse<Void> verifyEmail(String email, String otp);
    
    /**
     * Resend verification email
     * @param email User email
     * @return API response with resend result
     */
    ApiResponse<Void> resendVerification(String email);
    
    /**
     * Request password reset
     * @param email User email
     * @return API response with reset request result
     */
    ApiResponse<Void> requestPasswordReset(String email);
    
    /**
     * Confirm password reset with OTP
     * @param email User email
     * @param otp OTP code
     * @param newPassword New password
     * @return API response with reset confirmation result
     */
    ApiResponse<Void> confirmPasswordReset(String email, String otp, String newPassword);
    
    /**
     * Change password for current user
     * @param currentPassword Current password
     * @param newPassword New password
     * @return API response with change password result
     */
    ApiResponse<Void> changePassword(String currentPassword, String newPassword);
}
