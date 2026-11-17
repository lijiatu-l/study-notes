package com.example.d0403_viewpager_2_linearlayout;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ViewPager viewPager = findViewById(R.id.viewPager);

        // 准备数据
        String[] titles = {"风", "雅", "颂"};
        int[] imgs = {R.drawable.feng, R.drawable.ya, R.drawable.song};

        List<View> viewList = new ArrayList<>();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (int i = 0; i < 3; i++) {
            View pageView = inflater.inflate(R.layout.page_item, null);
            TextView tv = pageView.findViewById(R.id.tv_title);
            ImageView iv = pageView.findViewById(R.id.iv_img);
            tv.setText(titles[i]);
            iv.setImageResource(imgs[i]);
            viewList.add(pageView);
        }

        MyPagerAdapter adapter = new MyPagerAdapter(viewList);
        viewPager.setAdapter(adapter);
    }
}
