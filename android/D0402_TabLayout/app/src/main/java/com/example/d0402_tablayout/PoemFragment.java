package com.example.d0402_tablayout;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class PoemFragment extends Fragment {

    private static final String ARG_TITLE = "title";
    private static final String ARG_CONTENT = "content";
    private static final String ARG_IMAGE_RES = "image_res";

    public static PoemFragment newInstance(String title, String content, int imageResId) {
        PoemFragment fragment = new PoemFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TITLE, title);
        args.putString(ARG_CONTENT, content);
        args.putInt(ARG_IMAGE_RES, imageResId);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_poem, container, false);

        ImageView ivPoem = view.findViewById(R.id.iv_poem);
        TextView tvTitle = view.findViewById(R.id.tv_title);
        TextView tvContent = view.findViewById(R.id.tv_content);

        if (getArguments() != null) {
            String title = getArguments().getString(ARG_TITLE);
            String content = getArguments().getString(ARG_CONTENT);
            int imageResId = getArguments().getInt(ARG_IMAGE_RES);

            tvTitle.setText(title);
            tvContent.setText(content);
            // 注意：如果你的图片名不叫 img_feng 等，请在此处替换成你真实的 R.drawable.xxx
            ivPoem.setImageResource(imageResId);
        }

        return view;
    }
}