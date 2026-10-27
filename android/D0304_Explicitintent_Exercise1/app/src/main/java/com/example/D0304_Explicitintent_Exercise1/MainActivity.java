package com.example.D0304_Explicitintent_Exercise1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

import com.example.d0304_explicitintent_exercise1.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // 跳转风
    public void jumpToFeng(View view) {
        Intent intent = new Intent(MainActivity.this, FengActivity.class);
        startActivity(intent);
    }

    // 跳转雅
    public void jumpToYa(View view) {
        Intent intent = new Intent(MainActivity.this, YaActivity.class);
        startActivity(intent);
    }

    // 跳转颂
    public void jumpToSong(View view) {
        Intent intent = new Intent(MainActivity.this, SongActivity.class);
        startActivity(intent);
    }
}