package com.example.shandongapp.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.shandongapp.FavoritesActivity;
import com.example.shandongapp.LoginActivity;
import com.example.shandongapp.R;
import com.example.shandongapp.SettingsActivity;
import com.example.shandongapp.data.DatabaseHelper;
import com.example.shandongapp.util.SessionManager;

/** 我的页面：用户信息、收藏入口、设置与退出登录。 */
public class ProfileFragment extends Fragment {
    private SessionManager session;
    private TextView favoriteCount;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        session = new SessionManager(requireContext());
        ((TextView) view.findViewById(R.id.tv_profile_username)).setText(session.getUsername());
        favoriteCount = view.findViewById(R.id.tv_profile_favorite_count);

        view.findViewById(R.id.btn_profile_favorites).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), FavoritesActivity.class)));
        view.findViewById(R.id.btn_profile_settings).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), SettingsActivity.class)));
        view.findViewById(R.id.btn_profile_logout).setOnClickListener(v -> logout());
    }

    @Override
    public void onResume() {
        super.onResume();
        if (favoriteCount != null && session != null) {
            int count = DatabaseHelper.getInstance(requireContext())
                    .getFavorites(session.getUserId()).size();
            favoriteCount.setText(getString(R.string.favorites_count, count));
        }
    }

    private void logout() {
        session.logout();
        Intent intent = new Intent(requireContext(), LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        requireActivity().finish();
    }
}
