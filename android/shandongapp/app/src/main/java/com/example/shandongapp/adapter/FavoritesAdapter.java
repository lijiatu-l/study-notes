package com.example.shandongapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shandongapp.R;
import com.example.shandongapp.model.ContentItem;

import java.util.List;

/** 收藏列表适配器，支持打开详情和单行取消收藏。 */
public class FavoritesAdapter extends RecyclerView.Adapter<FavoritesAdapter.FavoriteViewHolder> {
    public interface FavoriteListener {
        void onOpen(ContentItem item);
        void onRemove(ContentItem item, int position);
    }

    private final List<ContentItem> items;
    private final FavoriteListener listener;

    public FavoritesAdapter(List<ContentItem> items, FavoriteListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public FavoriteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new FavoriteViewHolder(LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_favorite, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull FavoriteViewHolder holder, int position) {
        ContentItem item = items.get(position);
        holder.title.setText(item.getTitle());
        holder.summary.setText(item.getSummary());
        holder.type.setText(item.getItemType().equals(ContentItem.TYPE_SPOT)
                ? R.string.favorite_type_spot : R.string.favorite_type_food);
        int imageRes = holder.image.getResources().getIdentifier(item.getImage(),
                "drawable", holder.image.getContext().getPackageName());
        holder.image.setImageResource(imageRes != 0 ? imageRes : R.drawable.ic_image_placeholder);
        holder.image.setContentDescription(item.getTitle());
        holder.itemView.setOnClickListener(v -> listener.onOpen(item));
        holder.remove.setOnClickListener(v -> {
            int current = holder.getBindingAdapterPosition();
            if (current != RecyclerView.NO_POSITION) {
                listener.onRemove(items.get(current), current);
            }
        });
    }

    public void removeAt(int position) {
        if (position >= 0 && position < items.size()) {
            items.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, items.size() - position);
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class FavoriteViewHolder extends RecyclerView.ViewHolder {
        final ImageView image;
        final TextView title;
        final TextView summary;
        final TextView type;
        final ImageButton remove;

        FavoriteViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.iv_favorite_image);
            title = itemView.findViewById(R.id.tv_favorite_title);
            summary = itemView.findViewById(R.id.tv_favorite_summary);
            type = itemView.findViewById(R.id.tv_favorite_type);
            remove = itemView.findViewById(R.id.btn_remove_favorite);
        }
    }
}
