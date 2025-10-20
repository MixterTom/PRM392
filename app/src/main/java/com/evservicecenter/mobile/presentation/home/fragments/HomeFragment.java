package com.evservicecenter.mobile.presentation.home.fragments;

import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.evservicecenter.mobile.R;
import com.evservicecenter.mobile.data.repository.AuthRepositoryImpl;
import com.evservicecenter.mobile.domain.entities.ApiResponse;
import com.evservicecenter.mobile.domain.entities.User;

/**
 * Home Fragment - Main dashboard
 * Clean Architecture - Presentation Layer
 */
public class HomeFragment extends Fragment {
    
    // UI Components
    private TextView tvHomeUserName, tvHomeUserEmail;
    private TextView tvVehicleName, tvVehicleType, tvVehicleYear;
    private TextView tvServiceCenterName, tvServiceCenterAddress, tvServiceCenterStatus;
    private LinearLayout layoutPromoList;
    private Button btnAddVehicle, btnViewCenters, btnAddPromo;
    private ProgressBar progressBarAccount, progressBarVehicle, progressBarServiceCenter, progressBarPromo;
    private ImageView btnMenu;
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        try {
            // Add delay to prevent UI freeze
            view.post(() -> {
                try {
                    initViews(view);
                    setupUI();
                    setupClickListeners();
                    loadAccountInfo();
                    loadVehicleInfo();
                    loadServiceCenterInfo();
                    loadPromoCodes();
                } catch (Exception e) {
                    e.printStackTrace();
                    if (getContext() != null) {
                        Toast.makeText(getContext(), "Lỗi khởi tạo Home: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            if (getContext() != null) {
                Toast.makeText(getContext(), "Lỗi khởi tạo Home: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        }
    }
    
    /**
     * Initialize UI components
     */
    private void initViews(View view) {
        try {
            // Account info
            tvHomeUserName = view.findViewById(R.id.tv_home_user_name);
            tvHomeUserEmail = view.findViewById(R.id.tv_home_user_email);
            progressBarAccount = view.findViewById(R.id.progress_bar_account);
            
            // Vehicle info
            tvVehicleName = view.findViewById(R.id.tv_vehicle_name);
            tvVehicleType = view.findViewById(R.id.tv_vehicle_type);
            tvVehicleYear = view.findViewById(R.id.tv_vehicle_year);
            btnAddVehicle = view.findViewById(R.id.btn_add_vehicle);
            progressBarVehicle = view.findViewById(R.id.progress_bar_vehicle);
            
            // Service center info
            tvServiceCenterName = view.findViewById(R.id.tv_service_center_name);
            tvServiceCenterAddress = view.findViewById(R.id.tv_service_center_address);
            tvServiceCenterStatus = view.findViewById(R.id.tv_service_center_status);
            btnViewCenters = view.findViewById(R.id.btn_view_centers);
            progressBarServiceCenter = view.findViewById(R.id.progress_bar_service_center);
            
            // Promo codes
            layoutPromoList = view.findViewById(R.id.layout_promo_list);
            btnAddPromo = view.findViewById(R.id.btn_add_promo);
            progressBarPromo = view.findViewById(R.id.progress_bar_promo);
            
            // Menu button
            btnMenu = view.findViewById(R.id.btn_menu);
        } catch (Exception e) {
            e.printStackTrace();
            if (getContext() != null) {
                Toast.makeText(getContext(), "Lỗi khởi tạo views: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        }
    }
    
    /**
     * Setup UI components
     */
    private void setupUI() {
        // Initial setup
        Toast.makeText(getContext(), "Chào mừng đến với EV Service Center!", Toast.LENGTH_SHORT).show();
    }
    
    /**
     * Setup click listeners
     */
    private void setupClickListeners() {
        // Add Vehicle button
        if (btnAddVehicle != null) {
            btnAddVehicle.setOnClickListener(v -> {
                try {
                    Toast.makeText(getContext(), "Thêm phương tiện - Coming Soon", Toast.LENGTH_SHORT).show();
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
        
        // View Centers button
        if (btnViewCenters != null) {
            btnViewCenters.setOnClickListener(v -> {
                try {
                    Toast.makeText(getContext(), "Xem tất cả trung tâm - Coming Soon", Toast.LENGTH_SHORT).show();
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
        
        // Add Promo button
        if (btnAddPromo != null) {
            btnAddPromo.setOnClickListener(v -> {
                try {
                    Toast.makeText(getContext(), "Thêm mã khuyến mãi - Coming Soon", Toast.LENGTH_SHORT).show();
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
        
        // Menu button
        if (btnMenu != null) {
            btnMenu.setOnClickListener(v -> {
                try {
                    // Show sidebar
                    if (getActivity() instanceof com.evservicecenter.mobile.presentation.home.HomeActivity) {
                        ((com.evservicecenter.mobile.presentation.home.HomeActivity) getActivity()).showSidebar();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
    }
    
    /**
     * Load account information
     */
    private void loadAccountInfo() {
        if (progressBarAccount != null) {
            progressBarAccount.setVisibility(View.VISIBLE);
        }
        new LoadAccountInfoTask().execute();
    }
    
    /**
     * Load vehicle information
     */
    private void loadVehicleInfo() {
        if (progressBarVehicle != null) {
            progressBarVehicle.setVisibility(View.VISIBLE);
        }
        new LoadVehicleInfoTask().execute();
    }
    
    /**
     * Load service center information
     */
    private void loadServiceCenterInfo() {
        if (progressBarServiceCenter != null) {
            progressBarServiceCenter.setVisibility(View.VISIBLE);
        }
        new LoadServiceCenterInfoTask().execute();
    }
    
    /**
     * Load promo codes
     */
    private void loadPromoCodes() {
        if (progressBarPromo != null) {
            progressBarPromo.setVisibility(View.VISIBLE);
        }
        new LoadPromoCodesTask().execute();
    }
    
    /**
     * Load Account Info AsyncTask
     */
    private class LoadAccountInfoTask extends AsyncTask<Void, Void, ApiResponse<User>> {
        @Override
        protected ApiResponse<User> doInBackground(Void... params) {
            try {
                AuthRepositoryImpl authRepository = new AuthRepositoryImpl(getContext());
                return authRepository.getProfile();
            } catch (Exception e) {
                ApiResponse<User> errorResponse = new ApiResponse<>();
                errorResponse.setSuccess(false);
                errorResponse.setMessage("Load account info error: " + e.getMessage());
                return errorResponse;
            }
        }

        @Override
        protected void onPostExecute(ApiResponse<User> result) {
            if (progressBarAccount != null) {
                progressBarAccount.setVisibility(View.GONE);
            }
            
            if (result != null && result.isSuccess() && result.getData() != null) {
                User user = result.getData();
                if (tvHomeUserName != null) {
                    tvHomeUserName.setText(user.getFullName() != null ? user.getFullName() : "Nguyễn Văn Tiến");
                }
                if (tvHomeUserEmail != null) {
                    tvHomeUserEmail.setText(user.getEmail() != null ? user.getEmail() : "nguyenvantien0578@gmail.com");
                }
                Toast.makeText(getContext(), "Đã tải thông tin tài khoản!", Toast.LENGTH_SHORT).show();
            } else {
                String errorMessage = result != null ? result.getMessage() : "Không thể tải thông tin tài khoản";
                Toast.makeText(getContext(), errorMessage, Toast.LENGTH_SHORT).show();
            }
        }
    }
    
    /**
     * Load Vehicle Info AsyncTask
     */
    private class LoadVehicleInfoTask extends AsyncTask<Void, Void, Boolean> {
        @Override
        protected Boolean doInBackground(Void... params) {
            try {
                // Simulate API call
                Thread.sleep(1000);
                return true;
            } catch (Exception e) {
                return false;
            }
        }

        @Override
        protected void onPostExecute(Boolean success) {
            if (progressBarVehicle != null) {
                progressBarVehicle.setVisibility(View.GONE);
            }
            
            if (success) {
                // Set mock vehicle data
                if (tvVehicleName != null) {
                    tvVehicleName.setText("Tesla Model 3");
                }
                if (tvVehicleType != null) {
                    tvVehicleType.setText("Xe điện");
                }
                if (tvVehicleYear != null) {
                    tvVehicleYear.setText("Năm: 2023");
                }
                Toast.makeText(getContext(), "Đã tải thông tin phương tiện!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Không thể tải thông tin phương tiện", Toast.LENGTH_SHORT).show();
            }
        }
    }
    
    /**
     * Load Service Center Info AsyncTask
     */
    private class LoadServiceCenterInfoTask extends AsyncTask<Void, Void, Boolean> {
        @Override
        protected Boolean doInBackground(Void... params) {
            try {
                // Simulate API call
                Thread.sleep(1200);
                return true;
            } catch (Exception e) {
                return false;
            }
        }

        @Override
        protected void onPostExecute(Boolean success) {
            if (progressBarServiceCenter != null) {
                progressBarServiceCenter.setVisibility(View.GONE);
            }
            
            if (success) {
                // Set mock service center data
                if (tvServiceCenterName != null) {
                    tvServiceCenterName.setText("EV Service Center HCM");
                }
                if (tvServiceCenterAddress != null) {
                    tvServiceCenterAddress.setText("123 Nguyễn Huệ, Q1, TP.HCM");
                }
                if (tvServiceCenterStatus != null) {
                    tvServiceCenterStatus.setText("Đang hoạt động");
                }
                Toast.makeText(getContext(), "Đã tải thông tin trung tâm dịch vụ!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Không thể tải thông tin trung tâm dịch vụ", Toast.LENGTH_SHORT).show();
            }
        }
    }
    
    /**
     * Load Promo Codes AsyncTask
     */
    private class LoadPromoCodesTask extends AsyncTask<Void, Void, Boolean> {
        @Override
        protected Boolean doInBackground(Void... params) {
            try {
                // Simulate API call
                Thread.sleep(1500);
                return true;
            } catch (Exception e) {
                return false;
            }
        }

        @Override
        protected void onPostExecute(Boolean success) {
            if (progressBarPromo != null) {
                progressBarPromo.setVisibility(View.GONE);
            }
            
            if (success) {
                Toast.makeText(getContext(), "Đã tải mã khuyến mãi!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Không thể tải mã khuyến mãi", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
