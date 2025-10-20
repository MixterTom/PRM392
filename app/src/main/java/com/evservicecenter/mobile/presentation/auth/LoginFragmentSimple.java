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
import com.evservicecenter.mobile.R;
import com.evservicecenter.mobile.presentation.MainActivity;
import com.evservicecenter.mobile.presentation.home.HomeActivity;
import com.evservicecenter.mobile.data.repository.AuthRepositoryImpl;
import com.evservicecenter.mobile.data.session.SessionManager;
import com.evservicecenter.mobile.domain.entities.*;
import android.os.AsyncTask;
import android.content.Intent;
import android.content.SharedPreferences;

/**
 * Login Fragment Simple - Không có ViewModel, không có Material Components
 * Clean Architecture - Presentation Layer
 */
public class LoginFragmentSimple extends Fragment {
    
    // UI Components
    private android.widget.EditText etEmail;
    private android.widget.EditText etPassword;
    private android.widget.CheckBox cbRememberMe;
    private android.widget.TextView tvForgotPassword;
    private android.widget.Button btnLogin;
    private android.widget.Button btnGoogleLogin;
    private android.widget.TextView tvRegisterLink;
    private android.widget.ProgressBar progressBar;
    
    // SharedPreferences for Remember Me
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "LoginPrefs";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_PASSWORD = "password";
    private static final String KEY_REMEMBER = "remember";
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login_simple, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        try {
            // Initialize SharedPreferences
            sharedPreferences = getActivity().getSharedPreferences(PREFS_NAME, android.content.Context.MODE_PRIVATE);
            
            // Initialize UI components
            initViews(view);
            
            // Load saved credentials
            loadSavedCredentials();
            
            // Setup click listeners
            setupClickListeners();
            
            // Setup Enter key listener for password field
            setupEnterKeyListener();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi khởi tạo UI: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Initialize UI components
     */
    private void initViews(View view) {
        etEmail = view.findViewById(R.id.et_email);
        etPassword = view.findViewById(R.id.et_password);
        cbRememberMe = view.findViewById(R.id.cb_remember_me);
        tvForgotPassword = view.findViewById(R.id.tv_forgot_password);
        btnLogin = view.findViewById(R.id.btn_login);
        btnGoogleLogin = view.findViewById(R.id.btn_google_login);
        tvRegisterLink = view.findViewById(R.id.tv_register_link);
        progressBar = view.findViewById(R.id.progress_bar);
    }
    
    /**
     * Setup Enter key listener for password field
     */
    private void setupEnterKeyListener() {
        if (etPassword != null) {
            etPassword.setOnEditorActionListener((v, actionId, event) -> {
                if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_DONE || 
                    (event != null && event.getKeyCode() == android.view.KeyEvent.KEYCODE_ENTER)) {
                    if (validateInputs()) {
                        performLogin();
                    }
                    return true;
                }
                return false;
            });
        }
    }
    
    /**
     * Load saved credentials from SharedPreferences
     */
    private void loadSavedCredentials() {
        if (sharedPreferences == null) return;
        
        boolean remember = sharedPreferences.getBoolean(KEY_REMEMBER, false);
        if (remember) {
            String savedEmail = sharedPreferences.getString(KEY_EMAIL, "");
            String savedPassword = sharedPreferences.getString(KEY_PASSWORD, "");
            
            if (etEmail != null && !savedEmail.isEmpty()) {
                etEmail.setText(savedEmail);
            }
            if (etPassword != null && !savedPassword.isEmpty()) {
                etPassword.setText(savedPassword);
            }
            if (cbRememberMe != null) {
                cbRememberMe.setChecked(true);
            }
        }
    }
    
    /**
     * Save credentials to SharedPreferences
     */
    private void saveCredentials(String email, String password, boolean remember) {
        if (sharedPreferences == null) return;
        
        SharedPreferences.Editor editor = sharedPreferences.edit();
        if (remember) {
            editor.putString(KEY_EMAIL, email);
            editor.putString(KEY_PASSWORD, password);
            editor.putBoolean(KEY_REMEMBER, true);
        } else {
            editor.clear();
        }
        editor.apply();
    }
    
    /**
     * Setup click listeners for buttons
     */
    private void setupClickListeners() {
        // Login button
        if (btnLogin != null) {
            btnLogin.setOnClickListener(v -> {
                try {
                    if (validateInputs()) {
                        performLogin();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi đăng nhập: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
        
        // Register link
        if (tvRegisterLink != null) {
            tvRegisterLink.setOnClickListener(v -> {
                try {
                    // Navigate to RegisterFragment
                    if (getActivity() instanceof MainActivity) {
                        ((MainActivity) getActivity()).loadFragment(new RegisterFragmentSimple());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi chuyển màn hình: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
        
        // Forgot password link
        if (tvForgotPassword != null) {
            tvForgotPassword.setOnClickListener(v -> {
                try {
                    // Navigate to ForgotPasswordFragment
                    if (getActivity() instanceof MainActivity) {
                        ((MainActivity) getActivity()).loadFragment(new ForgotPasswordFragment());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi chuyển màn hình: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
        
        // Google login button
        if (btnGoogleLogin != null) {
            btnGoogleLogin.setOnClickListener(v -> {
                Toast.makeText(getContext(), "Google Login - Coming Soon", Toast.LENGTH_SHORT).show();
            });
        }
    }
    
    /**
     * Validate all input fields
     * @return true if all validations pass
     */
    private boolean validateInputs() {
        boolean isValid = true;
        
        // Validate email
        if (!validateEmail()) {
            isValid = false;
        }
        
        // Validate password
        if (!validatePassword()) {
            isValid = false;
        }
        
        return isValid;
    }
    
    /**
     * Validate email input
     * @return true if valid
     */
    private boolean validateEmail() {
        if (etEmail == null) return false;
        
        String email = etEmail.getText().toString().trim();
        
        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Email không được để trống");
            return false;
        }
        
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Email không hợp lệ");
            return false;
        }
        
        etEmail.setError(null);
        return true;
    }
    
    /**
     * Validate password input
     * @return true if valid
     */
    private boolean validatePassword() {
        if (etPassword == null) return false;
        
        String password = etPassword.getText().toString();
        
        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Mật khẩu không được để trống");
            return false;
        }
        
        if (password.length() < 6) {
            etPassword.setError("Mật khẩu phải có ít nhất 6 ký tự");
            return false;
        }
        
        etPassword.setError(null);
        return true;
    }
    
    /**
     * Perform login with current input values
     */
    private void performLogin() {
        if (etEmail == null || etPassword == null) return;
        
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();
        
        // Show loading
        if (progressBar != null) {
            progressBar.setVisibility(View.VISIBLE);
        }
        if (btnLogin != null) {
            btnLogin.setEnabled(false);
        }
        
        // Call API
        new LoginTask().execute(email, password);
    }
    
    /**
     * Login AsyncTask
     */
    private class LoginTask extends AsyncTask<String, Void, ApiResponse<LoginResponse>> {
        
        @Override
        protected ApiResponse<LoginResponse> doInBackground(String... params) {
            try {
                String email = params[0];
                String password = params[1];
                
                // Create login request
                LoginRequest request = new LoginRequest(email, password);
                
                // Call API
                AuthRepositoryImpl authRepository = new AuthRepositoryImpl(getContext());
                return authRepository.login(request);
                
            } catch (Exception e) {
                e.printStackTrace();
                ApiResponse<LoginResponse> errorResponse = new ApiResponse<>();
                errorResponse.setSuccess(false);
                errorResponse.setMessage("Login error: " + e.getMessage());
                return errorResponse;
            }
        }
        
        @Override
        protected void onPostExecute(ApiResponse<LoginResponse> result) {
            try {
                // Hide loading
                if (progressBar != null) {
                    progressBar.setVisibility(View.GONE);
                }
                if (btnLogin != null) {
                    btnLogin.setEnabled(true);
                }
                
                if (result != null && result.isSuccess()) {
                    // Login successful
                    Toast.makeText(getContext(), "Đăng nhập thành công!", Toast.LENGTH_SHORT).show();
                    
                    // Save credentials if remember me is checked
                    if (cbRememberMe != null && cbRememberMe.isChecked()) {
                        saveCredentials(etEmail.getText().toString().trim(), etPassword.getText().toString(), true);
                    } else {
                        saveCredentials("", "", false);
                    }
                    
                    // Save session data
                    SessionManager sessionManager = new SessionManager(getContext());
                    if (result.getData() != null) {
                        sessionManager.saveLoginSession(
                            result.getData().getAccessToken(),
                            result.getData().getRefreshToken(),
                            result.getData().getUserId(),
                            result.getData().getEmail(),
                            result.getData().getFullName()
                        );
                    }
                    
                    // Navigate to HomeActivity
                    Intent intent = new Intent(getActivity(), HomeActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    getActivity().finish();
                } else {
                    // Login failed
                    String errorMessage = result != null ? result.getMessage() : "Login failed";
                    Toast.makeText(getContext(), errorMessage, Toast.LENGTH_LONG).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(getContext(), "Lỗi đăng nhập: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        }
    }
}
