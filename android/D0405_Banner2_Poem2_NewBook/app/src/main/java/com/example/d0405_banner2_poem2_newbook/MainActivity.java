package com.example.d0405_banner2_poem2_newbook;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MainAdapter adapter;
    private List<Poem> poemList;
    private int[] bannerImages = {R.drawable.jinyesi, R.drawable.jiangxue, R.drawable.feng}; // 替换成你自己的图片名

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        initData();

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MainAdapter(poemList, bannerImages);
        recyclerView.setAdapter(adapter);
    }

    private void initData() {
        poemList = new ArrayList<>();
        poemList.add(new Poem("《静夜思》", "唐・李白", "床前明月光，疑是地上霜。\n举头望明月，低头思故乡。"));
        poemList.add(new Poem("《江雪》", "唐・柳宗元", "千山鸟飞绝，万径人踪灭。\n孤舟蓑笠翁，独钓寒江雪。"));
        poemList.add(new Poem("《枫桥夜泊》", "唐・张继", "月落乌啼霜满天，江枫渔火对愁眠。\n姑苏城外寒山寺，夜半钟声到客船。"));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (adapter != null) {
            adapter.stopAutoScroll();
        }
    }
}