package com.example.shandongapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shandongapp.R;

import java.util.Arrays;
import java.util.List;

/** 首页三张文化 Banner，全部使用本地矢量图。 */
public class BannerAdapter extends RecyclerView.Adapter<BannerAdapter.BannerViewHolder> {
    private final List<BannerItem> banners = Arrays.asList(
            new BannerItem(R.drawable.spot_taishan, R.string.banner_taishan_title,
                    R.string.banner_taishan_subtitle),
            new BannerItem(R.drawable.spot_zhanqiao, R.string.banner_qingdao_title,
                    R.string.banner_qingdao_subtitle),
            new BannerItem(R.drawable.spot_qufu, R.string.banner_culture_title,
                    R.string.banner_culture_subtitle)
    );

    @NonNull
    @Override
    public BannerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_banner, parent, false);
        return new BannerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BannerViewHolder holder, int position) {
        BannerItem item = banners.get(position);
        holder.image.setImageResource(item.imageRes);
        holder.image.setContentDescription(holder.title.getContext().getString(item.titleRes));
        holder.title.setText(item.titleRes);
        holder.subtitle.setText(item.subtitleRes);
    }

    @Override
    public int getItemCount() {
        return banners.size();
    }

    static class BannerViewHolder extends RecyclerView.ViewHolder {
        final ImageView image;
        final TextView title;
        final TextView subtitle;

        BannerViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.iv_banner);
            title = itemView.findViewById(R.id.tv_banner_title);
            subtitle = itemView.findViewById(R.id.tv_banner_subtitle);
        }
    }

    private static class BannerItem {
        final int imageRes;
        final int titleRes;
        final int subtitleRes;

        BannerItem(int imageRes, int titleRes, int subtitleRes) {
            this.imageRes = imageRes;
            this.titleRes = titleRes;
            this.subtitleRes = subtitleRes;
        }
    }
}
