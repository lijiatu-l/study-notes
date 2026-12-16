package com.example.shandongapp.fragment;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.example.shandongapp.MainActivity;
import com.example.shandongapp.R;
import com.example.shandongapp.adapter.BannerAdapter;
import com.example.shandongapp.util.SessionManager;

/** 首页：文化 Banner、景点/美食快捷入口和齐鲁文化卡片。 */
public class HomeFragment extends Fragment {
    private static final long BANNER_INTERVAL = 3600L;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private ViewPager2 bannerPager;
    private final Runnable bannerRunnable = new Runnable() {
        @Override
        public void run() {
            if (bannerPager != null && bannerPager.getAdapter() != null) {
                int next = (bannerPager.getCurrentItem() + 1)
                        % bannerPager.getAdapter().getItemCount();
                bannerPager.setCurrentItem(next, true);
                handler.postDelayed(this, BANNER_INTERVAL);
            }
        }
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        TextView greeting = view.findViewById(R.id.tv_home_greeting);
        greeting.setText(getString(R.string.home_greeting,
                new SessionManager(requireContext()).getUsername()));

        bannerPager = view.findViewById(R.id.vp_banner);
        TextView indicator = view.findViewById(R.id.tv_banner_indicator);
        bannerPager.setAdapter(new BannerAdapter());
        bannerPager.setPageTransformer((page, position) -> {
            // 相邻页交叉淡化，形成轻量的 Banner 淡入淡出效果。
            float alpha = Math.max(0f, 1f - Math.abs(position));
            page.setAlpha(alpha);
            page.setScaleX(0.96f + alpha * 0.04f);
            page.setScaleY(0.96f + alpha * 0.04f);
        });
        bannerPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                indicator.setText(getString(R.string.banner_indicator, position + 1, 3));
            }
        });

        view.findViewById(R.id.card_open_spots).setOnClickListener(v -> openMainTab(1));
        view.findViewById(R.id.card_open_foods).setOnClickListener(v -> openMainTab(2));
    }

    private void openMainTab(int tab) {
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).setCurrentTab(tab);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        handler.removeCallbacks(bannerRunnable);
        handler.postDelayed(bannerRunnable, BANNER_INTERVAL);
    }

    @Override
    public void onPause() {
        handler.removeCallbacks(bannerRunnable);
        super.onPause();
    }

    @Override
    public void onDestroyView() {
        handler.removeCallbacks(bannerRunnable);
        bannerPager = null;
        super.onDestroyView();
    }
}
