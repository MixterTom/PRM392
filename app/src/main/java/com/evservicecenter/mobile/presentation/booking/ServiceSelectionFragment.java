package com.evservicecenter.mobile.presentation.booking;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.evservicecenter.mobile.R;

/**
 * Service Selection Fragment - Step 1 of booking flow
 * Clean Architecture - Presentation Layer
 */
public class ServiceSelectionFragment extends Fragment {
    
    // UI Components
    private LinearLayout layoutServicesList;
    private Button btnNext;
    private TextView tvSelectedService;
    
    // Selected service data
    private String selectedServiceName = "";
    private String selectedServicePrice = "";
    private int selectedServiceIcon = 0;
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_service_selection, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        try {
            initViews(view);
            setupServicesList();
            setupClickListeners();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi khởi tạo Service Selection: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Initialize UI components
     */
    private void initViews(View view) {
        layoutServicesList = view.findViewById(R.id.layout_services_list);
        btnNext = view.findViewById(R.id.btn_next);
        tvSelectedService = view.findViewById(R.id.tv_selected_service);
    }
    
    /**
     * Setup services list
     */
    private void setupServicesList() {
        if (layoutServicesList == null) return;
        
        // Clear existing views
        layoutServicesList.removeAllViews();
        
        // Service 1: Bảo dưỡng định kỳ
        addServiceCard(
            "Bảo dưỡng định kỳ",
            "Kiểm tra và bảo dưỡng toàn diện xe điện",
            "500,000 VNĐ",
            R.drawable.ic_maintenance,
            "6 tháng/lần"
        );
        
        // Service 2: Sửa chữa
        addServiceCard(
            "Sửa chữa",
            "Sửa chữa các lỗi kỹ thuật và thay thế phụ tùng",
            "Tùy theo mức độ",
            R.drawable.ic_repair,
            "Theo yêu cầu"
        );
        
        // Service 3: Thay thế phụ tùng
        addServiceCard(
            "Thay thế phụ tùng",
            "Thay thế pin, motor, phụ tùng chính hãng",
            "Tùy theo loại",
            R.drawable.ic_parts,
            "Có sẵn"
        );
        
        // Service 4: Kiểm tra an toàn
        addServiceCard(
            "Kiểm tra an toàn",
            "Kiểm tra hệ thống an toàn và phanh",
            "200,000 VNĐ",
            R.drawable.ic_safety,
            "3 tháng/lần"
        );
        
        // Service 5: Nạp điện
        addServiceCard(
            "Nạp điện",
            "Sạc pin và kiểm tra hệ thống điện",
            "50,000 VNĐ",
            R.drawable.ic_charging,
            "Hàng ngày"
        );
    }
    
    /**
     * Add service card to list
     */
    private void addServiceCard(String title, String description, String price, int iconRes, String frequency) {
        try {
            // Create service card layout
            LinearLayout serviceCard = new LinearLayout(getContext());
            serviceCard.setOrientation(LinearLayout.HORIZONTAL);
            serviceCard.setPadding(16, 16, 16, 16);
            serviceCard.setBackgroundResource(R.drawable.service_card_background);
            serviceCard.setClickable(true);
            serviceCard.setFocusable(true);
            
            // Set layout parameters
            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );
            cardParams.setMargins(0, 0, 0, 16);
            serviceCard.setLayoutParams(cardParams);
            
            // Service icon
            ImageView serviceIcon = new ImageView(getContext());
            serviceIcon.setImageResource(iconRes);
            serviceIcon.setLayoutParams(new LinearLayout.LayoutParams(80, 80));
            serviceIcon.setPadding(0, 0, 16, 0);
            
            // Service info layout
            LinearLayout serviceInfo = new LinearLayout(getContext());
            serviceInfo.setOrientation(LinearLayout.VERTICAL);
            LinearLayout.LayoutParams infoParams = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f
            );
            serviceInfo.setLayoutParams(infoParams);
            
            // Service title
            TextView serviceTitle = new TextView(getContext());
            serviceTitle.setText(title);
            serviceTitle.setTextSize(18);
            serviceTitle.setTextColor(getResources().getColor(R.color.on_surface));
            serviceTitle.setTypeface(null, android.graphics.Typeface.BOLD);
            
            // Service description
            TextView serviceDesc = new TextView(getContext());
            serviceDesc.setText(description);
            serviceDesc.setTextSize(14);
            serviceDesc.setTextColor(getResources().getColor(R.color.on_surface_variant));
            serviceDesc.setPadding(0, 4, 0, 4);
            
            // Service price
            TextView servicePrice = new TextView(getContext());
            servicePrice.setText(price);
            servicePrice.setTextSize(16);
            servicePrice.setTextColor(getResources().getColor(R.color.primary));
            servicePrice.setTypeface(null, android.graphics.Typeface.BOLD);
            servicePrice.setPadding(0, 4, 0, 0);
            
            // Service frequency
            TextView serviceFreq = new TextView(getContext());
            serviceFreq.setText("Tần suất: " + frequency);
            serviceFreq.setTextSize(12);
            serviceFreq.setTextColor(getResources().getColor(R.color.on_surface_variant));
            serviceFreq.setPadding(0, 2, 0, 0);
            
            // Add views to service info
            serviceInfo.addView(serviceTitle);
            serviceInfo.addView(serviceDesc);
            serviceInfo.addView(servicePrice);
            serviceInfo.addView(serviceFreq);
            
            // Add views to service card
            serviceCard.addView(serviceIcon);
            serviceCard.addView(serviceInfo);
            
            // Set click listener for service card
            serviceCard.setOnClickListener(v -> {
                try {
                    selectService(title, price, iconRes);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            
            // Add service card to list
            layoutServicesList.addView(serviceCard);
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi tạo service card: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
    
    /**
     * Select service
     */
    private void selectService(String serviceName, String servicePrice, int serviceIcon) {
        try {
            selectedServiceName = serviceName;
            selectedServicePrice = servicePrice;
            selectedServiceIcon = serviceIcon;
            
            // Update selected service display
            if (tvSelectedService != null) {
                tvSelectedService.setText("Đã chọn: " + serviceName + " - " + servicePrice);
                tvSelectedService.setVisibility(View.VISIBLE);
            }
            
            // Enable next button
            if (btnNext != null) {
                btnNext.setEnabled(true);
                btnNext.setBackgroundResource(R.drawable.button_primary);
            }
            
            Toast.makeText(getContext(), "Đã chọn: " + serviceName, Toast.LENGTH_SHORT).show();
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi chọn dịch vụ: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Setup click listeners
     */
    private void setupClickListeners() {
        if (btnNext != null) {
            btnNext.setOnClickListener(v -> {
                try {
                    if (selectedServiceName.isEmpty()) {
                        Toast.makeText(getContext(), "Vui lòng chọn một dịch vụ", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    // Navigate to VehicleSelectionFragment
                    navigateToVehicleSelection();
                    
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
    }
    
    /**
     * Navigate to vehicle selection
     */
    private void navigateToVehicleSelection() {
        try {
            VehicleSelectionFragment vehicleFragment = new VehicleSelectionFragment();
            
            // Pass selected service data
            Bundle args = new Bundle();
            args.putString("serviceName", selectedServiceName);
            args.putString("servicePrice", selectedServicePrice);
            args.putInt("serviceIcon", selectedServiceIcon);
            vehicleFragment.setArguments(args);
            
            // Replace current fragment
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, vehicleFragment)
                    .addToBackStack(null)
                    .commit();
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi chuyển màn hình: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
