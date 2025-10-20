package com.evservicecenter.mobile.presentation.auth;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
// import com.evservicecenter.mobile.databinding.FragmentLoginBinding;
import com.evservicecenter.mobile.R;
import com.evservicecenter.mobile.presentation.MainActivity;
import com.evservicecenter.mobile.presentation.auth.viewmodel.LoginViewModel;
import com.evservicecenter.mobile.presentation.auth.viewmodel.LoginViewModelFactory;
import com.google.android.material.textfield.TextInputLayout;

/**
 * Login Fragment - User authentication screen
 * Clean Architecture - Presentation Layer
 */
public class LoginFragment extends Fragment {
    
    // private FragmentLoginBinding binding;
    private LoginViewModel loginViewModel;
    
    // UI Components
    private android.widget.EditText etEmailOrPhone;
    private android.widget.EditText etPassword;
    private android.widget.CheckBox cbRememberMe;
    private android.widget.TextView tvForgotPassword;
    private android.widget.Button btnLogin;
    private android.widget.Button btnGoogleLogin;
    private android.widget.TextView tvRegisterLink;
    private android.widget.ProgressBar progressBar;
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        // binding = FragmentLoginBinding.inflate(inflater, container, false);
        // return binding.getRoot();
        return inflater.inflate(R.layout.fragment_login_simple, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        // Initialize UI components
        initViews(view);
        
        // Initialize ViewModel
        initializeViewModel();
        
        // Setup UI
        setupUI();
        
        // Setup click listeners
        setupClickListeners();
        
        // Observe ViewModel
        observeViewModel();
    }
    
    /**
     * Initialize UI components
     */
    private void initViews(View view) {
        etEmailOrPhone = view.findViewById(R.id.et_email_or_phone);
        etPassword = view.findViewById(R.id.et_password);
        cbRememberMe = view.findViewById(R.id.cb_remember_me);
        tvForgotPassword = view.findViewById(R.id.tv_forgot_password);
        btnLogin = view.findViewById(R.id.btn_login);
        btnGoogleLogin = view.findViewById(R.id.btn_google_login);
        tvRegisterLink = view.findViewById(R.id.tv_register_link);
        progressBar = view.findViewById(R.id.progress_bar);
    }
    
    /**
     * Initialize ViewModel with dependency injection
     */
    private void initializeViewModel() {
        LoginViewModelFactory factory = new LoginViewModelFactory();
        loginViewModel = new ViewModelProvider(this, factory).get(LoginViewModel.class);
    }
    
    /**
     * Setup UI components
     */
    private void setupUI() {
        // Setup input fields
        setupInputFields();
        
        // Setup Google login button
        setupGoogleLoginButton();
    }
    
    /**
     * Setup input fields with validation
     */
    private void setupInputFields() {
        // Email/Phone input
        etEmailOrPhone.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                validateEmailOrPhone();
            }
        });
        
        // Password input
        etPassword.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                validatePassword();
            }
        });
    }
    
    /**
     * Setup Google login button
     */
    private void setupGoogleLoginButton() {
        btnGoogleLogin.setOnClickListener(v -> {
            // TODO: Implement Google Sign-In
            Toast.makeText(getContext(), "Google Login - Coming Soon", Toast.LENGTH_SHORT).show();
        });
    }
    
    /**
     * Setup click listeners for buttons
     */
    private void setupClickListeners() {
        // Login button
        btnLogin.setOnClickListener(v -> {
            if (validateInputs()) {
                performLogin();
            }
        });
        
        // Register link
        tvRegisterLink.setOnClickListener(v -> {
            // Navigate to RegisterFragment
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).loadFragment(new RegisterFragment());
            }
        });
        
        // Forgot password link
        tvForgotPassword.setOnClickListener(v -> {
            // TODO: Implement forgot password
            Toast.makeText(getContext(), "Forgot Password - Coming Soon", Toast.LENGTH_SHORT).show();
        });
    }
    
    /**
     * Observe ViewModel LiveData
     */
    private void observeViewModel() {
        // Observe login result
        loginViewModel.getLoginResult().observe(getViewLifecycleOwner(), result -> {
            if (result != null) {
                if (result.isSuccess()) {
                    // Login successful
                    Toast.makeText(getContext(), "Đăng nhập thành công!", Toast.LENGTH_SHORT).show();
                    // TODO: Navigate to main screen
                } else {
                    // Login failed
                    String errorMessage = result.getMessage();
                    if (result.getErrors() != null && result.getErrors().length > 0) {
                        errorMessage = result.getErrors()[0];
                    }
                    Toast.makeText(getContext(), errorMessage, Toast.LENGTH_LONG).show();
                }
            }
        });
        
        // Observe loading state
        loginViewModel.getIsLoading().observe(getViewLifecycleOwner(), isLoading -> {
            progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
            btnLogin.setEnabled(!isLoading);
        });
    }
    
    /**
     * Validate all input fields
     * @return true if all validations pass
     */
    private boolean validateInputs() {
        boolean isValid = true;
        
        // Validate email/phone
        if (!validateEmailOrPhone()) {
            isValid = false;
        }
        
        // Validate password
        if (!validatePassword()) {
            isValid = false;
        }
        
        return isValid;
    }
    
    /**
     * Validate email or phone input
     * @return true if valid
     */
    private boolean validateEmailOrPhone() {
        String emailOrPhone = etEmailOrPhone.getText().toString().trim();
        TextInputLayout inputLayout = getView().findViewById(R.id.til_email_or_phone);
        
        if (TextUtils.isEmpty(emailOrPhone)) {
            inputLayout.setError("Email hoặc số điện thoại không được để trống");
            return false;
        }
        
        inputLayout.setError(null);
        return true;
    }
    
    /**
     * Validate password input
     * @return true if valid
     */
    private boolean validatePassword() {
        String password = etPassword.getText().toString();
        TextInputLayout inputLayout = getView().findViewById(R.id.til_password);
        
        if (TextUtils.isEmpty(password)) {
            inputLayout.setError("Mật khẩu không được để trống");
            return false;
        }
        
        if (password.length() < 6) {
            inputLayout.setError("Mật khẩu phải có ít nhất 6 ký tự");
            return false;
        }
        
        inputLayout.setError(null);
        return true;
    }
    
    /**
     * Perform login with current input values
     */
    private void performLogin() {
        String emailOrPhone = etEmailOrPhone.getText().toString().trim();
        String password = etPassword.getText().toString();
        
        // Call ViewModel login method
        loginViewModel.login(emailOrPhone, password);
    }
    
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // binding = null;
    }
}
