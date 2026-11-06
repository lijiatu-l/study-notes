package com.example.d0306_activitydata5_xiti_sum;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private TextView tvResult;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvResult = findViewById(R.id.tv_result);
        btnBack = findViewById(R.id.btn_back);

        // 1. 获取传递过来的 Intent
        Intent intent = getIntent();

        // 2. 取出数据
        int num1 = intent.getIntExtra("num1", 0);
        int num2 = intent.getIntExtra("num2", 0);
        int sum = intent.getIntExtra("sum", 0);

        // 3. 拼接字符串并显示
        String resultText = "传递数据之和为：" + num1 + "+" + num2 + "=" + sum;
        tvResult.setText(resultText);

        // 4. 设置返回按钮点击事件
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // 关闭当前 Activity，自动返回到上一个界面
            }
        });
    }
}