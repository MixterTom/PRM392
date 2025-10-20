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
import com.evservicecenter.mobile.data.repository.AuthRepositoryImpl;
import com.evservicecenter.mobile.domain.entities.*;
import android.os.AsyncTask;
import com.evservicecenter.mobile.presentation.MainActivity;

/**
 * Forgot Password Fragment - Password reset request
 * Clean Architecture - Presentation Layer
 */
public class ForgotPasswordFragment extends Fragment {
    
    // UI Components
    private android.widget.EditText etEmail;
    private android.widget.Button btnSendReset;
    private android.widget.Button btnBackToLogin;
    private android.widget.ProgressBar progressBar;
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_forgot_password, container, false);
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
            Toast.makeText(getContext(), "Lỗi khởi tạo Forgot Password: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Initialize UI components
     */
    private void initViews(View view) {
        etEmail = view.findViewById(R.id.et_email);
        btnSendReset = view.findViewById(R.id.btn_send_reset);
        btnBackToLogin = view.findViewById(R.id.btn_back_to_login);
        progressBar = view.findViewById(R.id.progress_bar);
    }
    
    /**
     * Setup click listeners
     */
    private void setupClickListeners() {
        // Send reset button
        if (btnSendReset != null) {
            btnSendReset.setOnClickListener(v -> {
                try {
                    if (validateEmail()) {
                        performSendReset();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi gửi reset: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
        
        // Back to login button
        if (btnBackToLogin != null) {
            btnBackToLogin.setOnClickListener(v -> {
                try {
                    // Navigate back to LoginFragment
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
     * Perform send reset password
     */
    private void performSendReset() {
        String email = etEmail.getText().toString().trim();
        
        // Show loading
        if (progressBar != null) {
            progressBar.setVisibility(View.VISIBLE);
        }
        if (btnSendReset != null) {
            btnSendReset.setEnabled(false);
        }
        
        // Call API
        new SendResetTask().execute(email);
    }
    
    /**
     * Send Reset Password AsyncTask
     */
    private class SendResetTask extends AsyncTask<String, Void, ApiResponse<Void>> {
        
        @Override
        protected ApiResponse<Void> doInBackground(String... params) {
            try {
                String email = params[0];
                
                // Call API
                AuthRepositoryImpl authRepository = new AuthRepositoryImpl(getContext());
                return authRepository.requestPasswordReset(email);
                
            } catch (Exception e) {
                e.printStackTrace();
                ApiResponse<Void> errorResponse = new ApiResponse<>();
                errorResponse.setSuccess(false);
                errorResponse.setMessage("Send reset error: " + e.getMessage());
                return errorResponse;
            }
        }
        
        @Override
        protected void onPostExecute(ApiResponse<Void> result) {
            try {
                // Hide loading
                if (progressBar != null) {
                    progressBar.setVisibility(View.GONE);
                }
                if (btnSendReset != null) {
                    btnSendReset.setEnabled(true);
                }
                
                if (result != null && result.isSuccess()) {
                    // Send reset successful
                    Toast.makeText(getContext(), "Mã OTP đã được gửi đến email của bạn!", Toast.LENGTH_SHORT).show();
                    
                    // Navigate to OTP verification
                    if (getActivity() instanceof MainActivity) {
                        OtpFragment otpFragment = new OtpFragment();
                        Bundle args = new Bundle();
                        args.putString("email", etEmail.getText().toString().trim());
                        otpFragment.setArguments(args);
                        ((MainActivity) getActivity()).loadFragment(otpFragment);
                    }
                } else {
                    // Send reset failed
                    String errorMessage = result != null ? result.getMessage() : "Gửi email reset thất bại";
                    Toast.makeText(getContext(), errorMessage, Toast.LENGTH_LONG).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(getContext(), "Lỗi gửi reset: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        }
    }
}
