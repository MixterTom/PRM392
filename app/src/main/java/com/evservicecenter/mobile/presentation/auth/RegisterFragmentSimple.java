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
import android.os.Bundle;

/**
 * Register Fragment Simple - Không có ViewModel, không có Material Components
 * Clean Architecture - Presentation Layer
 */
public class RegisterFragmentSimple extends Fragment {
    
    // UI Components
    private android.widget.EditText etFullName;
    private android.widget.EditText etEmail;
    private android.widget.EditText etPhone;
    private android.widget.EditText etPassword;
    private android.widget.EditText etConfirmPassword;
    private android.widget.Button btnRegister;
    private android.widget.TextView tvLoginLink;
    private android.widget.ProgressBar progressBar;
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_register_simple, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        try {
            // Initialize UI components
            initViews(view);
            
            // Setup click listeners
            setupClickListeners();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi khởi tạo UI: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Initialize UI components
     */
    private void initViews(View view) {
        etFullName = view.findViewById(R.id.et_full_name);
        etEmail = view.findViewById(R.id.et_email);
        etPhone = view.findViewById(R.id.et_phone);
        etPassword = view.findViewById(R.id.et_password);
        etConfirmPassword = view.findViewById(R.id.et_confirm_password);
        btnRegister = view.findViewById(R.id.btn_register);
        tvLoginLink = view.findViewById(R.id.tv_login_link);
        progressBar = view.findViewById(R.id.progress_bar);
    }
    
    /**
     * Setup click listeners for buttons
     */
    private void setupClickListeners() {
        // Register button
        if (btnRegister != null) {
            btnRegister.setOnClickListener(v -> {
                try {
                    if (validateInputs()) {
                        performRegister();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi đăng ký: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
        
        // Login link
        if (tvLoginLink != null) {
            tvLoginLink.setOnClickListener(v -> {
                try {
                    // Navigate to LoginFragment
                    if (getActivity() instanceof MainActivity) {
                        ((MainActivity) getActivity()).loadFragment(new LoginFragmentSimple());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi chuyển màn hình: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
    }
    
    /**
     * Validate all input fields
     * @return true if all validations pass
     */
    private boolean validateInputs() {
        boolean isValid = true;
        
        // Validate full name
        if (!validateFullName()) {
            isValid = false;
        }
        
        // Validate email
        if (!validateEmail()) {
            isValid = false;
        }
        
        // Validate phone
        if (!validatePhone()) {
            isValid = false;
        }
        
        // Validate password
        if (!validatePassword()) {
            isValid = false;
        }
        
        // Validate confirm password
        if (!validateConfirmPassword()) {
            isValid = false;
        }
        
        return isValid;
    }
    
    /**
     * Validate full name input
     * @return true if valid
     */
    private boolean validateFullName() {
        if (etFullName == null) return false;
        
        String fullName = etFullName.getText().toString().trim();
        
        if (TextUtils.isEmpty(fullName)) {
            etFullName.setError("Họ tên không được để trống");
            return false;
        }
        
        etFullName.setError(null);
        return true;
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
     * Validate phone input
     * @return true if valid
     */
    private boolean validatePhone() {
        if (etPhone == null) return false;
        
        String phone = etPhone.getText().toString().trim();
        
        if (TextUtils.isEmpty(phone)) {
            etPhone.setError("Số điện thoại không được để trống");
            return false;
        }
        
        if (phone.length() < 10) {
            etPhone.setError("Số điện thoại phải có ít nhất 10 số");
            return false;
        }
        
        etPhone.setError(null);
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
     * Validate confirm password input
     * @return true if valid
     */
    private boolean validateConfirmPassword() {
        if (etConfirmPassword == null || etPassword == null) return false;
        
        String password = etPassword.getText().toString();
        String confirmPassword = etConfirmPassword.getText().toString();
        
        if (TextUtils.isEmpty(confirmPassword)) {
            etConfirmPassword.setError("Xác nhận mật khẩu không được để trống");
            return false;
        }
        
        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError("Mật khẩu xác nhận không khớp");
            return false;
        }
        
        etConfirmPassword.setError(null);
        return true;
    }
    
    /**
     * Perform register with current input values
     */
    private void performRegister() {
        if (etFullName == null || etEmail == null || etPhone == null || 
            etPassword == null || etConfirmPassword == null) return;
        
        String fullName = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String password = etPassword.getText().toString();
        
        // Show loading
        if (progressBar != null) {
            progressBar.setVisibility(View.VISIBLE);
        }
        if (btnRegister != null) {
            btnRegister.setEnabled(false);
        }
        
        // Simulate register (replace with real API call later)
        new android.os.Handler().postDelayed(() -> {
            try {
                // Hide loading
                if (progressBar != null) {
                    progressBar.setVisibility(View.GONE);
                }
                if (btnRegister != null) {
                    btnRegister.setEnabled(true);
                }
                
                // Show success message
                Toast.makeText(getContext(), "Đăng ký thành công! Vui lòng xác thực email.", Toast.LENGTH_SHORT).show();
                
                // Navigate to OTP verification
                if (getActivity() instanceof MainActivity) {
                    OtpFragment otpFragment = new OtpFragment();
                    Bundle args = new Bundle();
                    args.putString("email", email);
                    otpFragment.setArguments(args);
                    ((MainActivity) getActivity()).loadFragment(otpFragment);
                }
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(getContext(), "Lỗi đăng ký: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        }, 2000);
    }
}
