package com.evservicecenter.mobile.data.api;

import com.evservicecenter.mobile.domain.entities.*;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * Auth API Service - Retrofit interface
 * Clean Architecture - Data Layer
 */
public interface AuthApiService {
    
    /**
     * Login API
     * @param request Login request
     * @return Login response
     */
    @POST("auth/login")
    Call<ApiResponse<LoginResponse>> login(@Body LoginRequest request);
    
    /**
     * Register API
     * @param request Register request
     * @return Register response
     */
    @POST("auth/register")
    Call<ApiResponse<RegisterResponse>> register(@Body RegisterRequest request);
    
    /**
     * Google Login API
     * @param request Google login request
     * @return Login response
     */
    @POST("auth/login-google")
    Call<ApiResponse<LoginResponse>> loginWithGoogle(@Body GoogleLoginRequest request);
    
    /**
     * Verify email with OTP
     * @param request VerifyEmailRequest
     * @return Call<ApiResponse<Void>>
     */
    @POST("verify-email")
    Call<ApiResponse<Void>> verifyEmail(@Body VerifyEmailRequest request);
    
    /**
     * Resend verification email
     * @param request Resend verification request
     * @return API response
     */
    @POST("resend-verification")
    Call<ApiResponse<Void>> resendVerification(@Body ResendVerificationRequest request);
    
    /**
     * Request password reset
     * @param request Reset password request
     * @return API response
     */
    @POST("reset-password/request")
    Call<ApiResponse<Void>> requestPasswordReset(@Body ResetPasswordRequest request);
    
    /**
     * Confirm password reset
     * @param request Confirm reset password request
     * @return API response
     */
    @POST("reset-password/confirm")
    Call<ApiResponse<Void>> confirmPasswordReset(@Body ConfirmResetPasswordRequest request);
    
    /**
     * Get user profile
     * @return API response with user data
     */
    @GET("api/profile")
    Call<ApiResponse<User>> getProfile();
    
    /**
     * Logout user
     * @return API response
     */
    @POST("api/logout")
    Call<ApiResponse<Void>> logout();

    /**
     * Change password
     * @param request Change password request
     * @return API response
     */
    @POST("api/change-password")
    Call<ApiResponse<Void>> changePassword(@Body ChangePasswordRequest request);
    
    /**
     * Verify Email Request
     */
    class VerifyEmailRequest {
        public int userId;
        public String otpCode;
        
        public VerifyEmailRequest(int userId, String otpCode) {
            this.userId = userId;
            this.otpCode = otpCode;
        }
    }
    
    /**
     * Resend Verification Request
     */
    class ResendVerificationRequest {
        public String email;
        
        public ResendVerificationRequest(String email) {
            this.email = email;
        }
    }
    
    /**
     * Google Login Request
     */
    class GoogleLoginRequest {
        public String idToken;
        
        public GoogleLoginRequest(String idToken) {
            this.idToken = idToken;
        }
    }
    
    /**
     * Reset Password Request
     */
    class ResetPasswordRequest {
        public String email;
        
        public ResetPasswordRequest(String email) {
            this.email = email;
        }
    }
    
    /**
     * Confirm Reset Password Request
     */
    class ConfirmResetPasswordRequest {
        public String email;
        public String token;
        public String newPassword;

        public ConfirmResetPasswordRequest(String email, String token, String newPassword) {
            this.email = email;
            this.token = token;
            this.newPassword = newPassword;
        }
    }

    /**
     * Change Password Request
     */
    class ChangePasswordRequest {
        public String currentPassword;
        public String newPassword;

        public ChangePasswordRequest(String currentPassword, String newPassword) {
            this.currentPassword = currentPassword;
            this.newPassword = newPassword;
        }
    }
}