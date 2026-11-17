package com.example.d0402_fragment2_fourseason;


import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnSpring = findViewById(R.id.btn_spring);
        Button btnSummer = findViewById(R.id.btn_summer);
        Button btnAutumn = findViewById(R.id.btn_autumn);
        Button btnWinter = findViewById(R.id.btn_winter);

        // 春
        btnSpring.setOnClickListener(v -> switchFragment(R.drawable.chun));
        // 夏
        btnSummer.setOnClickListener(v -> switchFragment(R.drawable.xia));
        // 秋
        btnAutumn.setOnClickListener(v -> switchFragment(R.drawable.qiu));
        // 冬
        btnWinter.setOnClickListener(v -> switchFragment(R.drawable.dong));

        // 默认打开春天
        switchFragment(R.drawable.chun);
    }

    private void switchFragment(int resId) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.fl_container, new SeasonFragment(resId));
        ft.commit();
    }
}
