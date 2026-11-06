package com.example.d0305_activitydata;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // 修改标题栏文字
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("展示用户信息");
        }

        // 1. 获取 Intent 传递过来的数据
        Intent intent = getIntent();
        String username = intent.getStringExtra("USER_NAME");
        String password = intent.getStringExtra("PASSWORD");
        String gender = intent.getStringExtra("GENDER");

        // 2. 找到控件并显示
        TextView tvShowUsername = findViewById(R.id.tvShowUsername);
        TextView tvShowPassword = findViewById(R.id.tvShowPassword);
        TextView tvShowGender = findViewById(R.id.tvShowGender);

        tvShowUsername.setText("用户名：" + username);
        tvShowPassword.setText("密  码：" + password);
        tvShowGender.setText("性  别：" + gender);
    }
}