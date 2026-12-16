package com.example.shandongapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager2.widget.ViewPager2;

import com.example.shandongapp.adapter.MainPagerAdapter;
import com.example.shandongapp.data.DatabaseHelper;
import com.example.shandongapp.util.InsetsHelper;
import com.example.shandongapp.util.MusicManager;
import com.example.shandongapp.util.SessionManager;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;

/** 启动路由、四 Tab 主页与文化主题侧滑菜单。 */
public class MainActivity extends AppCompatActivity {
    private SessionManager session;
    private ViewPager2 mainPager;
    private BottomNavigationView bottomNavigation;
    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        session = new SessionManager(this);
        DatabaseHelper.getInstance(this).getWritableDatabase();

        if (!session.isOnboardingSeen()) {
            routeTo(OnboardingActivity.class);
            return;
        }
        if (!session.isLoggedIn()) {
            routeTo(LoginActivity.class);
            return;
        }

        setContentView(R.layout.activity_main);
        InsetsHelper.applySystemBars(findViewById(R.id.main));
        setupMainPages();
        setupDrawer();
        setupToolbarMenu();
        setupBackPressed();
    }

    private void setupMainPages() {
        mainPager = findViewById(R.id.vp_main);
        bottomNavigation = findViewById(R.id.bottom_navigation);
        mainPager.setAdapter(new MainPagerAdapter(this));
        mainPager.setOffscreenPageLimit(3);
        mainPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                bottomNavigation.getMenu().getItem(position).setChecked(true);
            }
        });
        bottomNavigation.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) setCurrentTab(0);
            else if (itemId == R.id.nav_spots) setCurrentTab(1);
            else if (itemId == R.id.nav_foods) setCurrentTab(2);
            else if (itemId == R.id.nav_profile) setCurrentTab(3);
            return true;
        });
    }

    private void setupDrawer() {
        drawerLayout = findViewById(R.id.main);
        NavigationView navigationView = findViewById(R.id.navigation_view);
        MaterialToolbar toolbar = findViewById(R.id.main_toolbar);
        toolbar.setNavigationIcon(R.drawable.ic_menu);
        toolbar.setNavigationOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));

        View header = navigationView.getHeaderView(0);
        TextView username = header.findViewById(R.id.tv_drawer_username);
        username.setText(session.getUsername());
        header.setOnClickListener(v -> {
            setCurrentTab(3);
            drawerLayout.closeDrawer(GravityCompat.START);
        });

        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.drawer_login) {
                startActivity(new Intent(this, LoginActivity.class));
            } else if (id == R.id.drawer_register) {
                startActivity(new Intent(this, RegisterActivity.class));
            } else if (id == R.id.drawer_search) {
                startActivity(new Intent(this, SearchActivity.class));
            } else if (id == R.id.drawer_favorites) {
                if (session.isLoggedIn()) {
                    startActivity(new Intent(this, FavoritesActivity.class));
                } else {
                    Toast.makeText(this, R.string.login_before_favorite, Toast.LENGTH_SHORT).show();
                }
            } else if (id == R.id.drawer_video) {
                startActivity(new Intent(this, VideoActivity.class));
            } else if (id == R.id.drawer_settings) {
                startActivity(new Intent(this, SettingsActivity.class));
            } else if (id == R.id.drawer_about) {
                showAboutDialog();
            }
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });
    }

    /** 顶部 Toolbar 菜单：搜索与演示视频，作为侧滑菜单的快捷补充。 */
    private void setupToolbarMenu() {
        MaterialToolbar toolbar = findViewById(R.id.main_toolbar);
        toolbar.inflateMenu(R.menu.main_menu);
        toolbar.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.action_search) {
                startActivity(new Intent(this, SearchActivity.class));
                return true;
            } else if (id == R.id.action_video) {
                startActivity(new Intent(this, VideoActivity.class));
                return true;
            }
            return false;
        });
    }

    private void showAboutDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.about_title)
                .setMessage(R.string.about_message)
                .setPositiveButton(R.string.i_know, null)
                .show();
    }

    private void setupBackPressed() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else if (mainPager.getCurrentItem() != 0) {
                    setCurrentTab(0);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    public void setCurrentTab(int position) {
        if (mainPager != null && mainPager.getCurrentItem() != position) {
            mainPager.setCurrentItem(position, true);
        }
    }

    private void routeTo(Class<?> destination) {
        Intent intent = new Intent(this, destination);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // 进入主页时按设置开关恢复背景音乐。
        MusicManager.getInstance(this).start();
    }

    @Override
    protected void onStop() {
        super.onStop();
        MusicManager.getInstance(this).pause();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        MusicManager.getInstance(this).release();
    }
}
