package com.example.d0501_shardpreferences;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etUsername;
    private EditText etPassword;
    private CheckBox cbRemember;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initView(); // 初始化控件并设置点击事件
        checkRemember(); // 检查是否之前勾选了记住密码，并回显
    }

    private void initView() {
        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        cbRemember = findViewById(R.id.cb_remember);
        btnLogin = findViewById(R.id.btn_login);

        // 设置登录按钮点击事件
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 步骤5：实现登录功能
                String username = etUsername.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                // 检查账号密码是否为空
                if (!TextUtils.isEmpty(username) && !TextUtils.isEmpty(password)) {
                    // 如果勾选了“记住我”
                    if (cbRemember.isChecked()) {
                        remember(username, password); // 保存数据
                    } else {
                        clear(); // 清空数据
                    }
                    Toast.makeText(MainActivity.this, "登录成功", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "用户名或密码不能为空", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // 步骤4：编写“记住我”功能的实现代码（保存数据）
    private void remember(String username, String password) {
        SharedPreferences sp = getSharedPreferences("user", MODE_PRIVATE);
        SharedPreferences.Editor edit = sp.edit();
        edit.putString("username", username);
        edit.putString("password", password);
        edit.apply();
    }

    // 步骤4：检查“记住我”是否选中，读取并回显数据
    private void checkRemember() {
        SharedPreferences sp = getSharedPreferences("user", MODE_PRIVATE);
        // 读取数据，第二个参数是默认值（如果没有取到就显示空字符串）
        etUsername.setText(sp.getString("username", ""));
        etPassword.setText(sp.getString("password", ""));

        // 书本代码中没有写，但在实际使用中，如果读到了数据，需要把CheckBox也勾选上，这样用户体验才完整
        if (!TextUtils.isEmpty(sp.getString("username", ""))) {
            cbRemember.setChecked(true);
        }
    }

    // 步骤4：编写清空数据的方法
    private void clear() {
        SharedPreferences sp = getSharedPreferences("user", MODE_PRIVATE);
        SharedPreferences.Editor edit = sp.edit();
        edit.clear(); // 清空 user.xml 文件中的所有数据
        // 或者使用 edit.remove("username"); edit.remove("password");
        edit.apply();
    }
}