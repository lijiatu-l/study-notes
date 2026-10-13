package com.example.d0203;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    private ImageView ivPhoto;
    private int[] imgIds = new int[]{R.drawable.image1, R.drawable.image2,};
    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.linearlayout);

        // 获取 ImageView、Button 对象
        ivPhoto = findViewById(R.id.iv_pic);
        Button btnPrevious = findViewById(R.id.btn_previous);
        Button btnNext = findViewById(R.id.btn_next);

        // 设置按钮的监听器
        btnPrevious.setOnClickListener(this);
        btnNext.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btn_previous) {
            currentIndex--;
            if (currentIndex < 0) {
                currentIndex = imgIds.length - 1;
            }
        } else if (id == R.id.btn_next) {
            currentIndex++;
            if (currentIndex == imgIds.length) {
                currentIndex = 0;
            }
        }
        ivPhoto.setImageResource(imgIds[currentIndex]);
    }
}