package com.evservicecenter.mobile.presentation.booking;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.evservicecenter.mobile.R;

/**
 * Time Slot Selection Fragment - Step 4 of booking flow
 * Clean Architecture - Presentation Layer
 */
public class TimeSlotSelectionFragment extends Fragment {
    
    // UI Components
    private GridLayout gridTimeSlots;
    private Button btnNext;
    private TextView tvServiceInfo, tvVehicleInfo, tvCenterInfo;
    
    // Data from previous steps
    private String serviceName, servicePrice, vehicleId, vehicleInfo, centerId, centerInfo;
    private int serviceIcon;
    
    // Selected time slot data
    private String selectedDate = "";
    private String selectedTime = "";
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_time_slot_selection, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        try {
            initViews(view);
            getDataFromPreviousStep();
            setupTimeSlots();
            setupClickListeners();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi khởi tạo Time Slot Selection: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Initialize UI components
     */
    private void initViews(View view) {
        gridTimeSlots = view.findViewById(R.id.grid_time_slots);
        btnNext = view.findViewById(R.id.btn_next);
        tvServiceInfo = view.findViewById(R.id.tv_service_info);
        tvVehicleInfo = view.findViewById(R.id.tv_vehicle_info);
        tvCenterInfo = view.findViewById(R.id.tv_center_info);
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
            centerId = args.getString("centerId", "");
            centerInfo = args.getString("centerInfo", "");
            
            // Display info from previous steps
            if (tvServiceInfo != null) {
                tvServiceInfo.setText("Dịch vụ: " + serviceName + " - " + servicePrice);
            }
            if (tvVehicleInfo != null) {
                tvVehicleInfo.setText("Xe: " + vehicleInfo);
            }
            if (tvCenterInfo != null) {
                tvCenterInfo.setText("Trung tâm: " + centerInfo);
            }
        }
    }
    
    /**
     * Setup time slots
     */
    private void setupTimeSlots() {
        if (gridTimeSlots == null) return;
        
        // Clear existing views
        gridTimeSlots.removeAllViews();
        
        // Set grid properties
        gridTimeSlots.setColumnCount(3);
        gridTimeSlots.setRowCount(8);
        
        // Generate time slots for the next 7 days
        String[] days = {"Thứ 2", "Thứ 3", "Thứ 4", "Thứ 5", "Thứ 6", "Thứ 7", "CN"};
        String[] times = {"8:00", "9:00", "10:00", "11:00", "14:00", "15:00", "16:00", "17:00"};
        
        for (int day = 0; day < days.length; day++) {
            for (int time = 0; time < times.length; time++) {
                addTimeSlotCard(days[day], times[time], (day * 8) + time);
            }
        }
    }
    
    /**
     * Add time slot card to grid
     */
    private void addTimeSlotCard(String day, String time, int position) {
        try {
            // Create time slot button
            Button timeSlotButton = new Button(getContext());
            timeSlotButton.setText(day + "\n" + time);
            timeSlotButton.setTextSize(12);
            timeSlotButton.setPadding(8, 8, 8, 8);
            timeSlotButton.setBackgroundResource(R.drawable.time_slot_background);
            timeSlotButton.setTextColor(getResources().getColor(R.color.on_surface));
            
            // Set layout parameters
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = 0;
            params.height = GridLayout.LayoutParams.WRAP_CONTENT;
            params.columnSpec = GridLayout.spec(position % 3, 1f);
            params.rowSpec = GridLayout.spec(position / 3);
            params.setMargins(4, 4, 4, 4);
            timeSlotButton.setLayoutParams(params);
            
            // Set click listener
            timeSlotButton.setOnClickListener(v -> {
                try {
                    selectTimeSlot(day, time, timeSlotButton);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            
            // Add to grid
            gridTimeSlots.addView(timeSlotButton);
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi tạo time slot: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
    
    /**
     * Select time slot
     */
    private void selectTimeSlot(String day, String time, Button button) {
        try {
            selectedDate = day;
            selectedTime = time;
            
            // Reset all buttons
            for (int i = 0; i < gridTimeSlots.getChildCount(); i++) {
                View child = gridTimeSlots.getChildAt(i);
                if (child instanceof Button) {
                    child.setBackgroundResource(R.drawable.time_slot_background);
                    ((Button) child).setTextColor(getResources().getColor(R.color.on_surface));
                }
            }
            
            // Highlight selected button
            button.setBackgroundResource(R.drawable.time_slot_selected_background);
            button.setTextColor(getResources().getColor(R.color.on_primary));
            
            // Enable next button
            if (btnNext != null) {
                btnNext.setEnabled(true);
                btnNext.setBackgroundResource(R.drawable.button_primary);
            }
            
            Toast.makeText(getContext(), "Đã chọn: " + day + " " + time, Toast.LENGTH_SHORT).show();
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi chọn khung giờ: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Setup click listeners
     */
    private void setupClickListeners() {
        if (btnNext != null) {
            btnNext.setOnClickListener(v -> {
                try {
                    if (selectedDate.isEmpty() || selectedTime.isEmpty()) {
                        Toast.makeText(getContext(), "Vui lòng chọn khung giờ", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    // Navigate to BookingSummaryFragment
                    navigateToBookingSummary();
                    
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
    }
    
    /**
     * Navigate to booking summary
     */
    private void navigateToBookingSummary() {
        try {
            BookingSummaryFragment summaryFragment = new BookingSummaryFragment();
            
            // Pass all data from previous steps
            Bundle args = new Bundle();
            args.putString("serviceName", serviceName);
            args.putString("servicePrice", servicePrice);
            args.putInt("serviceIcon", serviceIcon);
            args.putString("vehicleId", vehicleId);
            args.putString("vehicleInfo", vehicleInfo);
            args.putString("centerId", centerId);
            args.putString("centerInfo", centerInfo);
            args.putString("selectedDate", selectedDate);
            args.putString("selectedTime", selectedTime);
            summaryFragment.setArguments(args);
            
            // Replace current fragment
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
