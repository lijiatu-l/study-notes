package com.example.d0305_toolbar;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. 找到 Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);

        // 2. 将其设置为系统的 ActionBar
        setSupportActionBar(toolbar);

        // 3. 设置导航图标（返回箭头）的点击事件
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 处理返回逻辑，比如结束当前 Activity
                finish();
            }
        });
    }
}