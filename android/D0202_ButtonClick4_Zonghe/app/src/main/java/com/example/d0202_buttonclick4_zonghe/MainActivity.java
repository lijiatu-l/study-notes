package com.example.d0202_buttonclick4_zonghe;


import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvFirst;
    private TextView tvSecond;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.d0202_buttpnclick4_zongle);

        tvFirst = findViewById(R.id.tv_first);
        tvSecond = findViewById(R.id.tv_second);

        Button btnSetFirst = findViewById(R.id.btn_set_first);
        Button btnSetSecond = findViewById(R.id.btn_set_second);
        Button btnResetFirst = findViewById(R.id.btn_reset_first);
        Button btnResetSecond = findViewById(R.id.btn_reset_second);

        btnSetFirst.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvFirst.setTextColor(Color.RED);
                tvFirst.setTextSize(20);
            }
        });

        btnSetSecond.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvSecond.setTextColor(Color.BLUE);
                tvSecond.setTextSize(20);
            }
        });

        btnResetFirst.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvFirst.setTextColor(Color.parseColor("#333333"));
                tvFirst.setTextSize(16);
            }
        });

        btnResetSecond.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvSecond.setTextColor(Color.parseColor("#333333"));
                tvSecond.setTextSize(1);
            }
        });
    }
}