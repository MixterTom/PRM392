package com.evservicecenter.mobile.presentation.auth.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.evservicecenter.mobile.domain.usecases.LoginUseCase;

/**
 * LoginViewModelFactory - Factory for creating LoginViewModel with dependencies
 * Clean Architecture - Presentation Layer
 */
public class LoginViewModelFactory implements ViewModelProvider.Factory {
    
    private final LoginUseCase loginUseCase;
    
    public LoginViewModelFactory() {
        // TODO: Initialize with dependency injection (Hilt)
        this.loginUseCase = null; // Will be injected by Hilt
    }
    
    public LoginViewModelFactory(LoginUseCase loginUseCase) {
        this.loginUseCase = loginUseCase;
    }
    
    @SuppressWarnings("unchecked")
    @Override
    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (modelClass.isAssignableFrom(LoginViewModel.class)) {
            if (loginUseCase != null) {
                return (T) new LoginViewModel(loginUseCase);
            } else {
                return (T) new LoginViewModel();
            }
        }
        throw new IllegalArgumentException("Unknown ViewModel class: " + modelClass.getName());
    }
}
