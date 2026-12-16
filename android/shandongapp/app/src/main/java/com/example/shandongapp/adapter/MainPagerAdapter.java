package com.example.shandongapp.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.shandongapp.fragment.FoodListFragment;
import com.example.shandongapp.fragment.HomeFragment;
import com.example.shandongapp.fragment.ProfileFragment;
import com.example.shandongapp.fragment.SpotListFragment;

/** 主页四个 Tab 的页面适配器。 */
public class MainPagerAdapter extends FragmentStateAdapter {
    public MainPagerAdapter(@NonNull FragmentActivity activity) {
        super(activity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 1:
                return new SpotListFragment();
            case 2:
                return new FoodListFragment();
            case 3:
                return new ProfileFragment();
            default:
                return new HomeFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 4;
    }
}
