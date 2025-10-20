package com.evservicecenter.mobile.data.session;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Session Manager - Manages user login session
 * Clean Architecture - Data Layer
 */
public class SessionManager {
    
    private static final String PREFS_NAME = "auth_prefs";
    private static final String KEY_ACCESS_TOKEN = "access_token";
    private static final String KEY_REFRESH_TOKEN = "refresh_token";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_USER_EMAIL = "user_email";
    private static final String KEY_USER_NAME = "user_name";
    private static final String KEY_IS_LOGGED_IN = "is_logged_in";
    private static final String KEY_LOGIN_TIME = "login_time";
    
    private final SharedPreferences sharedPreferences;
    private final SharedPreferences.Editor editor;
    
    public SessionManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }
    
    /**
     * Save login session
     */
    public void saveLoginSession(String accessToken, String refreshToken, String userId, String email, String userName) {
        try {
            editor.putString(KEY_ACCESS_TOKEN, accessToken);
            editor.putString(KEY_REFRESH_TOKEN, refreshToken);
            editor.putString(KEY_USER_ID, userId);
            editor.putString(KEY_USER_EMAIL, email);
            editor.putString(KEY_USER_NAME, userName);
            editor.putBoolean(KEY_IS_LOGGED_IN, true);
            editor.putLong(KEY_LOGIN_TIME, System.currentTimeMillis());
            editor.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Check if user is logged in
     */
    public boolean isLoggedIn() {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false);
    }
    
    /**
     * Get access token
     */
    public String getAccessToken() {
        return sharedPreferences.getString(KEY_ACCESS_TOKEN, "");
    }
    
    /**
     * Get refresh token
     */
    public String getRefreshToken() {
        return sharedPreferences.getString(KEY_REFRESH_TOKEN, "");
    }
    
    /**
     * Get user ID
     */
    public String getUserId() {
        return sharedPreferences.getString(KEY_USER_ID, "");
    }
    
    /**
     * Get user email
     */
    public String getUserEmail() {
        return sharedPreferences.getString(KEY_USER_EMAIL, "");
    }
    
    /**
     * Get user name
     */
    public String getUserName() {
        return sharedPreferences.getString(KEY_USER_NAME, "");
    }
    
    /**
     * Get login time
     */
    public long getLoginTime() {
        return sharedPreferences.getLong(KEY_LOGIN_TIME, 0);
    }
    
    /**
     * Check if session is expired (24 hours)
     */
    public boolean isSessionExpired() {
        long loginTime = getLoginTime();
        long currentTime = System.currentTimeMillis();
        long sessionDuration = 24 * 60 * 60 * 1000; // 24 hours in milliseconds
        
        return (currentTime - loginTime) > sessionDuration;
    }
    
    /**
     * Clear login session
     */
    public void clearSession() {
        try {
            editor.clear();
            editor.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Update access token
     */
    public void updateAccessToken(String newAccessToken) {
        try {
            editor.putString(KEY_ACCESS_TOKEN, newAccessToken);
            editor.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Check if session is valid (logged in and not expired)
     */
    public boolean isSessionValid() {
        return isLoggedIn() && !isSessionExpired() && !getAccessToken().isEmpty();
    }
}
