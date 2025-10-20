package com.evservicecenter.mobile.presentation.home.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.evservicecenter.mobile.R;
import com.evservicecenter.mobile.presentation.auth.LoginFragmentSimple;
import com.evservicecenter.mobile.data.repository.AuthRepositoryImpl;
import com.evservicecenter.mobile.data.session.SessionManager;
import com.evservicecenter.mobile.domain.entities.*;
import android.os.AsyncTask;

/**
 * Profile Fragment - User profile and settings
 * Clean Architecture - Presentation Layer
 */
public class ProfileFragment extends Fragment {
    
    // UI Components
    private TextView tvUserName;
    private TextView tvUserEmail;
    private Button btnEditProfile;
    private Button btnChangePassword;
    private Button btnLogout;
    private android.widget.ProgressBar progressBar;
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        try {
            // Initialize UI components
            initViews(view);
            
            // Setup UI
            setupUI();
            
            // Setup click listeners
            setupClickListeners();
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi khởi tạo Profile: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Initialize UI components
     */
    private void initViews(View view) {
        tvUserName = view.findViewById(R.id.tv_user_name);
        tvUserEmail = view.findViewById(R.id.tv_user_email);
        btnEditProfile = view.findViewById(R.id.btn_edit_profile);
        btnChangePassword = view.findViewById(R.id.btn_change_password);
        btnLogout = view.findViewById(R.id.btn_logout);
        progressBar = view.findViewById(R.id.progress_bar);
    }
    
    /**
     * Setup UI components
     */
    private void setupUI() {
        // Load user data from API
        loadUserProfile();
    }
    
    /**
     * Load user profile from API
     */
    private void loadUserProfile() {
        // Show loading
        if (progressBar != null) {
            progressBar.setVisibility(View.VISIBLE);
        }
        
        // Call API
        new LoadProfileTask().execute();
    }
    
    /**
     * Setup click listeners
     */
    private void setupClickListeners() {
        // Edit Profile button
        if (btnEditProfile != null) {
            btnEditProfile.setOnClickListener(v -> {
                try {
                    // Show edit profile dialog
                    showEditProfileDialog();
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
        
        // Change Password button
        if (btnChangePassword != null) {
            btnChangePassword.setOnClickListener(v -> {
                try {
                    // Show change password dialog
                    showChangePasswordDialog();
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
        
        // Logout button
        if (btnLogout != null) {
            btnLogout.setOnClickListener(v -> {
                try {
                    // Call logout API
                    performLogout();
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi đăng xuất: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
    }
    
    /**
     * Perform logout
     */
    private void performLogout() {
        // Show loading
        if (progressBar != null) {
            progressBar.setVisibility(View.VISIBLE);
        }
        if (btnLogout != null) {
            btnLogout.setEnabled(false);
        }
        
        // Call API
        new LogoutTask().execute();
    }
    
    /**
     * Show change password dialog
     */
    private void showChangePasswordDialog() {
        try {
            // Create dialog
            android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(getContext());
            builder.setTitle("Đổi mật khẩu");
            
            // Create input layout
            android.widget.LinearLayout layout = new android.widget.LinearLayout(getContext());
            layout.setOrientation(android.widget.LinearLayout.VERTICAL);
            layout.setPadding(50, 20, 50, 20);
            
            // Current password input
            android.widget.EditText etCurrentPassword = new android.widget.EditText(getContext());
            etCurrentPassword.setHint("Mật khẩu hiện tại");
            etCurrentPassword.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
            layout.addView(etCurrentPassword);
            
            // New password input
            android.widget.EditText etNewPassword = new android.widget.EditText(getContext());
            etNewPassword.setHint("Mật khẩu mới");
            etNewPassword.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
            layout.addView(etNewPassword);
            
            // Confirm password input
            android.widget.EditText etConfirmPassword = new android.widget.EditText(getContext());
            etConfirmPassword.setHint("Xác nhận mật khẩu mới");
            etConfirmPassword.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
            layout.addView(etConfirmPassword);
            
            builder.setView(layout);
            
            // Set buttons
            builder.setPositiveButton("Đổi mật khẩu", (dialog, which) -> {
                try {
                    String currentPassword = etCurrentPassword.getText().toString().trim();
                    String newPassword = etNewPassword.getText().toString().trim();
                    String confirmPassword = etConfirmPassword.getText().toString().trim();
                    
                    if (currentPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
                        Toast.makeText(getContext(), "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    if (!newPassword.equals(confirmPassword)) {
                        Toast.makeText(getContext(), "Mật khẩu mới không khớp", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    if (newPassword.length() < 6) {
                        Toast.makeText(getContext(), "Mật khẩu mới phải có ít nhất 6 ký tự", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    // Call change password API
                    performChangePassword(currentPassword, newPassword);
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi đổi mật khẩu: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
            
            builder.setNegativeButton("Hủy", (dialog, which) -> dialog.dismiss());
            
            // Show dialog
            android.app.AlertDialog dialog = builder.create();
            dialog.show();
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi hiển thị dialog: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Perform change password
     */
    private void performChangePassword(String currentPassword, String newPassword) {
        if (progressBar != null) {
            progressBar.setVisibility(View.VISIBLE);
        }
        new ChangePasswordTask().execute(currentPassword, newPassword);
    }
    
    /**
     * Show edit profile dialog
     */
    private void showEditProfileDialog() {
        try {
            // Create dialog
            android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(getContext());
            builder.setTitle("Chỉnh sửa hồ sơ");
            
            // Create input layout
            android.widget.LinearLayout layout = new android.widget.LinearLayout(getContext());
            layout.setOrientation(android.widget.LinearLayout.VERTICAL);
            layout.setPadding(50, 20, 50, 20);
            
            // Name input
            android.widget.EditText etName = new android.widget.EditText(getContext());
            etName.setHint("Họ và tên");
            etName.setText(tvUserName != null ? tvUserName.getText().toString() : "");
            layout.addView(etName);
            
            // Email input
            android.widget.EditText etEmail = new android.widget.EditText(getContext());
            etEmail.setHint("Email");
            etEmail.setText(tvUserEmail != null ? tvUserEmail.getText().toString() : "");
            etEmail.setInputType(android.text.InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
            layout.addView(etEmail);
            
            builder.setView(layout);
            
            // Set buttons
            builder.setPositiveButton("Cập nhật", (dialog, which) -> {
                try {
                    String newName = etName.getText().toString().trim();
                    String newEmail = etEmail.getText().toString().trim();
                    
                    if (newName.isEmpty() || newEmail.isEmpty()) {
                        Toast.makeText(getContext(), "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    // Update UI
                    if (tvUserName != null) {
                        tvUserName.setText(newName);
                    }
                    if (tvUserEmail != null) {
                        tvUserEmail.setText(newEmail);
                    }
                    
                    Toast.makeText(getContext(), "Cập nhật hồ sơ thành công!", Toast.LENGTH_SHORT).show();
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi cập nhật: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
            
            builder.setNegativeButton("Hủy", (dialog, which) -> dialog.dismiss());
            
            // Show dialog
            android.app.AlertDialog dialog = builder.create();
            dialog.show();
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi hiển thị dialog: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Change Password AsyncTask
     */
    private class ChangePasswordTask extends AsyncTask<String, Void, ApiResponse<Void>> {
        @Override
        protected ApiResponse<Void> doInBackground(String... params) {
            try {
                String currentPassword = params[0];
                String newPassword = params[1];
                AuthRepositoryImpl authRepository = new AuthRepositoryImpl(getContext());
                return authRepository.changePassword(currentPassword, newPassword);
            } catch (Exception e) {
                ApiResponse<Void> errorResponse = new ApiResponse<>();
                errorResponse.setSuccess(false);
                errorResponse.setMessage("Change password error: " + e.getMessage());
                return errorResponse;
            }
        }

        @Override
        protected void onPostExecute(ApiResponse<Void> result) {
            if (progressBar != null) {
                progressBar.setVisibility(View.GONE);
            }
            
            if (result != null && result.isSuccess()) {
                Toast.makeText(getContext(), "Đổi mật khẩu thành công!", Toast.LENGTH_SHORT).show();
            } else {
                String errorMessage = result != null ? result.getMessage() : "Đổi mật khẩu thất bại";
                Toast.makeText(getContext(), errorMessage, Toast.LENGTH_LONG).show();
            }
        }
    }
    
    /**
     * Load Profile AsyncTask
     */
    private class LoadProfileTask extends AsyncTask<Void, Void, ApiResponse<User>> {
        
        @Override
        protected ApiResponse<User> doInBackground(Void... params) {
            try {
                // Call API
                AuthRepositoryImpl authRepository = new AuthRepositoryImpl(getContext());
                return authRepository.getProfile();
                
            } catch (Exception e) {
                e.printStackTrace();
                ApiResponse<User> errorResponse = new ApiResponse<>();
                errorResponse.setSuccess(false);
                errorResponse.setMessage("Load profile error: " + e.getMessage());
                return errorResponse;
            }
        }
        
        @Override
        protected void onPostExecute(ApiResponse<User> result) {
            try {
                // Hide loading
                if (progressBar != null) {
                    progressBar.setVisibility(View.GONE);
                }
                
                if (result != null && result.isSuccess() && result.getData() != null) {
                    // Load profile successful
                    User user = result.getData();
                    if (tvUserName != null) {
                        tvUserName.setText(user.getFullName() != null ? user.getFullName() : "Nguyễn Văn Tiến");
                    }
                    if (tvUserEmail != null) {
                        tvUserEmail.setText(user.getEmail() != null ? user.getEmail() : "nguyenvantien0578@gmail.com");
                    }
                    
                    // Show success message
                    String message = result.getMessage() != null ? result.getMessage() : "Đã tải thông tin profile thành công!";
                    Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
                } else {
                    // Load profile failed - use default values
                    if (tvUserName != null) {
                        tvUserName.setText("Nguyễn Văn Tiến");
                    }
                    if (tvUserEmail != null) {
                        tvUserEmail.setText("nguyenvantien0578@gmail.com");
                    }
                    
                    String errorMessage = result != null ? result.getMessage() : "Không thể tải thông tin profile";
                    Toast.makeText(getContext(), errorMessage, Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(getContext(), "Lỗi tải profile: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        }
    }
    
    /**
     * Logout AsyncTask
     */
    private class LogoutTask extends AsyncTask<Void, Void, ApiResponse<Void>> {
        
        @Override
        protected ApiResponse<Void> doInBackground(Void... params) {
            try {
                // Call API
                AuthRepositoryImpl authRepository = new AuthRepositoryImpl(getContext());
                return authRepository.logout();
                
            } catch (Exception e) {
                e.printStackTrace();
                ApiResponse<Void> errorResponse = new ApiResponse<>();
                errorResponse.setSuccess(false);
                errorResponse.setMessage("Logout error: " + e.getMessage());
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
                if (btnLogout != null) {
                    btnLogout.setEnabled(true);
                }
                
                if (result != null && result.isSuccess()) {
                    // Clear session data
                    SessionManager sessionManager = new SessionManager(getContext());
                    sessionManager.clearSession();
                    
                    // Logout successful
                    Toast.makeText(getContext(), "Đăng xuất thành công!", Toast.LENGTH_SHORT).show();
                    
                    // Navigate back to login
                    Intent intent = new Intent(getActivity(), com.evservicecenter.mobile.presentation.MainActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    getActivity().finish();
                } else {
                    // Logout failed
                    String errorMessage = result != null ? result.getMessage() : "Đăng xuất thất bại";
                    Toast.makeText(getContext(), errorMessage, Toast.LENGTH_LONG).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(getContext(), "Lỗi đăng xuất: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        }
    }
}
