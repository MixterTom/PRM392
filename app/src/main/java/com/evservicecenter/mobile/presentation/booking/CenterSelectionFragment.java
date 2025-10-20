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
 * Center Selection Fragment - Step 3 of booking flow
 * Clean Architecture - Presentation Layer
 */
public class CenterSelectionFragment extends Fragment {
    
    // UI Components
    private LinearLayout layoutCentersList;
    private Button btnNext;
    private TextView tvSelectedCenter, tvServiceInfo, tvVehicleInfo;
    
    // Data from previous steps
    private String serviceName, servicePrice, vehicleId, vehicleInfo;
    private int serviceIcon;
    
    // Selected center data
    private String selectedCenterId = "";
    private String selectedCenterInfo = "";
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_center_selection, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        try {
            initViews(view);
            getDataFromPreviousStep();
            setupCentersList();
            setupClickListeners();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi khởi tạo Center Selection: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Initialize UI components
     */
    private void initViews(View view) {
        layoutCentersList = view.findViewById(R.id.layout_centers_list);
        btnNext = view.findViewById(R.id.btn_next);
        tvSelectedCenter = view.findViewById(R.id.tv_selected_center);
        tvServiceInfo = view.findViewById(R.id.tv_service_info);
        tvVehicleInfo = view.findViewById(R.id.tv_vehicle_info);
    }
    
    /**
     * Get data from previous step
     */
    private void getDataFromPreviousStep() {
        Bundle args = getArguments();
        if (args != null) {
            serviceName = args.getString("serviceName", "");
            servicePrice = args.getString("servicePrice", "");
            serviceIcon = args.getInt("serviceIcon", 0);
            vehicleId = args.getString("vehicleId", "");
            vehicleInfo = args.getString("vehicleInfo", "");
            
            // Display service and vehicle info
            if (tvServiceInfo != null) {
                tvServiceInfo.setText("Dịch vụ: " + serviceName + " - " + servicePrice);
            }
            if (tvVehicleInfo != null) {
                tvVehicleInfo.setText("Xe: " + vehicleInfo);
            }
        }
    }
    
    /**
     * Setup centers list
     */
    private void setupCentersList() {
        if (layoutCentersList == null) return;
        
        // Clear existing views
        layoutCentersList.removeAllViews();
        
        // Center 1: EV Service Center HCM
        addCenterCard(
            "CT001",
            "EV Service Center HCM",
            "123 Nguyễn Huệ, Q1, TP.HCM",
            "Mở cửa: 8:00 - 18:00",
            "Có sẵn",
            R.drawable.ic_location
        );
        
        // Center 2: EV Service Center Hà Nội
        addCenterCard(
            "CT002",
            "EV Service Center Hà Nội", 
            "456 Lê Lợi, Hoàn Kiếm, Hà Nội",
            "Mở cửa: 8:00 - 18:00",
            "Có sẵn",
            R.drawable.ic_location
        );
        
        // Center 3: EV Service Center Đà Nẵng
        addCenterCard(
            "CT003",
            "EV Service Center Đà Nẵng",
            "789 Lê Duẩn, Hải Châu, Đà Nẵng", 
            "Mở cửa: 8:00 - 18:00",
            "Bận",
            R.drawable.ic_location
        );
    }
    
    /**
     * Add center card to list
     */
    private void addCenterCard(String centerId, String name, String address, String hours, String status, int iconRes) {
        try {
            // Create center card layout
            LinearLayout centerCard = new LinearLayout(getContext());
            centerCard.setOrientation(LinearLayout.HORIZONTAL);
            centerCard.setPadding(16, 16, 16, 16);
            centerCard.setBackgroundResource(R.drawable.service_card_background);
            centerCard.setClickable(true);
            centerCard.setFocusable(true);
            
            // Set layout parameters
            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );
            cardParams.setMargins(0, 0, 0, 16);
            centerCard.setLayoutParams(cardParams);
            
            // Center icon
            ImageView centerIcon = new ImageView(getContext());
            centerIcon.setImageResource(iconRes);
            centerIcon.setLayoutParams(new LinearLayout.LayoutParams(80, 80));
            centerIcon.setPadding(0, 0, 16, 0);
            
            // Center info layout
            LinearLayout centerInfo = new LinearLayout(getContext());
            centerInfo.setOrientation(LinearLayout.VERTICAL);
            LinearLayout.LayoutParams infoParams = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f
            );
            centerInfo.setLayoutParams(infoParams);
            
            // Center name
            TextView centerName = new TextView(getContext());
            centerName.setText(name);
            centerName.setTextSize(18);
            centerName.setTextColor(getResources().getColor(R.color.on_surface));
            centerName.setTypeface(null, android.graphics.Typeface.BOLD);
            
            // Center address
            TextView centerAddress = new TextView(getContext());
            centerAddress.setText(address);
            centerAddress.setTextSize(14);
            centerAddress.setTextColor(getResources().getColor(R.color.on_surface_variant));
            centerAddress.setPadding(0, 4, 0, 4);
            
            // Center hours
            TextView centerHours = new TextView(getContext());
            centerHours.setText(hours);
            centerHours.setTextSize(14);
            centerHours.setTextColor(getResources().getColor(R.color.on_surface_variant));
            centerHours.setPadding(0, 2, 0, 4);
            
            // Center status
            TextView centerStatus = new TextView(getContext());
            centerStatus.setText("Trạng thái: " + status);
            centerStatus.setTextSize(14);
            if ("Có sẵn".equals(status)) {
                centerStatus.setTextColor(getResources().getColor(R.color.success));
            } else {
                centerStatus.setTextColor(getResources().getColor(R.color.error));
            }
            centerStatus.setTypeface(null, android.graphics.Typeface.BOLD);
            
            // Add views to center info
            centerInfo.addView(centerName);
            centerInfo.addView(centerAddress);
            centerInfo.addView(centerHours);
            centerInfo.addView(centerStatus);
            
            // Add views to center card
            centerCard.addView(centerIcon);
            centerCard.addView(centerInfo);
            
            // Set click listener for center card
            centerCard.setOnClickListener(v -> {
                try {
                    if ("Bận".equals(status)) {
                        Toast.makeText(getContext(), "Trung tâm này hiện đang bận, vui lòng chọn trung tâm khác", Toast.LENGTH_LONG).show();
                        return;
                    }
                    selectCenter(centerId, name + " - " + address);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            
            // Add center card to list
            layoutCentersList.addView(centerCard);
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi tạo center card: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
    
    /**
     * Select center
     */
    private void selectCenter(String centerId, String centerInfo) {
        try {
            selectedCenterId = centerId;
            selectedCenterInfo = centerInfo;
            
            // Update selected center display
            if (tvSelectedCenter != null) {
                tvSelectedCenter.setText("Đã chọn: " + centerInfo);
                tvSelectedCenter.setVisibility(View.VISIBLE);
            }
            
            // Enable next button
            if (btnNext != null) {
                btnNext.setEnabled(true);
                btnNext.setBackgroundResource(R.drawable.button_primary);
            }
            
            Toast.makeText(getContext(), "Đã chọn trung tâm: " + centerInfo, Toast.LENGTH_SHORT).show();
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi chọn trung tâm: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Setup click listeners
     */
    private void setupClickListeners() {
        if (btnNext != null) {
            btnNext.setOnClickListener(v -> {
                try {
                    if (selectedCenterId.isEmpty()) {
                        Toast.makeText(getContext(), "Vui lòng chọn một trung tâm", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    // Navigate to TimeSlotSelectionFragment
                    navigateToTimeSlotSelection();
                    
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
    }
    
    /**
     * Navigate to time slot selection
     */
    private void navigateToTimeSlotSelection() {
        try {
            TimeSlotSelectionFragment timeSlotFragment = new TimeSlotSelectionFragment();
            
            // Pass data from previous steps
            Bundle args = new Bundle();
            args.putString("serviceName", serviceName);
            args.putString("servicePrice", servicePrice);
            args.putInt("serviceIcon", serviceIcon);
            args.putString("vehicleId", vehicleId);
            args.putString("vehicleInfo", vehicleInfo);
            args.putString("centerId", selectedCenterId);
            args.putString("centerInfo", selectedCenterInfo);
            timeSlotFragment.setArguments(args);
            
            // Replace current fragment
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, timeSlotFragment)
                    .addToBackStack(null)
                    .commit();
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi chuyển màn hình: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
