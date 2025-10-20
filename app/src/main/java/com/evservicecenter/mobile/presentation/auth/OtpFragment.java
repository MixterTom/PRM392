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
import android.content.Intent;
import com.evservicecenter.mobile.presentation.home.HomeActivity;

/**
 * OTP Fragment - Email verification
 * Clean Architecture - Presentation Layer
 */
public class OtpFragment extends Fragment {
    
    // UI Components
    private android.widget.EditText etOtp1;
    private android.widget.EditText etOtp2;
    private android.widget.EditText etOtp3;
    private android.widget.EditText etOtp4;
    private android.widget.EditText etOtp5;
    private android.widget.EditText etOtp6;
    private android.widget.Button btnVerifyOtp;
    private android.widget.Button btnResendOtp;
    private android.widget.TextView tvEmail;
    private android.widget.TextView tvCountdown;
    private android.widget.ProgressBar progressBar;
    
    private String userEmail;
    private int countdownSeconds = 60;
    private android.os.CountDownTimer countDownTimer;
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_otp, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        try {
            // Get email from arguments
            if (getArguments() != null) {
                userEmail = getArguments().getString("email", "");
            }
            
            // Initialize UI components
            initViews(view);
            
            // Setup UI
            setupUI();
            
            // Setup click listeners
            setupClickListeners();
            
            // Start countdown
            startCountdown();
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi khởi tạo OTP: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Initialize UI components
     */
    private void initViews(View view) {
        etOtp1 = view.findViewById(R.id.et_otp_1);
        etOtp2 = view.findViewById(R.id.et_otp_2);
        etOtp3 = view.findViewById(R.id.et_otp_3);
        etOtp4 = view.findViewById(R.id.et_otp_4);
        etOtp5 = view.findViewById(R.id.et_otp_5);
        etOtp6 = view.findViewById(R.id.et_otp_6);
        btnVerifyOtp = view.findViewById(R.id.btn_verify_otp);
        btnResendOtp = view.findViewById(R.id.btn_resend_otp);
        tvEmail = view.findViewById(R.id.tv_email);
        tvCountdown = view.findViewById(R.id.tv_countdown);
        progressBar = view.findViewById(R.id.progress_bar);
    }
    
    /**
     * Setup UI components
     */
    private void setupUI() {
        // Display email
        if (tvEmail != null && !TextUtils.isEmpty(userEmail)) {
            tvEmail.setText("Mã OTP đã được gửi đến " + userEmail);
        }
        
        // Setup OTP input listeners
        setupOtpInputListeners();
    }
    
    /**
     * Setup OTP input listeners for auto-focus
     */
    private void setupOtpInputListeners() {
        etOtp1.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() == 1) {
                    etOtp2.requestFocus();
                }
            }
            
            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });
        
        etOtp2.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() == 1) {
                    etOtp3.requestFocus();
                }
            }
            
            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });
        
        etOtp3.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() == 1) {
                    etOtp4.requestFocus();
                }
            }
            
            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });
        
        etOtp4.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() == 1) {
                    etOtp5.requestFocus();
                }
            }
            
            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });
        
        etOtp5.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() == 1) {
                    etOtp6.requestFocus();
                }
            }
            
            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });
    }
    
    /**
     * Setup click listeners
     */
    private void setupClickListeners() {
        // Verify OTP button
        if (btnVerifyOtp != null) {
            btnVerifyOtp.setOnClickListener(v -> {
                try {
                    if (validateOtpInputs()) {
                        performVerifyOtp();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi xác thực OTP: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
        
        // Resend OTP button
        if (btnResendOtp != null) {
            btnResendOtp.setOnClickListener(v -> {
                try {
                    performResendOtp();
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi gửi lại OTP: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
    }
    
    /**
     * Validate OTP inputs
     * @return true if all fields are filled
     */
    private boolean validateOtpInputs() {
        String otp1 = etOtp1.getText().toString().trim();
        String otp2 = etOtp2.getText().toString().trim();
        String otp3 = etOtp3.getText().toString().trim();
        String otp4 = etOtp4.getText().toString().trim();
        String otp5 = etOtp5.getText().toString().trim();
        String otp6 = etOtp6.getText().toString().trim();
        
        if (TextUtils.isEmpty(otp1) || TextUtils.isEmpty(otp2) || TextUtils.isEmpty(otp3) ||
            TextUtils.isEmpty(otp4) || TextUtils.isEmpty(otp5) || TextUtils.isEmpty(otp6)) {
            Toast.makeText(getContext(), "Vui lòng nhập đầy đủ mã OTP", Toast.LENGTH_SHORT).show();
            return false;
        }
        
        return true;
    }
    
    /**
     * Get complete OTP code
     * @return OTP code
     */
    private String getOtpCode() {
        return etOtp1.getText().toString().trim() +
               etOtp2.getText().toString().trim() +
               etOtp3.getText().toString().trim() +
               etOtp4.getText().toString().trim() +
               etOtp5.getText().toString().trim() +
               etOtp6.getText().toString().trim();
    }
    
    /**
     * Perform OTP verification
     */
    private void performVerifyOtp() {
        String otpCode = getOtpCode();
        
        // Show loading
        if (progressBar != null) {
            progressBar.setVisibility(View.VISIBLE);
        }
        if (btnVerifyOtp != null) {
            btnVerifyOtp.setEnabled(false);
        }
        
        // Call API
        new VerifyOtpTask().execute(userEmail, otpCode);
    }
    
    /**
     * Perform resend OTP
     */
    private void performResendOtp() {
        // Show loading
        if (progressBar != null) {
            progressBar.setVisibility(View.VISIBLE);
        }
        if (btnResendOtp != null) {
            btnResendOtp.setEnabled(false);
        }
        
        // Call API
        new ResendOtpTask().execute(userEmail);
    }
    
    /**
     * Start countdown timer
     */
    private void startCountdown() {
        countDownTimer = new android.os.CountDownTimer(60000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                countdownSeconds = (int) (millisUntilFinished / 1000);
                if (tvCountdown != null) {
                    tvCountdown.setText("Gửi lại mã sau " + countdownSeconds + "s");
                }
            }
            
            @Override
            public void onFinish() {
                if (tvCountdown != null) {
                    tvCountdown.setText("Gửi lại mã OTP");
                }
                if (btnResendOtp != null) {
                    btnResendOtp.setEnabled(true);
                }
            }
        }.start();
    }
    
    /**
     * Verify OTP AsyncTask
     */
    private class VerifyOtpTask extends AsyncTask<String, Void, ApiResponse<Void>> {
        
        @Override
        protected ApiResponse<Void> doInBackground(String... params) {
            try {
                String email = params[0];
                String otp = params[1];
                
                // Call API
                AuthRepositoryImpl authRepository = new AuthRepositoryImpl(getContext());
                return authRepository.verifyEmail(email, otp);
                
            } catch (Exception e) {
                e.printStackTrace();
                ApiResponse<Void> errorResponse = new ApiResponse<>();
                errorResponse.setSuccess(false);
                errorResponse.setMessage("Verify OTP error: " + e.getMessage());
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
                if (btnVerifyOtp != null) {
                    btnVerifyOtp.setEnabled(true);
                }
                
                if (result != null && result.isSuccess()) {
                    // OTP verification successful
                    Toast.makeText(getContext(), "Xác thực email thành công!", Toast.LENGTH_SHORT).show();
                    
                    // Navigate to HomeActivity
                    Intent intent = new Intent(getActivity(), HomeActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    getActivity().finish();
                } else {
                    // OTP verification failed
                    String errorMessage = result != null ? result.getMessage() : "Xác thực OTP thất bại";
                    Toast.makeText(getContext(), errorMessage, Toast.LENGTH_LONG).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(getContext(), "Lỗi xác thực OTP: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        }
    }
    
    /**
     * Resend OTP AsyncTask
     */
    private class ResendOtpTask extends AsyncTask<String, Void, ApiResponse<Void>> {
        
        @Override
        protected ApiResponse<Void> doInBackground(String... params) {
            try {
                String email = params[0];
                
                // Call API
                AuthRepositoryImpl authRepository = new AuthRepositoryImpl(getContext());
                return authRepository.resendVerification(email);
                
            } catch (Exception e) {
                e.printStackTrace();
                ApiResponse<Void> errorResponse = new ApiResponse<>();
                errorResponse.setSuccess(false);
                errorResponse.setMessage("Resend OTP error: " + e.getMessage());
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
                if (btnResendOtp != null) {
                    btnResendOtp.setEnabled(true);
                }
                
                if (result != null && result.isSuccess()) {
                    // Resend OTP successful
                    Toast.makeText(getContext(), "Mã OTP mới đã được gửi!", Toast.LENGTH_SHORT).show();
                    
                    // Restart countdown
                    startCountdown();
                } else {
                    // Resend OTP failed
                    String errorMessage = result != null ? result.getMessage() : "Gửi lại OTP thất bại";
                    Toast.makeText(getContext(), errorMessage, Toast.LENGTH_LONG).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(getContext(), "Lỗi gửi lại OTP: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        }
    }
    
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}
