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
import com.evservicecenter.mobile.R;
import com.evservicecenter.mobile.presentation.MainActivity;
import com.evservicecenter.mobile.presentation.auth.viewmodel.RegisterViewModel;
import com.evservicecenter.mobile.presentation.auth.viewmodel.RegisterViewModelFactory;
import com.google.android.material.textfield.TextInputLayout;

/**
 * Register Fragment - User registration screen
 * Clean Architecture - Presentation Layer
 */
public class RegisterFragment extends Fragment {
    
    private RegisterViewModel registerViewModel;
    
    // UI Components
    private com.google.android.material.textfield.TextInputEditText etFullName;
    private com.google.android.material.textfield.TextInputEditText etEmail;
    private com.google.android.material.textfield.TextInputEditText etPhone;
    private com.google.android.material.textfield.TextInputEditText etPassword;
    private com.google.android.material.textfield.TextInputEditText etConfirmPassword;
    private com.google.android.material.textfield.TextInputEditText etDateOfBirth;
    private com.google.android.material.textfield.TextInputEditText etAddress;
    private com.google.android.material.radiobutton.MaterialRadioButton rbMale;
    private com.google.android.material.radiobutton.MaterialRadioButton rbFemale;
    private com.google.android.material.checkbox.MaterialCheckBox cbTerms;
    private com.google.android.material.button.MaterialButton btnRegister;
    private com.google.android.material.button.MaterialButton btnGoogleRegister;
    private com.google.android.material.textview.MaterialTextView tvLoginLink;
    private com.google.android.material.textview.MaterialTextView tvTermsLink;
    private android.widget.ProgressBar progressBar;
    private android.widget.RadioGroup rgGender;
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_register, container, false);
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
        etFullName = view.findViewById(R.id.et_full_name);
        etEmail = view.findViewById(R.id.et_email);
        etPhone = view.findViewById(R.id.et_phone);
        etPassword = view.findViewById(R.id.et_password);
        etConfirmPassword = view.findViewById(R.id.et_confirm_password);
        etDateOfBirth = view.findViewById(R.id.et_date_of_birth);
        etAddress = view.findViewById(R.id.et_address);
        rbMale = view.findViewById(R.id.rb_male);
        rbFemale = view.findViewById(R.id.rb_female);
        cbTerms = view.findViewById(R.id.cb_terms);
        btnRegister = view.findViewById(R.id.btn_register);
        btnGoogleRegister = view.findViewById(R.id.btn_google_register);
        tvLoginLink = view.findViewById(R.id.tv_login_link);
        tvTermsLink = view.findViewById(R.id.tv_terms_link);
        progressBar = view.findViewById(R.id.progress_bar);
        rgGender = view.findViewById(R.id.rg_gender);
    }
    
    /**
     * Initialize ViewModel with dependency injection
     */
    private void initializeViewModel() {
        RegisterViewModelFactory factory = new RegisterViewModelFactory();
        registerViewModel = new ViewModelProvider(this, factory).get(RegisterViewModel.class);
    }
    
    /**
     * Setup UI components
     */
    private void setupUI() {
        // Setup input fields
        setupInputFields();
        
        // Setup date picker
        setupDatePicker();
        
        // Setup Google register button
        setupGoogleRegisterButton();
    }
    
    /**
     * Setup input fields with validation
     */
    private void setupInputFields() {
        // Full name input
        etFullName.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                validateFullName();
            }
        });
        
        // Email input
        etEmail.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                validateEmail();
            }
        });
        
        // Phone input
        etPhone.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                validatePhone();
            }
        });
        
        // Password input
        etPassword.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                validatePassword();
            }
        });
        
        // Confirm password input
        etConfirmPassword.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                validateConfirmPassword();
            }
        });
    }
    
    /**
     * Setup date picker for date of birth
     */
    private void setupDatePicker() {
        etDateOfBirth.setOnClickListener(v -> {
            // TODO: Implement date picker dialog
            Toast.makeText(getContext(), "Date picker sẽ được implement sau", Toast.LENGTH_SHORT).show();
        });
    }
    
    /**
     * Setup Google register button
     */
    private void setupGoogleRegisterButton() {
        btnGoogleRegister.setOnClickListener(v -> {
            // TODO: Implement Google Sign-In
            Toast.makeText(getContext(), "Google Register - Coming Soon", Toast.LENGTH_SHORT).show();
        });
    }
    
    /**
     * Setup click listeners for buttons
     */
    private void setupClickListeners() {
        // Register button
        btnRegister.setOnClickListener(v -> {
            if (validateInputs()) {
                performRegister();
            }
        });
        
        // Login link
        tvLoginLink.setOnClickListener(v -> {
            // Navigate to LoginFragment
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).loadFragment(new LoginFragment());
            }
        });
        
        // Terms link
        tvTermsLink.setOnClickListener(v -> {
            // TODO: Show terms and conditions
            Toast.makeText(getContext(), "Điều khoản sử dụng - Coming Soon", Toast.LENGTH_SHORT).show();
        });
    }
    
    /**
     * Observe ViewModel LiveData
     */
    private void observeViewModel() {
        // Observe register result
        registerViewModel.getRegisterResult().observe(getViewLifecycleOwner(), result -> {
            if (result != null) {
                if (result.isSuccess()) {
                    // Register successful
                    Toast.makeText(getContext(), "Đăng ký thành công! Vui lòng kiểm tra email để xác thực tài khoản.", Toast.LENGTH_LONG).show();
                    // Navigate back to login
                    if (getActivity() instanceof MainActivity) {
                        ((MainActivity) getActivity()).loadFragment(new LoginFragment());
                    }
                } else {
                    // Register failed
                    String errorMessage = result.getMessage();
                    if (result.getErrors() != null && result.getErrors().length > 0) {
                        errorMessage = result.getErrors()[0];
                    }
                    Toast.makeText(getContext(), errorMessage, Toast.LENGTH_LONG).show();
                }
            }
        });
        
        // Observe loading state
        registerViewModel.getIsLoading().observe(getViewLifecycleOwner(), isLoading -> {
            progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
            btnRegister.setEnabled(!isLoading);
        });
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
        
        // Validate date of birth
        if (!validateDateOfBirth()) {
            isValid = false;
        }
        
        // Validate gender
        if (!validateGender()) {
            isValid = false;
        }
        
        // Validate terms
        if (!validateTerms()) {
            isValid = false;
        }
        
        return isValid;
    }
    
    /**
     * Validate full name input
     * @return true if valid
     */
    private boolean validateFullName() {
        String fullName = etFullName.getText().toString().trim();
        TextInputLayout inputLayout = getView().findViewById(R.id.til_full_name);
        
        if (TextUtils.isEmpty(fullName)) {
            inputLayout.setError("Họ tên không được để trống");
            return false;
        }
        
        if (fullName.length() < 2) {
            inputLayout.setError("Họ tên phải có ít nhất 2 ký tự");
            return false;
        }
        
        inputLayout.setError(null);
        return true;
    }
    
    /**
     * Validate email input
     * @return true if valid
     */
    private boolean validateEmail() {
        String email = etEmail.getText().toString().trim();
        TextInputLayout inputLayout = getView().findViewById(R.id.til_email);
        
        if (TextUtils.isEmpty(email)) {
            inputLayout.setError("Email không được để trống");
            return false;
        }
        
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            inputLayout.setError("Email không đúng định dạng");
            return false;
        }
        
        inputLayout.setError(null);
        return true;
    }
    
    /**
     * Validate phone input
     * @return true if valid
     */
    private boolean validatePhone() {
        String phone = etPhone.getText().toString().trim();
        TextInputLayout inputLayout = getView().findViewById(R.id.til_phone);
        
        if (TextUtils.isEmpty(phone)) {
            inputLayout.setError("Số điện thoại không được để trống");
            return false;
        }
        
        if (!phone.matches("^0\\d{9}$")) {
            inputLayout.setError("Số điện thoại phải bắt đầu bằng 0 và có đúng 10 số");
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
        
        if (password.length() < 8) {
            inputLayout.setError("Mật khẩu phải có ít nhất 8 ký tự");
            return false;
        }
        
        if (!password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$")) {
            inputLayout.setError("Mật khẩu phải có chữ hoa, chữ thường, số và ký tự đặc biệt");
            return false;
        }
        
        inputLayout.setError(null);
        return true;
    }
    
    /**
     * Validate confirm password input
     * @return true if valid
     */
    private boolean validateConfirmPassword() {
        String password = etPassword.getText().toString();
        String confirmPassword = etConfirmPassword.getText().toString();
        TextInputLayout inputLayout = getView().findViewById(R.id.til_confirm_password);
        
        if (TextUtils.isEmpty(confirmPassword)) {
            inputLayout.setError("Xác nhận mật khẩu không được để trống");
            return false;
        }
        
        if (!password.equals(confirmPassword)) {
            inputLayout.setError("Xác nhận mật khẩu không khớp");
            return false;
        }
        
        inputLayout.setError(null);
        return true;
    }
    
    /**
     * Validate date of birth input
     * @return true if valid
     */
    private boolean validateDateOfBirth() {
        String dateOfBirth = etDateOfBirth.getText().toString().trim();
        TextInputLayout inputLayout = getView().findViewById(R.id.til_date_of_birth);
        
        if (TextUtils.isEmpty(dateOfBirth)) {
            inputLayout.setError("Ngày sinh không được để trống");
            return false;
        }
        
        // TODO: Add more date validation
        
        inputLayout.setError(null);
        return true;
    }
    
    /**
     * Validate gender selection
     * @return true if valid
     */
    private boolean validateGender() {
        if (rgGender.getCheckedRadioButtonId() == -1) {
            Toast.makeText(getContext(), "Vui lòng chọn giới tính", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }
    
    /**
     * Validate terms and conditions
     * @return true if valid
     */
    private boolean validateTerms() {
        if (!cbTerms.isChecked()) {
            Toast.makeText(getContext(), "Vui lòng đồng ý với điều khoản sử dụng", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }
    
    /**
     * Perform register with current input values
     */
    private void performRegister() {
        String fullName = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();
        String confirmPassword = etConfirmPassword.getText().toString();
        String phone = etPhone.getText().toString().trim();
        String dateOfBirth = etDateOfBirth.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        
        // Get gender
        String gender = "MALE"; // Default
        if (rbFemale.isChecked()) {
            gender = "FEMALE";
        }
        
        // Call ViewModel register method
        registerViewModel.register(fullName, email, password, confirmPassword, phone, dateOfBirth, gender, address);
    }
    
    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }
}