package com.example.d0305_activitydata;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 修改标题栏文字
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("填写用户信息");
        }

        // 1. 初始化控件
        EditText etUsername = findViewById(R.id.etUsername);
        EditText etPassword = findViewById(R.id.etPassword);
        RadioGroup rgGender = findViewById(R.id.rgGender);
        Button btnSubmit = findViewById(R.id.btnSubmit);

        // 2. 设置按钮点击事件
        btnSubmit.setOnClickListener(v -> {
            // 获取输入的用户名和密码
            String username = etUsername.getText().toString();
            String password = etPassword.getText().toString();

            // 获取选中的性别
            int selectedId = rgGender.getCheckedRadioButtonId();
            String gender = (selectedId == R.id.rbMale) ? "男" : "女";

            // 3. 创建 Intent 跳转并传递数据
            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
            intent.putExtra("USER_NAME", username);
            intent.putExtra("PASSWORD", password);
            intent.putExtra("GENDER", gender);

            startActivity(intent);
        });
    }
}