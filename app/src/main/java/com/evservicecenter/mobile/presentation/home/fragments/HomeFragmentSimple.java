package com.evservicecenter.mobile.presentation.home.fragments;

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

/**
 * Home Fragment Simple - Simplified version to prevent UI freeze
 * Clean Architecture - Presentation Layer
 */
public class HomeFragmentSimple extends Fragment {
    
    // UI Components
    private TextView tvHomeUserName, tvHomeUserEmail;
    private TextView tvVehicleName;
    private TextView tvServiceCenterName;
    private Button btnAddVehicle, btnViewCenters, btnAddPromo;
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home_simple, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        try {
            initViews(view);
            setupUI();
            setupClickListeners();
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
            tvHomeUserName = view.findViewById(R.id.tv_home_user_name);
            tvHomeUserEmail = view.findViewById(R.id.tv_home_user_email);
            tvVehicleName = view.findViewById(R.id.tv_vehicle_name);
            tvServiceCenterName = view.findViewById(R.id.tv_service_center_name);
            btnAddVehicle = view.findViewById(R.id.btn_add_vehicle);
            btnViewCenters = view.findViewById(R.id.btn_view_centers);
            btnAddPromo = view.findViewById(R.id.btn_add_promo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Setup UI components
     */
    private void setupUI() {
        try {
            // Set default values
            if (tvHomeUserName != null) {
                tvHomeUserName.setText("Nguyễn Văn Tiến");
            }
            if (tvHomeUserEmail != null) {
                tvHomeUserEmail.setText("nguyenvantien0578@gmail.com");
            }
            if (tvVehicleName != null) {
                tvVehicleName.setText("Tesla Model 3 (2023)");
            }
            if (tvServiceCenterName != null) {
                tvServiceCenterName.setText("EV Service Center HCM");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Setup click listeners
     */
    private void setupClickListeners() {
        try {
            // Add Vehicle button
            if (btnAddVehicle != null) {
                btnAddVehicle.setOnClickListener(v -> {
                    try {
                        Toast.makeText(getContext(), "Thêm phương tiện - Coming Soon", Toast.LENGTH_SHORT).show();
                    } catch (Exception e) {
                        e.printStackTrace();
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
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
