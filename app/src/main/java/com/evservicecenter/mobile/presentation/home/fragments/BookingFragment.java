package com.evservicecenter.mobile.presentation.home.fragments;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.evservicecenter.mobile.R;
import com.evservicecenter.mobile.presentation.home.fragments.BookingSummaryFragment;

import java.util.Calendar;

/**
 * Booking Fragment - Book service appointments
 * Clean Architecture - Presentation Layer
 */
public class BookingFragment extends Fragment {
    
    // UI Components
    private Spinner spinnerServiceType, spinnerServiceCenter, spinnerTechnician;
    private EditText etVehicleInfo, etDescription;
    private TextView tvSelectedDate, tvSelectedTime;
    private Button btnSelectDate, btnSelectTime, btnBookAppointment;
    
    // Selected values
    private String selectedDate = "";
    private String selectedTime = "";
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_booking, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        try {
            initViews(view);
            setupSpinners();
            setupClickListeners();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi khởi tạo Booking: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Initialize UI components
     */
    private void initViews(View view) {
        spinnerServiceType = view.findViewById(R.id.spinner_service_type);
        spinnerServiceCenter = view.findViewById(R.id.spinner_service_center);
        spinnerTechnician = view.findViewById(R.id.spinner_technician);
        etVehicleInfo = view.findViewById(R.id.et_vehicle_info);
        etDescription = view.findViewById(R.id.et_description);
        tvSelectedDate = view.findViewById(R.id.tv_selected_date);
        tvSelectedTime = view.findViewById(R.id.tv_selected_time);
        btnSelectDate = view.findViewById(R.id.btn_select_date);
        btnSelectTime = view.findViewById(R.id.btn_select_time);
        btnBookAppointment = view.findViewById(R.id.btn_book_appointment);
    }
    
    /**
     * Setup spinners with data
     */
    private void setupSpinners() {
        // Service Type Spinner
        String[] serviceTypes = {"Bảo dưỡng định kỳ", "Sửa chữa", "Thay thế phụ tùng", "Kiểm tra an toàn", "Khác"};
        ArrayAdapter<String> serviceTypeAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, serviceTypes);
        serviceTypeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerServiceType.setAdapter(serviceTypeAdapter);
        
        // Service Center Spinner
        String[] serviceCenters = {"EV Service Center HCM", "EV Service Center HN", "EV Service Center DN"};
        ArrayAdapter<String> serviceCenterAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, serviceCenters);
        serviceCenterAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerServiceCenter.setAdapter(serviceCenterAdapter);
        
        // Technician Spinner
        String[] technicians = {"Nguyễn Văn A", "Trần Thị B", "Lê Văn C", "Phạm Thị D"};
        ArrayAdapter<String> technicianAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, technicians);
        technicianAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTechnician.setAdapter(technicianAdapter);
    }
    
    /**
     * Setup click listeners
     */
    private void setupClickListeners() {
        // Select Date button
        if (btnSelectDate != null) {
            btnSelectDate.setOnClickListener(v -> showDatePicker());
        }
        
        // Select Time button
        if (btnSelectTime != null) {
            btnSelectTime.setOnClickListener(v -> showTimePicker());
        }
        
        // Book Appointment button
        if (btnBookAppointment != null) {
            btnBookAppointment.setOnClickListener(v -> bookAppointment());
        }
    }
    
    /**
     * Show date picker dialog
     */
    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        
        DatePickerDialog datePickerDialog = new DatePickerDialog(getContext(),
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    selectedDate = String.format("%02d/%02d/%04d", selectedDay, selectedMonth + 1, selectedYear);
                    if (tvSelectedDate != null) {
                        tvSelectedDate.setText("Ngày: " + selectedDate);
                    }
                }, year, month, day);
        
        // Set minimum date to today
        datePickerDialog.getDatePicker().setMinDate(calendar.getTimeInMillis());
        
        datePickerDialog.show();
    }
    
    /**
     * Show time picker dialog
     */
    private void showTimePicker() {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);
        
        TimePickerDialog timePickerDialog = new TimePickerDialog(getContext(),
                (view, selectedHour, selectedMinute) -> {
                    selectedTime = String.format("%02d:%02d", selectedHour, selectedMinute);
                    if (tvSelectedTime != null) {
                        tvSelectedTime.setText("Giờ: " + selectedTime);
                    }
                }, hour, minute, true);
        
        timePickerDialog.show();
    }
    
    /**
     * Book appointment
     */
    private void bookAppointment() {
        try {
            // Validate inputs
            if (selectedDate.isEmpty()) {
                Toast.makeText(getContext(), "Vui lòng chọn ngày", Toast.LENGTH_SHORT).show();
                return;
            }
            
            if (selectedTime.isEmpty()) {
                Toast.makeText(getContext(), "Vui lòng chọn giờ", Toast.LENGTH_SHORT).show();
                return;
            }
            
            if (etVehicleInfo.getText().toString().trim().isEmpty()) {
                Toast.makeText(getContext(), "Vui lòng nhập thông tin xe", Toast.LENGTH_SHORT).show();
                return;
            }
            
            // Get selected values
            String serviceType = spinnerServiceType.getSelectedItem().toString();
            String serviceCenter = spinnerServiceCenter.getSelectedItem().toString();
            String technician = spinnerTechnician.getSelectedItem().toString();
            String vehicleInfo = etVehicleInfo.getText().toString().trim();
            String description = etDescription.getText().toString().trim();
            
            // Navigate to booking summary
            navigateToBookingSummary(serviceType, serviceCenter, technician, selectedDate, selectedTime, vehicleInfo, description);
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi đặt lịch: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Navigate to booking summary
     */
    private void navigateToBookingSummary(String serviceType, String serviceCenter, String technician, 
                                        String date, String time, String vehicleInfo, String description) {
        try {
            // Create booking summary fragment
            BookingSummaryFragment summaryFragment = new BookingSummaryFragment();
            
            // Pass data via bundle
            Bundle args = new Bundle();
            args.putString("serviceType", serviceType);
            args.putString("serviceCenter", serviceCenter);
            args.putString("technician", technician);
            args.putString("date", date);
            args.putString("time", time);
            args.putString("vehicleInfo", vehicleInfo);
            args.putString("description", description);
            summaryFragment.setArguments(args);
            
            // Navigate to summary
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, summaryFragment)
                    .addToBackStack(null)
                    .commit();
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi chuyển màn hình: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}