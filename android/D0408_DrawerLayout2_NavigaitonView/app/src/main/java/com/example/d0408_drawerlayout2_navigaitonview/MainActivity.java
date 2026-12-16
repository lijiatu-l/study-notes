package com.example.d0408_drawerlayout2_navigaitonview;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private TextView tvTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.drawerLayout);
        tvTitle = findViewById(R.id.tvTitle);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);
        NavigationView navigationView = findViewById(R.id.navigationView);

        // 获取左上角菜单按钮
        TextView btnMenu = findViewById(R.id.btnMenu);

        loadFragment(0);

        btnMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    drawerLayout.openDrawer(GravityCompat.START);
                }
            }
        });
        // ====================================================================

        // 底部导航点击事件
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_feng) {
                loadFragment(0);
                return true;
            } else if (id == R.id.nav_ya) {
                loadFragment(1);
                return true;
            } else if (id == R.id.nav_song) {
                loadFragment(2);
                return true;
            }
            return false;
        });

        // 侧滑菜单点击事件
        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                Toast.makeText(MainActivity.this, "点击了首页", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_info) {
                Toast.makeText(MainActivity.this, "点击了学习信息", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_test) {
                Toast.makeText(MainActivity.this, "点击了测试信息", Toast.LENGTH_SHORT).show();
            }
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        // 处理物理返回键（关闭侧滑菜单）
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    private void loadFragment(int type) {
        String textFeng = "风是不受限制的绿色地方音乐。《风》诗集来自15个诸侯国，从周南、召南、邶、卫、王、郑、齐、魏、唐、秦、陈、桧、曹、豳等地区采集的土风歌谣，共160篇。十五国风保存了不少劳动人民的口头创作，这些诗歌表达了劳动人民的思想感情和他们对社会生活的认识，同时也显示了劳动人民的艺术创造才能。十五国风是《诗经》的精华，是我国古代文艺宝库中晶莹的珠宝。";
        String textYa = "雅是周王朝统治地区的音乐，即所谓正声雅乐。《雅》诗是宫廷宴享或朝会时的乐歌，按音乐的不同又分为《大雅》31篇，《小雅》74篇，共105篇。除《小雅》中有少量民歌外，大部分是贵族文人的作品。";
        String textSong = "颂是宗庙祭祀的舞曲歌辞，内容多是歌颂祖先的功业的。《颂》诗又分为《周颂》31篇，《鲁颂》4篇，《商颂》5篇，共40篇，全部是贵族文人的作品。从时间上看，《周颂》和《大雅》的大部分产生在西周初期；《大雅》的小部分和《小雅》的大部分产生在西周后期至东迁时；《国风》的大部分和《鲁颂》、《商颂》产生于春秋时期。";

        Fragment fragment;

        if (type == 0) {
            fragment = PoemFragment.newInstance("风", textFeng, R.drawable.feng);
            tvTitle.setText("风");
        } else if (type == 1) {
            fragment = PoemFragment.newInstance("雅", textYa, R.drawable.ya);
            tvTitle.setText("雅");
        } else {
            fragment = PoemFragment.newInstance("颂", textSong, R.drawable.song);
            tvTitle.setText("颂");
        }

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}