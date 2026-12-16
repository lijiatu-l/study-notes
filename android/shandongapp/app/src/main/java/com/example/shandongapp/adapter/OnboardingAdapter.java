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

/** 三页文化引导内容，使用 ViewHolder 避免重复查找控件。 */
public class OnboardingAdapter extends RecyclerView.Adapter<OnboardingAdapter.PageViewHolder> {
    private final List<OnboardingPage> pages = Arrays.asList(
            new OnboardingPage(R.drawable.guide_culture, R.string.guide_culture_title,
                    R.string.guide_culture_desc, R.string.guide_culture_eyebrow),
            new OnboardingPage(R.drawable.guide_scenery, R.string.guide_scenery_title,
                    R.string.guide_scenery_desc, R.string.guide_scenery_eyebrow),
            new OnboardingPage(R.drawable.guide_food, R.string.guide_food_title,
                    R.string.guide_food_desc, R.string.guide_food_eyebrow)
    );

    @NonNull
    @Override
    public PageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_onboarding, parent, false);
        return new PageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PageViewHolder holder, int position) {
        OnboardingPage page = pages.get(position);
        holder.image.setImageResource(page.imageRes);
        holder.eyebrow.setText(page.eyebrowRes);
        holder.title.setText(page.titleRes);
        holder.description.setText(page.descriptionRes);
    }

    @Override
    public int getItemCount() {
        return pages.size();
    }

    static class PageViewHolder extends RecyclerView.ViewHolder {
        final ImageView image;
        final TextView eyebrow;
        final TextView title;
        final TextView description;

        PageViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.iv_onboarding);
            eyebrow = itemView.findViewById(R.id.tv_eyebrow);
            title = itemView.findViewById(R.id.tv_title);
            description = itemView.findViewById(R.id.tv_description);
        }
    }

    private static class OnboardingPage {
        final int imageRes;
        final int titleRes;
        final int descriptionRes;
        final int eyebrowRes;

        OnboardingPage(int imageRes, int titleRes, int descriptionRes, int eyebrowRes) {
            this.imageRes = imageRes;
            this.titleRes = titleRes;
            this.descriptionRes = descriptionRes;
            this.eyebrowRes = eyebrowRes;
        }
    }
}
