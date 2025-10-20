package com.evservicecenter.mobile;

import android.app.Application;

/**
 * Application class for EV Service Center Mobile App
 * Clean Architecture - Application Layer
 */
public class PRMApplication extends Application {
    
    @Override
    public void onCreate() {
        super.onCreate();
        
        // Initialize application components
        initializeApp();
    }
    
    /**
     * Initialize application components
     */
    private void initializeApp() {
        // TODO: Initialize analytics, crash reporting, etc.
    }
}
