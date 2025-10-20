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
 * Booking Summary Fragment - Show booking confirmation
 * Clean Architecture - Presentation Layer
 */
public class BookingSummaryFragment extends Fragment {
    
    // UI Components
    private TextView tvServiceType, tvServiceCenter, tvTechnician;
    private TextView tvDate, tvTime, tvVehicleInfo, tvDescription;
    private Button btnConfirmBooking, btnEditBooking;
    
    // Booking data
    private String serviceType, serviceCenter, technician, date, time, vehicleInfo, description;
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_booking_summary, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        try {
            initViews(view);
            loadBookingData();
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
        tvServiceType = view.findViewById(R.id.tv_service_type);
        tvServiceCenter = view.findViewById(R.id.tv_service_center);
        tvTechnician = view.findViewById(R.id.tv_technician);
        tvDate = view.findViewById(R.id.tv_date);
        tvTime = view.findViewById(R.id.tv_time);
        tvVehicleInfo = view.findViewById(R.id.tv_vehicle_info);
        tvDescription = view.findViewById(R.id.tv_description);
        btnConfirmBooking = view.findViewById(R.id.btn_confirm_booking);
        btnEditBooking = view.findViewById(R.id.btn_edit_booking);
    }
    
    /**
     * Load booking data from arguments
     */
    private void loadBookingData() {
        Bundle args = getArguments();
        if (args != null) {
            serviceType = args.getString("serviceType", "");
            serviceCenter = args.getString("serviceCenter", "");
            technician = args.getString("technician", "");
            date = args.getString("date", "");
            time = args.getString("time", "");
            vehicleInfo = args.getString("vehicleInfo", "");
            description = args.getString("description", "");
            
            // Display data
            if (tvServiceType != null) tvServiceType.setText(serviceType);
            if (tvServiceCenter != null) tvServiceCenter.setText(serviceCenter);
            if (tvTechnician != null) tvTechnician.setText(technician);
            if (tvDate != null) tvDate.setText(date);
            if (tvTime != null) tvTime.setText(time);
            if (tvVehicleInfo != null) tvVehicleInfo.setText(vehicleInfo);
            if (tvDescription != null) tvDescription.setText(description);
        }
    }
    
    /**
     * Setup click listeners
     */
    private void setupClickListeners() {
        // Confirm Booking button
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
        
        // Edit Booking button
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
     * Confirm booking
     */
    private void confirmBooking() {
        try {
            // TODO: Call booking API
            // BookingRepository bookingRepository = new BookingRepositoryImpl();
            // bookingRepository.createBooking(bookingRequest);
            
            String confirmationMessage = String.format(
                "Đặt lịch thành công!\n\n" +
                "Mã đặt lịch: #BK%06d\n" +
                "Loại dịch vụ: %s\n" +
                "Trung tâm: %s\n" +
                "Kỹ thuật viên: %s\n" +
                "Ngày: %s\n" +
                "Giờ: %s\n\n" +
                "Chúng tôi sẽ gửi thông báo xác nhận qua email và SMS.",
                (int)(Math.random() * 1000000), serviceType, serviceCenter, technician, date, time
            );
            
            Toast.makeText(getContext(), confirmationMessage, Toast.LENGTH_LONG).show();
            
            // Navigate back to home
            if (getActivity() != null) {
                getActivity().onBackPressed();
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
            // Navigate back to booking form
            if (getActivity() != null) {
                getActivity().onBackPressed();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi chỉnh sửa: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
