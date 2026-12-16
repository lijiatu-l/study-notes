package com.example.shandongapp.util;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.shandongapp.model.User;

/** 使用 SharedPreferences 保存引导状态、登录用户和设置。 */
public class SessionManager {
    private static final String PREFS_NAME = "shandong_session";
    private static final String KEY_ONBOARDING_SEEN = "onboarding_seen";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_MUSIC_ENABLED = "music_enabled";

    private final SharedPreferences preferences;

    public SessionManager(Context context) {
        preferences = context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public boolean isOnboardingSeen() {
        return preferences.getBoolean(KEY_ONBOARDING_SEEN, false);
    }

    public void setOnboardingSeen(boolean seen) {
        preferences.edit().putBoolean(KEY_ONBOARDING_SEEN, seen).apply();
    }

    public void saveLogin(User user) {
        preferences.edit()
                .putLong(KEY_USER_ID, user.getId())
                .putString(KEY_USERNAME, user.getUsername())
                .apply();
    }

    public boolean isLoggedIn() {
        return preferences.getLong(KEY_USER_ID, -1L) > 0;
    }

    public long getUserId() {
        return preferences.getLong(KEY_USER_ID, -1L);
    }

    public String getUsername() {
        return preferences.getString(KEY_USERNAME, "游客");
    }

    public void logout() {
        preferences.edit().remove(KEY_USER_ID).remove(KEY_USERNAME).apply();
    }

    public boolean isMusicEnabled() {
        return preferences.getBoolean(KEY_MUSIC_ENABLED, true);
    }

    public void setMusicEnabled(boolean enabled) {
        preferences.edit().putBoolean(KEY_MUSIC_ENABLED, enabled).apply();
    }
}
