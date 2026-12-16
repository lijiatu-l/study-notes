package com.example.shandongapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.shandongapp.util.InsetsHelper;
import com.example.shandongapp.util.MusicManager;
import com.example.shandongapp.util.SessionManager;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.materialswitch.MaterialSwitch;

import java.io.File;

/** 设置页：音乐偏好、应用缓存清理与退出登录。 */
public class SettingsActivity extends AppCompatActivity {
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_settings);
        InsetsHelper.applySystemBars(findViewById(R.id.root_settings));
        session = new SessionManager(this);

        MaterialToolbar toolbar = findViewById(R.id.settings_toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());
        TextView username = findViewById(R.id.tv_settings_username);
        username.setText(session.getUsername());

        MaterialSwitch musicSwitch = findViewById(R.id.switch_music);
        musicSwitch.setChecked(session.isMusicEnabled());
        musicSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            session.setMusicEnabled(isChecked);
            MusicManager.getInstance(this).toggle(isChecked);
            Toast.makeText(this, isChecked ? R.string.music_enabled : R.string.music_disabled,
                    Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.row_clear_cache).setOnClickListener(v -> clearAppCache());
        findViewById(R.id.btn_settings_logout).setOnClickListener(v -> logout());
    }

    private void clearAppCache() {
        // 只清理本应用内部缓存目录，不触碰数据库、账号与用户其他文件。
        boolean success = deleteChildren(getCacheDir());
        Toast.makeText(this, success ? R.string.cache_cleared : R.string.cache_clear_failed,
                Toast.LENGTH_SHORT).show();
    }

    private boolean deleteChildren(File directory) {
        File[] files = directory.listFiles();
        if (files == null) return true;
        boolean success = true;
        for (File file : files) {
            if (file.isDirectory()) success &= deleteChildren(file);
            success &= file.delete();
        }
        return success;
    }

    private void logout() {
        session.logout();
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
