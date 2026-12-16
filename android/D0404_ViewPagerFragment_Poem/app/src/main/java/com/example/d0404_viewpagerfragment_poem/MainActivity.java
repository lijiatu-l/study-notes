package com.example.d0404_viewpagerfragment_poem;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ViewPager viewPager;
    private List<Fragment> fragmentList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewPager = findViewById(R.id.viewPager);
        initData();
        initViewPager();
    }
    private void initData() {
        fragmentList = new ArrayList<>();

        String contentFeng = "风是不受限制的绿色地方音乐。《风》诗集来自15个诸侯国，从周南、召南、邶、卫、王、郑、齐、魏、唐、秦、陈、桧、曹、豳等地区采集的土风歌谣，共160篇。十五国风保存了不少劳动人民的口头创作，这些诗歌表达了劳动人民的思想感情和他们对社会生活的认识，同时也显示了劳动人民的艺术创造才能。十五国风是《诗经》的精华，是我国古代文艺宝库中晶莹的珠宝。";

        String contentYa = "雅是周王朝统治地区的音乐，即所谓正声雅乐。《雅》诗是宫廷宴享或朝会时的乐歌，按音乐的不同又分为《大雅》31篇，《小雅》74篇，共105篇。除《小雅》中有少量民歌外，大部分是贵族文人的作品。";

        String contentSong = "颂是宗庙祭祀的舞曲歌辞，内容多是歌颂祖先的功业的。《颂》诗又分为《周颂》31篇，《鲁颂》4篇，《商颂》5篇，共40篇，全部是贵族文人的作品。从时间上看，《周颂》和《大雅》的大部分产生在西周初期；《大雅》的小部分和《小雅》的大部分产生在西周后期至东迁时；《国风》的大部分和《鲁颂》、《商颂》产生于春秋时期。";

        // 添加 Fragment 到集合
        fragmentList.add(PoemFragment.newInstance("风", contentFeng, R.drawable.feng)); // 替换为你的图片
        fragmentList.add(PoemFragment.newInstance("雅", contentYa, R.drawable.ya));     // 替换为你的图片
        fragmentList.add(PoemFragment.newInstance("颂", contentSong, R.drawable.song)); // 替换为你的图片
    }

    // 设置适配器
    private void initViewPager() {
        MyPagerAdapter adapter = new MyPagerAdapter(getSupportFragmentManager(), fragmentList);
        viewPager.setAdapter(adapter);
    }
}