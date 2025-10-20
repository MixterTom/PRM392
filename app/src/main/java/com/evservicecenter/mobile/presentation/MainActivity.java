package com.evservicecenter.mobile.presentation;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.evservicecenter.mobile.R;
import com.evservicecenter.mobile.presentation.auth.LoginFragmentSimple;
import com.evservicecenter.mobile.presentation.home.HomeActivity;
import com.evservicecenter.mobile.data.session.SessionManager;

/**
 * Main Activity - Single Activity Architecture
 * Clean Architecture - Presentation Layer
 */
public class MainActivity extends AppCompatActivity {
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            // Use layout file
            setContentView(R.layout.activity_main);
            
            // Check if user is already logged in
            SessionManager sessionManager = new SessionManager(this);
            if (sessionManager.isSessionValid()) {
                // User is logged in, go to HomeActivity
                navigateToHome();
            } else {
                // User is not logged in, show login screen
                loadFragment(new LoginFragmentSimple());
            }
        } catch (Exception e) {
            // Log error and show fallback
            e.printStackTrace();
            // Show simple text view as fallback
            android.widget.TextView textView = new android.widget.TextView(this);
            textView.setText("EV Service Center - Mobile App\n\nLoading...");
            textView.setTextSize(18);
            textView.setPadding(32, 32, 32, 32);
            setContentView(textView);
        }
    }
    
    /**
     * Navigate to HomeActivity
     */
    private void navigateToHome() {
        try {
            android.content.Intent intent = new android.content.Intent(this, HomeActivity.class);
            startActivity(intent);
            finish(); // Close MainActivity
        } catch (Exception e) {
            e.printStackTrace();
            // Fallback to login screen if navigation fails
            loadFragment(new LoginFragmentSimple());
        }
    }
    
    /**
     * Load fragment into container
     * @param fragment Fragment to load
     */
    public void loadFragment(Fragment fragment) {
        try {
            FragmentManager fragmentManager = getSupportFragmentManager();
            FragmentTransaction transaction = fragmentManager.beginTransaction();
            transaction.replace(R.id.fragment_container, fragment);
            transaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
            // Show error message
            android.widget.Toast.makeText(this, "Không thể tải màn hình: " + e.getMessage(), 
                android.widget.Toast.LENGTH_LONG).show();
        }
    }
}