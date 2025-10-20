package com.evservicecenter.mobile.presentation.home;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.evservicecenter.mobile.R;
import com.evservicecenter.mobile.presentation.home.fragments.HomeFragment;
import com.evservicecenter.mobile.presentation.home.fragments.HomeFragmentSimple;
import com.evservicecenter.mobile.presentation.home.fragments.ProfileFragment;
import com.evservicecenter.mobile.presentation.home.fragments.ServicesFragment;
import com.evservicecenter.mobile.presentation.home.fragments.MessagesFragment;
import com.evservicecenter.mobile.presentation.home.fragments.BookingFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

/**
 * Home Activity - Main screen after login
 * Clean Architecture - Presentation Layer
 */
public class HomeActivity extends AppCompatActivity {
    
    private BottomNavigationView bottomNavigation;
    private FragmentManager fragmentManager;
    private FrameLayout sidebarOverlay, sidebarContainer;
    private TextView tvSidebarUserName, tvSidebarUserEmail;
    private LinearLayout menuPersonalInfo, menuSettings, menuHelp, menuAbout, menuLogout;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        
        try {
            // Initialize components
            initViews();
            
            // Setup bottom navigation
            setupBottomNavigation();
            
            // Setup sidebar
            setupSidebar();
            
            // Load default fragment with delay to prevent UI freeze
            findViewById(android.R.id.content).post(() -> {
                try {
                    loadFragment(new HomeFragmentSimple());
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(this, "Lỗi load fragment: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
            
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Lỗi khởi tạo Home: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    /**
     * Initialize UI components
     */
    private void initViews() {
        bottomNavigation = findViewById(R.id.bottom_navigation);
        fragmentManager = getSupportFragmentManager();
        
        // Sidebar components
        sidebarOverlay = findViewById(R.id.sidebar_overlay);
        sidebarContainer = findViewById(R.id.sidebar_container);
        tvSidebarUserName = findViewById(R.id.tv_sidebar_user_name);
        tvSidebarUserEmail = findViewById(R.id.tv_sidebar_user_email);
        menuPersonalInfo = findViewById(R.id.menu_personal_info);
        menuSettings = findViewById(R.id.menu_settings);
        menuHelp = findViewById(R.id.menu_help);
        menuAbout = findViewById(R.id.menu_about);
        menuLogout = findViewById(R.id.menu_logout);
    }
    
    /**
     * Setup bottom navigation
     */
    private void setupBottomNavigation() {
        bottomNavigation.setOnItemSelectedListener(item -> {
            try {
                Fragment selectedFragment = null;
                
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    selectedFragment = new HomeFragmentSimple();
                } else if (itemId == R.id.nav_vehicle) {
                    selectedFragment = new ProfileFragment(); // TODO: Create VehicleFragment
                } else if (itemId == R.id.nav_booking) {
                    selectedFragment = new BookingFragment();
                } else if (itemId == R.id.nav_services) {
                    selectedFragment = new ServicesFragment();
                } else if (itemId == R.id.nav_messages) {
                    selectedFragment = new MessagesFragment();
                }
                
                if (selectedFragment != null) {
                    loadFragment(selectedFragment);
                    return true;
                }
                
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "Lỗi chuyển màn hình: " + e.getMessage(), Toast.LENGTH_LONG).show();
                return false;
            }
        });
    }
    
    /**
     * Setup sidebar functionality
     */
    private void setupSidebar() {
        // Close sidebar when overlay is clicked
        if (sidebarOverlay != null) {
            sidebarOverlay.setOnClickListener(v -> hideSidebar());
        }
        
        // Menu item click listeners
        if (menuPersonalInfo != null) {
            menuPersonalInfo.setOnClickListener(v -> {
                hideSidebar();
                Toast.makeText(this, "Thông tin cá nhân - Coming Soon", Toast.LENGTH_SHORT).show();
            });
        }
        
        if (menuSettings != null) {
            menuSettings.setOnClickListener(v -> {
                hideSidebar();
                Toast.makeText(this, "Cài đặt - Coming Soon", Toast.LENGTH_SHORT).show();
            });
        }
        
        if (menuHelp != null) {
            menuHelp.setOnClickListener(v -> {
                hideSidebar();
                Toast.makeText(this, "Trợ giúp - Coming Soon", Toast.LENGTH_SHORT).show();
            });
        }
        
        if (menuAbout != null) {
            menuAbout.setOnClickListener(v -> {
                hideSidebar();
                Toast.makeText(this, "Giới thiệu - Coming Soon", Toast.LENGTH_SHORT).show();
            });
        }
        
        if (menuLogout != null) {
            menuLogout.setOnClickListener(v -> {
                hideSidebar();
                Toast.makeText(this, "Đăng xuất - Coming Soon", Toast.LENGTH_SHORT).show();
            });
        }
    }
    
    /**
     * Show sidebar
     */
    public void showSidebar() {
        if (sidebarOverlay != null && sidebarContainer != null) {
            sidebarOverlay.setVisibility(View.VISIBLE);
            sidebarContainer.setVisibility(View.VISIBLE);
        }
    }
    
    /**
     * Hide sidebar
     */
    public void hideSidebar() {
        if (sidebarOverlay != null && sidebarContainer != null) {
            sidebarOverlay.setVisibility(View.GONE);
            sidebarContainer.setVisibility(View.GONE);
        }
    }
    
    /**
     * Load fragment into container
     * @param fragment Fragment to load
     */
    private void loadFragment(Fragment fragment) {
        try {
            FragmentTransaction transaction = fragmentManager.beginTransaction();
            transaction.replace(R.id.fragment_container, fragment);
            transaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Lỗi load fragment: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
