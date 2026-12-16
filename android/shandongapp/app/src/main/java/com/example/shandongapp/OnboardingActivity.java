package com.example.shandongapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.example.shandongapp.adapter.OnboardingAdapter;
import com.example.shandongapp.util.InsetsHelper;
import com.example.shandongapp.util.SessionManager;

/** 首次启动展示的三页引导，完成后不再自动出现。 */
public class OnboardingActivity extends AppCompatActivity {
    private ViewPager2 viewPager;
    private LinearLayout dotsLayout;
    private Button nextButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);
        InsetsHelper.applySystemBars(findViewById(R.id.root_onboarding));

        SessionManager session = new SessionManager(this);
        viewPager = findViewById(R.id.vp_onboarding);
        dotsLayout = findViewById(R.id.layout_dots);
        nextButton = findViewById(R.id.btn_next);
        TextView skip = findViewById(R.id.tv_skip);

        viewPager.setAdapter(new OnboardingAdapter());
        viewPager.setPageTransformer((page, position) -> {
            // 页面临近离开时轻微缩放并淡出，保证切换流畅而不过度晃动。
            float distance = Math.min(1f, Math.abs(position));
            page.setAlpha(1f - distance * 0.35f);
            page.setScaleX(1f - distance * 0.06f);
            page.setScaleY(1f - distance * 0.06f);
            page.setTranslationX(-position * page.getWidth() * 0.08f);
        });
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                updateDots(position);
                nextButton.setText(position == 2 ? R.string.start_now : R.string.next_page);
            }
        });

        buildDots();
        nextButton.setOnClickListener(v -> {
            if (viewPager.getCurrentItem() == 2) {
                finishOnboarding();
            } else {
                viewPager.setCurrentItem(viewPager.getCurrentItem() + 1, true);
            }
        });
        skip.setOnClickListener(v -> finishOnboarding());
    }

    private void buildDots() {
        dotsLayout.removeAllViews();
        for (int i = 0; i < 3; i++) {
            View dot = new View(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            params.setMargins(6, 0, 6, 0);
            dot.setLayoutParams(params);
            dotsLayout.addView(dot);
        }
        updateDots(0);
    }

    private void updateDots(int selected) {
        for (int i = 0; i < dotsLayout.getChildCount(); i++) {
            View dot = dotsLayout.getChildAt(i);
            dot.setBackground(ContextCompat.getDrawable(this,
                    i == selected ? R.drawable.bg_dot_active : R.drawable.bg_dot_inactive));
        }
    }

    private void finishOnboarding() {
        new SessionManager(this).setOnboardingSeen(true);
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }
}
