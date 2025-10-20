package com.evservicecenter.mobile.presentation.auth.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.evservicecenter.mobile.domain.usecases.RegisterUseCase;

/**
 * Register ViewModel Factory
 * Clean Architecture - Presentation Layer
 */
public class RegisterViewModelFactory implements ViewModelProvider.Factory {
    
    private final RegisterUseCase registerUseCase;
    
    public RegisterViewModelFactory() {
        // TODO: Inject with Hilt when available
        this.registerUseCase = null;
    }
    
    public RegisterViewModelFactory(RegisterUseCase registerUseCase) {
        this.registerUseCase = registerUseCase;
    }
    
    @SuppressWarnings("unchecked")
    @Override
    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (modelClass.isAssignableFrom(RegisterViewModel.class)) {
            if (registerUseCase != null) {
                return (T) new RegisterViewModel(registerUseCase);
            } else {
                return (T) new RegisterViewModel();
            }
        }
        throw new IllegalArgumentException("Unknown ViewModel class: " + modelClass.getName());
    }
}
