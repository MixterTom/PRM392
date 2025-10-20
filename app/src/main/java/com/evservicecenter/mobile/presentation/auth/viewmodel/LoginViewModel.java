package com.evservicecenter.mobile.presentation.auth.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.evservicecenter.mobile.domain.entities.ApiResponse;
import com.evservicecenter.mobile.domain.entities.LoginResponse;
import com.evservicecenter.mobile.domain.repositories.AuthRepository;
import com.evservicecenter.mobile.domain.usecases.LoginUseCase;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Login ViewModel - Business logic for login screen
 * Clean Architecture - Presentation Layer
 */
public class LoginViewModel extends ViewModel {
    
    private final LoginUseCase loginUseCase;
    private final ExecutorService executorService;
    
    // LiveData for UI state
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    private final MutableLiveData<ApiResponse<LoginResponse>> loginResult = new MutableLiveData<>();
    
    public LoginViewModel(LoginUseCase loginUseCase) {
        this.loginUseCase = loginUseCase;
        this.executorService = Executors.newSingleThreadExecutor();
    }
    
    public LoginViewModel() {
        this.loginUseCase = null; // Will be injected later
        this.executorService = Executors.newSingleThreadExecutor();
    }
    
    /**
     * Login with email/phone and password
     * @param emailOrPhone User email or phone number
     * @param password User password
     */
    public void login(String emailOrPhone, String password) {
        if (loginUseCase == null) {
            // Mock response for testing
            ApiResponse<LoginResponse> mockResponse = new ApiResponse<>();
            mockResponse.setSuccess(false);
            mockResponse.setMessage("LoginUseCase chưa được khởi tạo. Vui lòng thử lại sau.");
            mockResponse.setData(null);
            mockResponse.setErrors(new String[]{"UseCase not initialized"});
            loginResult.setValue(mockResponse);
            return;
        }
        
        isLoading.setValue(true);
        
        executorService.execute(() -> {
            try {
                ApiResponse<LoginResponse> result = loginUseCase.execute(emailOrPhone, password);
                loginResult.postValue(result);
            } catch (Exception e) {
                // Handle unexpected errors
                ApiResponse<LoginResponse> errorResponse = new ApiResponse<>();
                errorResponse.setSuccess(false);
                errorResponse.setMessage("Có lỗi xảy ra: " + e.getMessage());
                errorResponse.setData(null);
                errorResponse.setErrors(new String[]{e.getMessage()});
                loginResult.postValue(errorResponse);
            } finally {
                isLoading.postValue(false);
            }
        });
    }
    
    /**
     * Login with Google
     * @param googleToken Google authentication token
     */
    public void loginWithGoogle(String googleToken) {
        if (loginUseCase == null) {
            // Mock response for testing
            ApiResponse<LoginResponse> mockResponse = new ApiResponse<>();
            mockResponse.setSuccess(false);
            mockResponse.setMessage("LoginUseCase chưa được khởi tạo. Vui lòng thử lại sau.");
            mockResponse.setData(null);
            mockResponse.setErrors(new String[]{"UseCase not initialized"});
            loginResult.setValue(mockResponse);
            return;
        }
        
        isLoading.setValue(true);
        
        executorService.execute(() -> {
            try {
                ApiResponse<LoginResponse> result = loginUseCase.executeGoogleLogin(googleToken);
                loginResult.postValue(result);
            } catch (Exception e) {
                // Handle unexpected errors
                ApiResponse<LoginResponse> errorResponse = new ApiResponse<>();
                errorResponse.setSuccess(false);
                errorResponse.setMessage("Có lỗi xảy ra: " + e.getMessage());
                errorResponse.setData(null);
                errorResponse.setErrors(new String[]{e.getMessage()});
                loginResult.postValue(errorResponse);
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
     * Get login result
     * @return LiveData<ApiResponse<LoginResponse>> login result
     */
    public LiveData<ApiResponse<LoginResponse>> getLoginResult() {
        return loginResult;
    }
    
    @Override
    protected void onCleared() {
        super.onCleared();
        executorService.shutdown();
    }
}
