package com.evservicecenter.mobile.presentation.booking;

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
import com.evservicecenter.mobile.data.repository.VehicleRepositoryImpl;
import com.evservicecenter.mobile.domain.entities.ApiResponse;
import com.evservicecenter.mobile.domain.entities.Vehicle;
import com.evservicecenter.mobile.domain.entities.VehicleListResponse;

/**
 * Vehicle Selection Fragment - Step 2 of booking flow
 * Clean Architecture - Presentation Layer
 */
public class VehicleSelectionFragment extends Fragment {
    
    // UI Components
    private LinearLayout layoutVehiclesList;
    private Button btnNext, btnAddVehicle;
    private TextView tvSelectedVehicle, tvServiceInfo;
    private ProgressBar progressBarVehicles;
    private androidx.cardview.widget.CardView cardSelectedVehicle;
    
    // Repository
    private VehicleRepositoryImpl vehicleRepository;
    
    // Data from previous step
    private String serviceName, servicePrice;
    private int serviceIcon;
    
    // Selected vehicle data
    private String selectedVehicleId = "";
    private String selectedVehicleInfo = "";
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_vehicle_selection, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        try {
            initViews(view);
            getDataFromPreviousStep();
            loadVehiclesFromAPI();
            setupClickListeners();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi khởi tạo Vehicle Selection: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Initialize UI components
     */
    private void initViews(View view) {
        layoutVehiclesList = view.findViewById(R.id.layout_vehicles_list);
        btnNext = view.findViewById(R.id.btn_next);
        btnAddVehicle = view.findViewById(R.id.btn_add_vehicle);
        tvSelectedVehicle = view.findViewById(R.id.tv_selected_vehicle);
        tvServiceInfo = view.findViewById(R.id.tv_service_info);
        progressBarVehicles = view.findViewById(R.id.progress_bar_vehicles);
        cardSelectedVehicle = view.findViewById(R.id.card_selected_vehicle);
        
        // Initialize repository
        vehicleRepository = new VehicleRepositoryImpl(getContext());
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
            
            // Display service info
            if (tvServiceInfo != null) {
                tvServiceInfo.setText("Dịch vụ: " + serviceName + " - " + servicePrice);
            }
        }
    }
    
    /**
     * Load vehicles from API
     */
    private void loadVehiclesFromAPI() {
        if (progressBarVehicles != null) {
            progressBarVehicles.setVisibility(View.VISIBLE);
        }
        
        new LoadVehiclesTask().execute();
    }
    
    /**
     * AsyncTask to load vehicles from API
     */
    private class LoadVehiclesTask extends AsyncTask<Void, Void, ApiResponse<VehicleListResponse>> {
        
        @Override
        protected ApiResponse<VehicleListResponse> doInBackground(Void... voids) {
            try {
                return vehicleRepository.getAllVehicles(1, 10, null, null);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        
        @Override
        protected void onPostExecute(ApiResponse<VehicleListResponse> response) {
            try {
                if (progressBarVehicles != null) {
                    progressBarVehicles.setVisibility(View.GONE);
                }
                
                if (response != null && response.isSuccess() && response.getData() != null) {
                    setupVehiclesListFromAPI(response.getData().getVehicles());
                } else {
                    // Fallback to mock data
                    setupVehiclesListMock();
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (getContext() != null) {
                    Toast.makeText(getContext(), "Lỗi load vehicles: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
                // Fallback to mock data
                setupVehiclesListMock();
            }
        }
    }
    
    /**
     * Setup vehicles list from API data
     */
    private void setupVehiclesListFromAPI(java.util.List<Vehicle> vehicles) {
        if (layoutVehiclesList == null || vehicles == null) return;
        
        // Clear existing views
        layoutVehiclesList.removeAllViews();
        
        for (Vehicle vehicle : vehicles) {
            addVehicleCardFromAPI(vehicle);
        }
        
        if (vehicles.isEmpty()) {
            showNoVehiclesMessage();
        }
    }
    
    /**
     * Setup vehicles list with mock data (fallback)
     */
    private void setupVehiclesListMock() {
        if (layoutVehiclesList == null) return;
        
        // Clear existing views
        layoutVehiclesList.removeAllViews();
        
        // Mock Vehicle 1: Tesla Model 3
        addVehicleCard(
            "VH001",
            "Tesla Model 3",
            "2023",
            "51G-123.45",
            "Xe điện sedan, màu trắng"
        );
        
        // Mock Vehicle 2: VinFast VF8
        addVehicleCard(
            "VH002", 
            "VinFast VF8",
            "2022",
            "51G-678.90",
            "Xe điện SUV, màu đen"
        );
        
        // Mock Vehicle 3: BMW i3
        addVehicleCard(
            "VH003",
            "BMW i3",
            "2021", 
            "51G-111.22",
            "Xe điện hatchback, màu xanh"
        );
    }
    
    /**
     * Show no vehicles message
     */
    private void showNoVehiclesMessage() {
        TextView noVehiclesText = new TextView(getContext());
        noVehiclesText.setText("Chưa có xe nào. Vui lòng thêm xe mới.");
        noVehiclesText.setTextSize(16);
        noVehiclesText.setTextColor(getResources().getColor(R.color.on_surface_variant));
        noVehiclesText.setPadding(16, 32, 16, 32);
        noVehiclesText.setGravity(android.view.Gravity.CENTER);
        
        layoutVehiclesList.addView(noVehiclesText);
    }
    
    /**
     * Add vehicle card from API data
     */
    private void addVehicleCardFromAPI(Vehicle vehicle) {
        try {
            String vehicleId = String.valueOf(vehicle.getVehicleId());
            String model = vehicle.getVin(); // Using VIN as model for now
            String year = vehicle.getCreatedAt() != null ? vehicle.getCreatedAt().substring(0, 4) : "2023";
            String licensePlate = vehicle.getLicensePlate();
            String description = vehicle.getColor() + " • " + vehicle.getCurrentMileage() + " km";
            
            addVehicleCard(vehicleId, model, year, licensePlate, description);
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi tạo vehicle card từ API: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
    
    /**
     * Add vehicle card to list
     */
    private void addVehicleCard(String vehicleId, String model, String year, String licensePlate, String description) {
        try {
            // Create vehicle card layout
            LinearLayout vehicleCard = new LinearLayout(getContext());
            vehicleCard.setOrientation(LinearLayout.HORIZONTAL);
            vehicleCard.setPadding(16, 16, 16, 16);
            vehicleCard.setBackgroundResource(R.drawable.service_card_background);
            vehicleCard.setClickable(true);
            vehicleCard.setFocusable(true);
            
            // Set layout parameters
            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );
            cardParams.setMargins(0, 0, 0, 16);
            vehicleCard.setLayoutParams(cardParams);
            
            // Vehicle icon
            ImageView vehicleIcon = new ImageView(getContext());
            vehicleIcon.setImageResource(R.drawable.ic_vehicle);
            vehicleIcon.setLayoutParams(new LinearLayout.LayoutParams(80, 80));
            vehicleIcon.setPadding(0, 0, 16, 0);
            
            // Vehicle info layout
            LinearLayout vehicleInfo = new LinearLayout(getContext());
            vehicleInfo.setOrientation(LinearLayout.VERTICAL);
            LinearLayout.LayoutParams infoParams = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f
            );
            vehicleInfo.setLayoutParams(infoParams);
            
            // Vehicle model
            TextView vehicleModel = new TextView(getContext());
            vehicleModel.setText(model + " (" + year + ")");
            vehicleModel.setTextSize(18);
            vehicleModel.setTextColor(getResources().getColor(R.color.on_surface));
            vehicleModel.setTypeface(null, android.graphics.Typeface.BOLD);
            
            // License plate
            TextView vehiclePlate = new TextView(getContext());
            vehiclePlate.setText("Biển số: " + licensePlate);
            vehiclePlate.setTextSize(16);
            vehiclePlate.setTextColor(getResources().getColor(R.color.primary));
            vehiclePlate.setTypeface(null, android.graphics.Typeface.BOLD);
            vehiclePlate.setPadding(0, 4, 0, 4);
            
            // Vehicle description
            TextView vehicleDesc = new TextView(getContext());
            vehicleDesc.setText(description);
            vehicleDesc.setTextSize(14);
            vehicleDesc.setTextColor(getResources().getColor(R.color.on_surface_variant));
            vehicleDesc.setPadding(0, 4, 0, 0);
            
            // Add views to vehicle info
            vehicleInfo.addView(vehicleModel);
            vehicleInfo.addView(vehiclePlate);
            vehicleInfo.addView(vehicleDesc);
            
            // Add views to vehicle card
            vehicleCard.addView(vehicleIcon);
            vehicleCard.addView(vehicleInfo);
            
            // Set click listener for vehicle card
            vehicleCard.setOnClickListener(v -> {
                try {
                    selectVehicle(vehicleId, model + " (" + year + ") - " + licensePlate);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            
            // Add vehicle card to list
            layoutVehiclesList.addView(vehicleCard);
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi tạo vehicle card: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
    
    /**
     * Select vehicle
     */
    private void selectVehicle(String vehicleId, String vehicleInfo) {
        try {
            selectedVehicleId = vehicleId;
            selectedVehicleInfo = vehicleInfo;
            
            // Update selected vehicle display
            if (tvSelectedVehicle != null) {
                tvSelectedVehicle.setText("Đã chọn: " + vehicleInfo);
            }
            
            // Show selected vehicle card
            if (cardSelectedVehicle != null) {
                cardSelectedVehicle.setVisibility(View.VISIBLE);
            }
            
            // Enable next button
            if (btnNext != null) {
                btnNext.setEnabled(true);
                btnNext.setBackgroundResource(R.drawable.button_primary);
            }
            
            Toast.makeText(getContext(), "Đã chọn xe: " + vehicleInfo, Toast.LENGTH_SHORT).show();
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi chọn xe: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Setup click listeners
     */
    private void setupClickListeners() {
        if (btnNext != null) {
            btnNext.setOnClickListener(v -> {
                try {
                    if (selectedVehicleId.isEmpty()) {
                        Toast.makeText(getContext(), "Vui lòng chọn một xe", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    // Navigate to CenterSelectionFragment
                    navigateToCenterSelection();
                    
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
        
        if (btnAddVehicle != null) {
            btnAddVehicle.setOnClickListener(v -> {
                try {
                    Toast.makeText(getContext(), "Thêm xe mới - Coming Soon", Toast.LENGTH_SHORT).show();
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
    }
    
    /**
     * Navigate to center selection
     */
    private void navigateToCenterSelection() {
        try {
            CenterSelectionFragment centerFragment = new CenterSelectionFragment();
            
            // Pass data from previous steps
            Bundle args = new Bundle();
            args.putString("serviceName", serviceName);
            args.putString("servicePrice", servicePrice);
            args.putInt("serviceIcon", serviceIcon);
            args.putString("vehicleId", selectedVehicleId);
            args.putString("vehicleInfo", selectedVehicleInfo);
            centerFragment.setArguments(args);
            
            // Replace current fragment
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, centerFragment)
                    .addToBackStack(null)
                    .commit();
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi chuyển màn hình: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
