package com.example.shandongapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shandongapp.R;
import com.example.shandongapp.model.ContentItem;

import java.util.List;

/** 景点、美食共用列表适配器，图片直接读取本地 drawable。 */
public class ContentAdapter extends RecyclerView.Adapter<ContentAdapter.ContentViewHolder> {
    public interface OnContentClickListener {
        void onContentClick(ContentItem item);
    }

    private final List<ContentItem> items;
    private final OnContentClickListener listener;

    public ContentAdapter(List<ContentItem> items, OnContentClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ContentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_content, parent, false);
        return new ContentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContentViewHolder holder, int position) {
        ContentItem item = items.get(position);
        holder.title.setText(item.getTitle());
        holder.summary.setText(item.getSummary());
        holder.tags.setText(item.getTags().replace(",", " · "));
        holder.image.setContentDescription(item.getTitle());

        int imageRes = holder.image.getResources().getIdentifier(item.getImage(),
                "drawable", holder.image.getContext().getPackageName());
        holder.image.setImageResource(imageRes != 0 ? imageRes : R.drawable.ic_image_placeholder);
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onContentClick(item);
        });
    }

    @Override
    public int getItemCount() {
        return items == null ? 0 : items.size();
    }

    static class ContentViewHolder extends RecyclerView.ViewHolder {
        final ImageView image;
        final TextView title;
        final TextView summary;
        final TextView tags;

        ContentViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.iv_content_image);
            title = itemView.findViewById(R.id.tv_content_title);
            summary = itemView.findViewById(R.id.tv_content_summary);
            tags = itemView.findViewById(R.id.tv_content_tags);
        }
    }
}
