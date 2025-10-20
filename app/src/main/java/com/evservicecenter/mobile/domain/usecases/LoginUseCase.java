package com.evservicecenter.mobile.domain.usecases;

import com.evservicecenter.mobile.domain.entities.ApiResponse;
import com.evservicecenter.mobile.domain.entities.LoginRequest;
import com.evservicecenter.mobile.domain.entities.LoginResponse;
import com.evservicecenter.mobile.domain.entities.User;
import com.evservicecenter.mobile.domain.repositories.AuthRepository;

/**
 * Login use case - Business logic for user authentication
 * Clean Architecture - Domain Layer
 */
public class LoginUseCase {
    
    private final AuthRepository authRepository;
    
    public LoginUseCase(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }
    
    /**
     * Execute login with email/phone and password
     * @param emailOrPhone User email or phone number
     * @param password User password
     * @return API response with login result
     */
    public ApiResponse<LoginResponse> execute(String emailOrPhone, String password) {
        // Validate input parameters
        if (emailOrPhone == null || emailOrPhone.trim().isEmpty()) {
            return createErrorResponse("Email hoặc số điện thoại không được để trống");
        }
        
        if (password == null || password.trim().isEmpty()) {
            return createErrorResponse("Mật khẩu không được để trống");
        }
        
        if (password.length() < 6) {
            return createErrorResponse("Mật khẩu phải có ít nhất 6 ký tự");
        }
        
        // Create login request
        LoginRequest loginRequest = new LoginRequest(emailOrPhone.trim(), password);
        
        // Call repository
        return authRepository.login(loginRequest);
    }
    
    /**
     * Execute Google login
     * @param googleToken Google authentication token
     * @return API response with login result
     */
    public ApiResponse<LoginResponse> executeGoogleLogin(String googleToken) {
        if (googleToken == null || googleToken.trim().isEmpty()) {
            return createErrorResponse("Google token không hợp lệ");
        }
        
        return authRepository.loginWithGoogle(googleToken);
    }
    
    /**
     * Create error response
     * @param message Error message
     * @return Error API response
     */
    private ApiResponse<LoginResponse> createErrorResponse(String message) {
        ApiResponse<LoginResponse> response = new ApiResponse<>();
        response.setSuccess(false);
        response.setMessage(message);
        response.setData(null);
        response.setErrors(new String[]{message});
        return response;
    }
}
