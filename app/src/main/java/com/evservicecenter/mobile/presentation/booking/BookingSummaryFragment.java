package com.evservicecenter.mobile.presentation.booking;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.evservicecenter.mobile.R;

import java.util.UUID;

/**
 * Booking Summary Fragment - Step 5 of booking flow
 * Clean Architecture - Presentation Layer
 */
public class BookingSummaryFragment extends Fragment {
    
    // UI Components
    private TextView tvServiceName, tvServicePrice, tvVehicleInfo, tvCenterInfo, tvDateTime;
    private EditText etPromoCode;
    private Button btnApplyPromo, btnConfirmBooking, btnEditBooking;
    private LinearLayout layoutPromoSection;
    
    // Booking data
    private String serviceName, servicePrice, vehicleInfo, centerInfo, selectedDate, selectedTime;
    private String serviceIcon, vehicleId, centerId;
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_booking_summary_final, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        try {
            initViews(view);
            getBookingData();
            displayBookingSummary();
            setupClickListeners();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi khởi tạo Booking Summary: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Initialize UI components
     */
    private void initViews(View view) {
        tvServiceName = view.findViewById(R.id.tv_service_name);
        tvServicePrice = view.findViewById(R.id.tv_service_price);
        tvVehicleInfo = view.findViewById(R.id.tv_vehicle_info);
        tvCenterInfo = view.findViewById(R.id.tv_center_info);
        tvDateTime = view.findViewById(R.id.tv_date_time);
        etPromoCode = view.findViewById(R.id.et_promo_code);
        btnApplyPromo = view.findViewById(R.id.btn_apply_promo);
        btnConfirmBooking = view.findViewById(R.id.btn_confirm_booking);
        btnEditBooking = view.findViewById(R.id.btn_edit_booking);
        layoutPromoSection = view.findViewById(R.id.layout_promo_section);
    }
    
    /**
     * Get booking data from previous steps
     */
    private void getBookingData() {
        Bundle args = getArguments();
        if (args != null) {
            serviceName = args.getString("serviceName", "");
            servicePrice = args.getString("servicePrice", "");
            serviceIcon = args.getString("serviceIcon", "");
            vehicleId = args.getString("vehicleId", "");
            vehicleInfo = args.getString("vehicleInfo", "");
            centerId = args.getString("centerId", "");
            centerInfo = args.getString("centerInfo", "");
            selectedDate = args.getString("selectedDate", "");
            selectedTime = args.getString("selectedTime", "");
        }
    }
    
    /**
     * Display booking summary
     */
    private void displayBookingSummary() {
        if (tvServiceName != null) tvServiceName.setText("Dịch vụ: " + serviceName);
        if (tvServicePrice != null) tvServicePrice.setText("Giá: " + servicePrice);
        if (tvVehicleInfo != null) tvVehicleInfo.setText("Xe: " + vehicleInfo);
        if (tvCenterInfo != null) tvCenterInfo.setText("Trung tâm: " + centerInfo);
        if (tvDateTime != null) tvDateTime.setText("Thời gian: " + selectedDate + " " + selectedTime);
    }
    
    /**
     * Setup click listeners
     */
    private void setupClickListeners() {
        if (btnApplyPromo != null) {
            btnApplyPromo.setOnClickListener(v -> {
                try {
                    applyPromoCode();
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi áp dụng mã khuyến mãi: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
        
        if (btnConfirmBooking != null) {
            btnConfirmBooking.setOnClickListener(v -> {
                try {
                    confirmBooking();
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi xác nhận đặt lịch: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
        
        if (btnEditBooking != null) {
            btnEditBooking.setOnClickListener(v -> {
                try {
                    editBooking();
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi chỉnh sửa: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
    }
    
    /**
     * Apply promo code
     */
    private void applyPromoCode() {
        try {
            String promoCode = etPromoCode.getText().toString().trim();
            
            if (promoCode.isEmpty()) {
                Toast.makeText(getContext(), "Vui lòng nhập mã khuyến mãi", Toast.LENGTH_SHORT).show();
                return;
            }
            
            // Simulate promo code validation
            if (promoCode.equals("WELCOME10")) {
                Toast.makeText(getContext(), "Mã khuyến mãi hợp lệ! Giảm 10%", Toast.LENGTH_SHORT).show();
                // TODO: Apply discount to price
            } else if (promoCode.equals("SAVE20")) {
                Toast.makeText(getContext(), "Mã khuyến mãi hợp lệ! Giảm 20%", Toast.LENGTH_SHORT).show();
                // TODO: Apply discount to price
            } else {
                Toast.makeText(getContext(), "Mã khuyến mãi không hợp lệ", Toast.LENGTH_SHORT).show();
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi áp dụng mã khuyến mãi: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Confirm booking
     */
    private void confirmBooking() {
        try {
            // Generate booking ID
            String bookingId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            
            // Show success message
            Toast.makeText(getContext(), 
                "Đặt lịch thành công!\nMã đặt lịch: " + bookingId + 
                "\nVui lòng đến đúng giờ hẹn", 
                Toast.LENGTH_LONG).show();
            
            // Navigate back to HomeFragment
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new com.evservicecenter.mobile.presentation.home.fragments.HomeFragment())
                    .commit();
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi xác nhận đặt lịch: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Edit booking
     */
    private void editBooking() {
        try {
            // Navigate back to first step
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new ServiceSelectionFragment())
                    .commit();
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi chỉnh sửa: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
