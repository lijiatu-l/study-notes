package com.example.shandongapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shandongapp.adapter.ContentAdapter;
import com.example.shandongapp.data.DatabaseHelper;
import com.example.shandongapp.model.ContentItem;
import com.example.shandongapp.util.DetailNavigator;
import com.example.shandongapp.util.InsetsHelper;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.Collections;
import java.util.List;

/**
 * 搜索页：在 SQLite 中按关键字联合检索景点和美食，结果点击直接进入详情。
 */
public class SearchActivity extends AppCompatActivity {
    private DatabaseHelper database;
    private ContentAdapter adapter;
    private TextView emptyView;
    private final List<ContentItem> results = new java.util.ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search);
        InsetsHelper.applySystemBars(findViewById(R.id.root_search));
        database = DatabaseHelper.getInstance(this);

        MaterialToolbar toolbar = findViewById(R.id.search_toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        EditText input = findViewById(R.id.et_search_input);
        emptyView = findViewById(R.id.tv_search_empty);

        RecyclerView recyclerView = findViewById(R.id.rv_search_results);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ContentAdapter(results, item -> DetailNavigator.open(this, item));
        recyclerView.setAdapter(adapter);

        input.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                search(s.toString().trim());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // 进入时展示全部内容，方便浏览。
        search("");
    }

    private void search(String keyword) {
        results.clear();
        List<ContentItem> found = keyword.isEmpty()
                ? allItems()
                : database.searchItems(keyword);
        results.addAll(found);
        adapter.notifyDataSetChanged();
        emptyView.setVisibility(results.isEmpty() ? android.view.View.VISIBLE : android.view.View.GONE);
        emptyView.setText(keyword.isEmpty()
                ? getString(R.string.search_empty_all)
                : getString(R.string.search_no_result, keyword));
    }

    private List<ContentItem> allItems() {
        List<ContentItem> all = new java.util.ArrayList<>();
        all.addAll(database.getSpots());
        all.addAll(database.getFoods());
        Collections.shuffle(all);
        return all;
    }
}
