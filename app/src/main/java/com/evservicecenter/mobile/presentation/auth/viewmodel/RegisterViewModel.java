package com.evservicecenter.mobile.presentation.auth.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.evservicecenter.mobile.domain.entities.ApiResponse;
import com.evservicecenter.mobile.domain.entities.RegisterResponse;
import com.evservicecenter.mobile.domain.usecases.RegisterUseCase;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Register ViewModel - Business logic for registration screen
 * Clean Architecture - Presentation Layer
 */
public class RegisterViewModel extends ViewModel {
    
    private final RegisterUseCase registerUseCase;
    private final ExecutorService executorService;
    
    // LiveData for UI state
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    private final MutableLiveData<ApiResponse<RegisterResponse>> registerResult = new MutableLiveData<>();
    
    public RegisterViewModel(RegisterUseCase registerUseCase) {
        this.registerUseCase = registerUseCase;
        this.executorService = Executors.newSingleThreadExecutor();
    }
    
    public RegisterViewModel() {
        this.registerUseCase = null; // Will be injected later
        this.executorService = Executors.newSingleThreadExecutor();
    }
    
    /**
     * Register new user
     * @param fullName User full name
     * @param email User email
     * @param password User password
     * @param confirmPassword Password confirmation
     * @param phoneNumber User phone number
     * @param dateOfBirth User date of birth
     * @param gender User gender
     * @param address User address
     */
    public void register(String fullName, String email, String password,
                        String confirmPassword, String phoneNumber,
                        String dateOfBirth, String gender, String address) {
        if (registerUseCase == null) {
            // Mock response for testing
            ApiResponse<RegisterResponse> mockResponse = new ApiResponse<>();
            mockResponse.setSuccess(false);
            mockResponse.setMessage("RegisterUseCase chưa được khởi tạo. Vui lòng thử lại sau.");
            mockResponse.setData(null);
            mockResponse.setErrors(new String[]{"UseCase not initialized"});
            registerResult.setValue(mockResponse);
            return;
        }
        
        isLoading.setValue(true);
        
        executorService.execute(() -> {
            try {
                ApiResponse<RegisterResponse> result = registerUseCase.execute(
                    fullName, email, password, confirmPassword, 
                    phoneNumber, dateOfBirth, gender, address
                );
                registerResult.postValue(result);
            } catch (Exception e) {
                // Handle unexpected errors
                ApiResponse<RegisterResponse> errorResponse = new ApiResponse<>();
                errorResponse.setSuccess(false);
                errorResponse.setMessage("Có lỗi xảy ra: " + e.getMessage());
                errorResponse.setData(null);
                errorResponse.setErrors(new String[]{e.getMessage()});
                registerResult.postValue(errorResponse);
            } finally {
                isLoading.postValue(false);
            }
        });
    }
    
    /**
     * Get loading state
     * @return LiveData<Boolean> loading state
     */
    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }
    
    /**
     * Get register result
     * @return LiveData<ApiResponse<RegisterResponse>> register result
     */
    public LiveData<ApiResponse<RegisterResponse>> getRegisterResult() {
        return registerResult;
    }
    
    @Override
    protected void onCleared() {
        super.onCleared();
        executorService.shutdown();
    }
}
