package com.example.d0800_multimedia;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btn_audio).setOnClickListener(v -> jumpTo("audio"));
        findViewById(R.id.btn_video).setOnClickListener(v -> jumpTo("video"));
        findViewById(R.id.btn_frame).setOnClickListener(v -> jumpTo("frame"));
        findViewById(R.id.btn_translate).setOnClickListener(v -> jumpTo("translate"));
        findViewById(R.id.btn_scale).setOnClickListener(v -> jumpTo("scale"));
        findViewById(R.id.btn_rotate).setOnClickListener(v -> jumpTo("rotate"));
        findViewById(R.id.btn_alpha).setOnClickListener(v -> jumpTo("alpha"));
        findViewById(R.id.btn_combine).setOnClickListener(v -> jumpTo("combine"));
    }

    private void jumpTo(String type) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra("MEDIA_TYPE", type);
        startActivity(intent);
    }
}
