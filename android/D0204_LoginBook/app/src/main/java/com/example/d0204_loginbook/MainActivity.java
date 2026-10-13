package com.example.d0204_loginbook;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etUsername;
    private EditText etPassword;
    private TextView tvMessage;
    private Button btnLogin;
    private Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // 1. 初始化控件
        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        tvMessage = findViewById(R.id.tv_message);
        btnLogin = findViewById(R.id.btn_login);
        btnRegister = findViewById(R.id.btn_register);

        // 2. 设置“登录”按钮点击事件 (对应PPT中间的报错状态)
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUsername.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                // 判断是否为空
                if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
                    tvMessage.setText("用户名或密码不能为空");
                } else {
                    // 登录逻辑 (此处省略，假设登录成功)
                    tvMessage.setText("正在登录...");
                }
            }
        });

        // 3. 设置“注册”按钮点击事件 (对应PPT右侧的成功展示状态)
        // 为了完美复刻PPT效果，我们在这里模拟填入数据并显示成功信息
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 模拟自动填充数据
                etUsername.setText("TOM");
                etPassword.setText("123456"); // 密码框会自动显示为掩码

                // 显示底部提示
                tvMessage.setText("用户名: TOM, 密码: 123456");
            }
        });
    }
}