package com.evservicecenter.mobile.presentation.home.fragments;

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
 * Services Fragment - Display available services
 * Clean Architecture - Presentation Layer
 */
public class ServicesFragment extends Fragment {
    
    // UI Components
    private LinearLayout layoutServicesList;
    private Button btnBookService;
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_services, container, false);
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
            Toast.makeText(getContext(), "Lỗi khởi tạo Services: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Initialize UI components
     */
    private void initViews(View view) {
        layoutServicesList = view.findViewById(R.id.layout_services_list);
        btnBookService = view.findViewById(R.id.btn_book_service);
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
            
            // Book button
            Button bookButton = new Button(getContext());
            bookButton.setText("Đặt lịch");
            bookButton.setBackgroundResource(R.drawable.button_primary);
            bookButton.setTextColor(getResources().getColor(R.color.on_primary));
            bookButton.setPadding(16, 8, 16, 8);
            bookButton.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ));
            
            // Set click listener for book button
            bookButton.setOnClickListener(v -> {
                try {
                    // Navigate to ServiceSelectionFragment
                    navigateToServiceSelection(title, price, iconRes);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            
            // Add views to service card
            serviceCard.addView(serviceIcon);
            serviceCard.addView(serviceInfo);
            serviceCard.addView(bookButton);
            
            // Add service card to list
            layoutServicesList.addView(serviceCard);
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi tạo service card: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
    
    /**
     * Setup click listeners
     */
    private void setupClickListeners() {
        if (btnBookService != null) {
            btnBookService.setOnClickListener(v -> {
                try {
                    Toast.makeText(getContext(), "Chọn dịch vụ từ danh sách bên trên", Toast.LENGTH_SHORT).show();
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getContext(), "Lỗi: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
    }
    
    /**
     * Navigate to service selection
     */
    private void navigateToServiceSelection(String serviceName, String servicePrice, int serviceIcon) {
        try {
            com.evservicecenter.mobile.presentation.booking.ServiceSelectionFragment serviceFragment = 
                new com.evservicecenter.mobile.presentation.booking.ServiceSelectionFragment();
            
            // Replace current fragment
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, serviceFragment)
                    .addToBackStack(null)
                    .commit();
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Lỗi chuyển màn hình: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}