package com.example.d0404_recyclerview;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvFruit;
    private List<Fruit> fruits = new ArrayList<>();

    // 原始基础数据
    private List<Fruit> fruitList = new ArrayList<Fruit>() {
        {
            // 这里暂时用系统的图标代替，你如果有图片，请换成 R.drawable.你的图片名
            add(new Fruit("苹果", R.drawable.apple));
            add(new Fruit("香蕉", R.drawable.banana));
            add(new Fruit("橘子", R.drawable.orange));
            add(new Fruit("西瓜", R.drawable.watermelon));
            add(new Fruit("香蕉", R.drawable.banana));
            add(new Fruit("苹果", R.drawable.apple));
            add(new Fruit("香蕉", R.drawable.banana));
            add(new Fruit("橘子", R.drawable.orange));
            add(new Fruit("西瓜", R.drawable.watermelon));
            add(new Fruit("香蕉", R.drawable.banana));
            add(new Fruit("苹果", R.drawable.apple));
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initData(); // 1. 初始化数据
        initView(); // 2. 初始化视图
    }

    private void initData() {
        fruits.clear();
        Random random = new Random();
        // 循环 50 次，随机抽取
        for (int i = 0; i < 50; i++) {
            fruits.add(fruitList.get(random.nextInt(fruitList.size())));
        }
    }

    private void initView() {
        rvFruit = findViewById(R.id.rv_fruit);

        // 设置布局管理器
        rvFruit.setLayoutManager(new LinearLayoutManager(this));

        // 设置分割线
        rvFruit.addItemDecoration(new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));

        // 设置适配器
        FruitAdapter adapter = new FruitAdapter(fruits);
        rvFruit.setAdapter(adapter);

        // 教材图5：MainActivity 中调用点击事件
        adapter.setOnItemClickListener(new FruitAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(View view, int position) {
                Fruit fruit = fruits.get(position);
                Toast.makeText(MainActivity.this,
                        "点击了第" + (position + 1) + "行的" + fruit.getName(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}