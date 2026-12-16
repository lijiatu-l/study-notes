package com.example.shandongapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shandongapp.adapter.FavoritesAdapter;
import com.example.shandongapp.data.DatabaseHelper;
import com.example.shandongapp.model.ContentItem;
import com.example.shandongapp.util.DetailNavigator;
import com.example.shandongapp.util.InsetsHelper;
import com.example.shandongapp.util.SessionManager;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.ArrayList;
import java.util.List;

/** 当前用户的收藏列表，可直接取消收藏或重新进入详情。 */
public class FavoritesActivity extends AppCompatActivity {
    private final List<ContentItem> favoriteItems = new ArrayList<>();
    private DatabaseHelper database;
    private SessionManager session;
    private FavoritesAdapter adapter;
    private View emptyView;
    private TextView countView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        session = new SessionManager(this);
        if (!session.isLoggedIn()) {
            Toast.makeText(this, R.string.login_before_favorite, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        setContentView(R.layout.activity_favorites);
        InsetsHelper.applySystemBars(findViewById(R.id.root_favorites));
        database = DatabaseHelper.getInstance(this);

        MaterialToolbar toolbar = findViewById(R.id.favorites_toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());
        emptyView = findViewById(R.id.tv_empty_favorites);
        countView = findViewById(R.id.tv_favorites_count);
        RecyclerView recyclerView = findViewById(R.id.rv_favorites);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new FavoritesAdapter(favoriteItems, new FavoritesAdapter.FavoriteListener() {
            @Override
            public void onOpen(ContentItem item) {
                DetailNavigator.open(FavoritesActivity.this, item);
            }

            @Override
            public void onRemove(ContentItem item, int position) {
                if (database.removeFavorite(session.getUserId(), item.getItemType(), item.getId())) {
                    adapter.removeAt(position);
                    updateEmptyState();
                    Toast.makeText(FavoritesActivity.this,
                            R.string.favorite_removed, Toast.LENGTH_SHORT).show();
                }
            }
        });
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (database != null && session.isLoggedIn()) {
            favoriteItems.clear();
            favoriteItems.addAll(database.getFavorites(session.getUserId()));
            if (adapter != null) adapter.notifyDataSetChanged();
            updateEmptyState();
        }
    }

    private void updateEmptyState() {
        if (emptyView == null) return;
        emptyView.setVisibility(favoriteItems.isEmpty() ? View.VISIBLE : View.GONE);
        countView.setText(getString(R.string.favorites_count, favoriteItems.size()));
    }
}
