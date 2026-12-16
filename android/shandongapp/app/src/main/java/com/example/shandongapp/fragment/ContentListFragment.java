package com.example.shandongapp.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shandongapp.R;
import com.example.shandongapp.adapter.ContentAdapter;
import com.example.shandongapp.data.DatabaseHelper;
import com.example.shandongapp.model.ContentItem;
import com.example.shandongapp.util.DetailNavigator;

import java.util.List;

/** 景点与美食列表的共同实现，数据直接由 SQLite 查询。 */
public abstract class ContentListFragment extends Fragment {
    protected abstract String getItemType();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_content_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        boolean isSpot = ContentItem.TYPE_SPOT.equals(getItemType());
        TextView title = view.findViewById(R.id.tv_list_title);
        TextView subtitle = view.findViewById(R.id.tv_list_subtitle);
        TextView count = view.findViewById(R.id.tv_list_count);
        TextView empty = view.findViewById(R.id.tv_empty_list);
        RecyclerView recyclerView = view.findViewById(R.id.rv_content);

        title.setText(isSpot ? R.string.spots_title : R.string.foods_title);
        subtitle.setText(isSpot ? R.string.spots_subtitle : R.string.foods_subtitle);
        List<ContentItem> items = isSpot
                ? DatabaseHelper.getInstance(requireContext()).getSpots()
                : DatabaseHelper.getInstance(requireContext()).getFoods();
        count.setText(getString(R.string.content_count, items.size()));
        empty.setVisibility(items.isEmpty() ? View.VISIBLE : View.GONE);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setHasFixedSize(true);
        ContentAdapter adapter = new ContentAdapter(items,
                item -> DetailNavigator.open(requireContext(), item));
        recyclerView.setAdapter(adapter);
    }
}
