package com.example.D0304_Explicitintent_Exercise1;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.example.d0304_explicitintent_exercise1.R;

public class SongActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_song);

        // 1. 找到刚才加的那个返回按钮
        Button btnBack = findViewById(R.id.btn_back);

        // 2. 设置点击事件：点击后执行 finish() 方法
        btnBack.setOnClickListener(v -> {
            finish(); // finish() 会销毁当前页面，自动回到上一个页面（也就是主页面）
        });
    }
}