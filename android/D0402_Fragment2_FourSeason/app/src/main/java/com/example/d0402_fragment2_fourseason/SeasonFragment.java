package com.example.d0402_fragment2_fourseason;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class SeasonFragment extends Fragment {
    // 接收图片资源id
    private int imgId;

    public SeasonFragment(int imgId) {
        this.imgId = imgId;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_season, container, false);
        ImageView iv = view.findViewById(R.id.iv_season);
        iv.setImageResource(imgId);
        return view;
    }
}
