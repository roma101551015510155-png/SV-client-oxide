package com.oxide.cheat;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Arrays;
import java.util.List;

public class LicenseManager {
    private SharedPreferences prefs;
    private static final String PREFS_NAME = "oxide_license";
    private static final String KEY_LICENSE = "license_key";
    private static final String KEY_ACTIVATION = "activation_time";
    
    private static final List<String> VALID_KEYS = Arrays.asList(
        "R10155", "10155R", "101551", "015510"
    );
    private static final long TRIAL_DURATION = 7 * 60 * 1000; // 7 минут

    public LicenseManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public boolean isLicenseActive() {
        // Проверяем валидный ключ
        String savedKey = prefs.getString(KEY_LICENSE, "");
        if (VALID_KEYS.contains(savedKey)) {
            return true;
        }
        
        // Проверяем trial период
        long activationTime = prefs.getLong(KEY_ACTIVATION, 0);
        if (activationTime == 0) {
            // Первый запуск - активируем trial
            activationTime = System.currentTimeMillis();
            prefs.edit().putLong(KEY_ACTIVATION, activationTime).apply();
            return true;
        }
        
        return System.currentTimeMillis() - activationTime < TRIAL_DURATION;
    }

    public boolean validateKey(String key) {
        if (VALID_KEYS.contains(key)) {
            prefs.edit().putString(KEY_LICENSE, key).apply();
            return true;
        }
        return false;
    }

    public String getRemainingTime() {
        long activationTime = prefs.getLong(KEY_ACTIVATION, 0);
        if (activationTime == 0) return "07:00";
        
        long elapsed = System.currentTimeMillis() - activationTime;
        long remaining = TRIAL_DURATION - elapsed;
        
        if (remaining <= 0) return "00:00";
        
        int minutes = (int) (remaining / 60000);
        int seconds = (int) ((remaining % 60000) / 1000);
        return String.format("%02d:%02d", minutes, seconds);
    }
}