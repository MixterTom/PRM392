package com.evservicecenter.mobile.domain.usecases;

import com.evservicecenter.mobile.domain.entities.ApiResponse;
import com.evservicecenter.mobile.domain.entities.RegisterRequest;
import com.evservicecenter.mobile.domain.entities.RegisterResponse;
import com.evservicecenter.mobile.domain.repositories.AuthRepository;
import java.util.regex.Pattern;

/**
 * Register use case - Business logic for user registration
 * Clean Architecture - Domain Layer
 */
public class RegisterUseCase {
    
    private final AuthRepository authRepository;
    
    // Validation patterns
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@([A-Za-z0-9.-]+\\.[A-Za-z]{2,})$"
    );
    private static final Pattern PHONE_PATTERN = Pattern.compile("^0\\d{9}$");
    private static final Pattern PASSWORD_PATTERN = Pattern.compile(
        "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$"
    );
    
    public RegisterUseCase(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }
    
    /**
     * Execute user registration
     * @param fullName User full name
     * @param email User email
     * @param password User password
     * @param confirmPassword Password confirmation
     * @param phoneNumber User phone number
     * @param dateOfBirth User date of birth
     * @param gender User gender
     * @param address User address
     * @return API response with registration result
     */
    public ApiResponse<RegisterResponse> execute(String fullName, String email, String password,
                                               String confirmPassword, String phoneNumber,
                                               String dateOfBirth, String gender, String address) {
        
        // Validate all input parameters
        String validationError = validateInputs(fullName, email, password, confirmPassword, 
                                             phoneNumber, dateOfBirth, gender);
        
        if (validationError != null) {
            return createErrorResponse(validationError);
        }
        
        // Create register request
        RegisterRequest registerRequest = new RegisterRequest(
            fullName.trim(),
            email.trim().toLowerCase(),
            password,
            confirmPassword,
            phoneNumber.trim(),
            dateOfBirth,
            gender.toUpperCase(),
            address != null ? address.trim() : ""
        );
        
        // Call repository
        return authRepository.register(registerRequest);
    }
    
    /**
     * Validate all input parameters
     * @param fullName User full name
     * @param email User email
     * @param password User password
     * @param confirmPassword Password confirmation
     * @param phoneNumber User phone number
     * @param dateOfBirth User date of birth
     * @param gender User gender
     * @return Validation error message or null if valid
     */
    private String validateInputs(String fullName, String email, String password,
                                 String confirmPassword, String phoneNumber,
                                 String dateOfBirth, String gender) {
        
        // Validate full name
        if (fullName == null || fullName.trim().isEmpty()) {
            return "Họ tên là bắt buộc";
        }
        if (fullName.trim().length() < 2 || fullName.trim().length() > 100) {
            return "Họ tên phải từ 2-100 ký tự";
        }
        
        // Validate email
        if (email == null || email.trim().isEmpty()) {
            return "Email là bắt buộc";
        }
        if (!EMAIL_PATTERN.matcher(email.trim()).matches()) {
            return "Email không đúng định dạng";
        }
        if (email.trim().length() > 100) {
            return "Email không được vượt quá 100 ký tự";
        }
        
        // Validate password
        if (password == null || password.isEmpty()) {
            return "Mật khẩu là bắt buộc";
        }
        if (!PASSWORD_PATTERN.matcher(password).matches()) {
            return "Mật khẩu phải có ít nhất 8 ký tự, bao gồm chữ hoa, chữ thường, số và ký tự đặc biệt";
        }
        
        // Validate confirm password
        if (confirmPassword == null || confirmPassword.isEmpty()) {
            return "Xác nhận mật khẩu là bắt buộc";
        }
        if (!password.equals(confirmPassword)) {
            return "Xác nhận mật khẩu không khớp";
        }
        
        // Validate phone number
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            return "Số điện thoại là bắt buộc";
        }
        if (!PHONE_PATTERN.matcher(phoneNumber.trim()).matches()) {
            return "Số điện thoại phải bắt đầu bằng 0 và có đúng 10 số";
        }
        
        // Validate date of birth
        if (dateOfBirth == null || dateOfBirth.trim().isEmpty()) {
            return "Ngày sinh là bắt buộc";
        }
        
        // Validate gender
        if (gender == null || gender.trim().isEmpty()) {
            return "Giới tính là bắt buộc";
        }
        if (!gender.trim().toUpperCase().equals("MALE") && 
            !gender.trim().toUpperCase().equals("FEMALE")) {
            return "Giới tính phải là MALE hoặc FEMALE";
        }
        
        return null; // All validations passed
    }
    
    /**
     * Create error response
     * @param message Error message
     * @return Error API response
     */
    private ApiResponse<RegisterResponse> createErrorResponse(String message) {
        ApiResponse<RegisterResponse> response = new ApiResponse<>();
        response.setSuccess(false);
        response.setMessage(message);
        response.setData(null);
        response.setErrors(new String[]{message});
        return response;
    }
}
