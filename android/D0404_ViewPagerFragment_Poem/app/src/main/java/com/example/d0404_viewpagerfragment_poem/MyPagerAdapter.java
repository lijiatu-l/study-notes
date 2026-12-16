package com.example.d0404_viewpagerfragment_poem;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import java.util.List;

public class MyPagerAdapter extends FragmentStatePagerAdapter {

    private List<Fragment> fragmentList;

    public MyPagerAdapter(@NonNull FragmentManager fm, List<Fragment> fragmentList) {
        // 建议传入 BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT，只让当前可见的 Fragment 处于 Resume 状态
        super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
        this.fragmentList = fragmentList;
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        return fragmentList.get(position);
    }

    @Override
    public int getCount() {
        return fragmentList.size();
    }
}