package com.vaxtrack.net;

import android.content.Context;
import android.content.SharedPreferences;

public class TokenManager {
    private static final String PREFS = "vaxtrack_prefs";
    private static final String KEY_TOKEN = "jwt_token";
    private static final String KEY_ROLE = "user_role";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_DOCTOR_ID = "doctor_id"; // new key

    private final SharedPreferences prefs;

    public TokenManager(Context ctx) {
        prefs = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public void saveAuth(String token, String role, String username) {
        prefs.edit()
                .putString(KEY_TOKEN, token)
                .putString(KEY_ROLE, role)
                .putString(KEY_USERNAME, username)
                .apply();
    }

    // New method to save doctor ID
    public void saveDoctorId(Long doctorId) {
        prefs.edit().putLong(KEY_DOCTOR_ID, doctorId).apply();
    }

    public Long getDoctorId() {
        return prefs.contains(KEY_DOCTOR_ID) ? prefs.getLong(KEY_DOCTOR_ID, -1) : null;
    }

    public String getToken() {
        return prefs.getString(KEY_TOKEN, null);
    }

    public String getRole() {
        return prefs.getString(KEY_ROLE, null);
    }

    public String getUsername() {
        return prefs.getString(KEY_USERNAME, null);
    }

    public void clear() {
        prefs.edit().clear().apply();
    }
}
