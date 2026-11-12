package com.example.d0401_recyclerview6_peom;


import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FengActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feng);

        String[] poemNames = {
                "《魏风.硕鼠》", "《魏风.伐檀》", "《鄘风.相鼠》",
                "《邶风.式微》", "《秦风.无衣》", "《周南.关雎》"
        };

        int[] poemIcons = {
                R.drawable.shuoshu, R.drawable.fatan, R.drawable.xiangshu,
                R.drawable.shiwei, R.drawable.wuyi, R.drawable.guanju
        };

        ListView listView = findViewById(R.id.list_view_poem);
        MyPoemAdapter adapter = new MyPoemAdapter(this, poemNames, poemIcons);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String clickedName = poemNames[position];
                Toast.makeText(FengActivity.this, "欢迎学习 " + clickedName, Toast.LENGTH_SHORT).show();
            }
        });
    }
}