package com.example.d0306_activitydata5_xiti_sum;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etNum1, etNum2;
    private Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNum1 = findViewById(R.id.et_num1);
        etNum2 = findViewById(R.id.et_num2);
        btnCalculate = findViewById(R.id.btn_calculate);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. 获取输入框的内容
                String strNum1 = etNum1.getText().toString();
                String strNum2 = etNum2.getText().toString();

                // 检查输入是否为空
                if (strNum1.isEmpty() || strNum2.isEmpty()) {
                    Toast.makeText(MainActivity.this, "请输入两个数字", Toast.LENGTH_SHORT).show();
                    return;
                }

                // 2. 将字符串转换为整型并计算
                int num1 = Integer.parseInt(strNum1);
                int num2 = Integer.parseInt(strNum2);
                int sum = num1 + num2;

                // 3. 创建 Intent 并传递数据
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("num1", num1);
                intent.putExtra("num2", num2);
                intent.putExtra("sum", sum);

                startActivity(intent);
            }
        });
    }
}