package com.example.d0405_banner2_poem2_newbook;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.List;

public class MainAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_BANNER = 0;
    private static final int TYPE_POEM = 1;

    private List<Poem> poemList;
    private int[] bannerImages;

    // 轮播图相关变量
    private Handler handler = new Handler(Looper.getMainLooper());
    private int currentBannerPosition = 0;
    private ViewPager bannerViewPager;
    private TextView tvIndicator;
    private Runnable autoScrollRunnable;

    public MainAdapter(List<Poem> poemList, int[] bannerImages) {
        this.poemList = poemList;
        this.bannerImages = bannerImages;
    }

    @Override
    public int getItemViewType(int position) {
        if (position == 0) {
            return TYPE_BANNER;
        }
        return TYPE_POEM;
    }

    @Override
    public int getItemCount() {
        return poemList.size() + 1;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_BANNER) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_banner, parent, false);
            return new BannerViewHolder(view);
        } else {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_poem, parent, false);
            return new PoemViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof BannerViewHolder) {
            setupBanner((BannerViewHolder) holder);
        } else if (holder instanceof PoemViewHolder) {
            // 注意：获取数据时 position 要减 1，因为第0个是Banner
            Poem poem = poemList.get(position - 1);
            PoemViewHolder poemHolder = (PoemViewHolder) holder;
            poemHolder.tvTitle.setText(poem.title);
            poemHolder.tvAuthor.setText(poem.author);
            poemHolder.tvContent.setText(poem.content);
        }
    }

    // ============ 轮播图逻辑 ============
    private void setupBanner(BannerViewHolder holder) {
        bannerViewPager = holder.viewPager;
        tvIndicator = holder.tvIndicator;

        // 设置 ViewPager 适配器
        bannerViewPager.setAdapter(new BannerPagerAdapter());
        tvIndicator.setText("1/" + bannerImages.length);

        // 监听滑动更新指示器
        bannerViewPager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() {
            @Override
            public void onPageSelected(int position) {
                currentBannerPosition = position;
                tvIndicator.setText((position + 1) + "/" + bannerImages.length);
            }
        });

        // 开启自动轮播
        startAutoScroll();
    }

    private void startAutoScroll() {
        stopAutoScroll(); // 先停止之前的，防止重复
        autoScrollRunnable = new Runnable() {
            @Override
            public void run() {
                if (bannerViewPager != null) {
                    currentBannerPosition = (currentBannerPosition + 1) % bannerImages.length;
                    bannerViewPager.setCurrentItem(currentBannerPosition, true);
                }
                handler.postDelayed(this, 3000); // 每3秒切换一次
            }
        };
        handler.postDelayed(autoScrollRunnable, 3000);
    }

    public void stopAutoScroll() {
        if (autoScrollRunnable != null) {
            handler.removeCallbacks(autoScrollRunnable);
        }
    }

    // 轮播图的内部 PagerAdapter
    private class BannerPagerAdapter extends PagerAdapter {
        @Override
        public int getCount() { return bannerImages.length; }

        @Override
        public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
            return view == object;
        }

        @NonNull
        @Override
        public Object instantiateItem(@NonNull ViewGroup container, int position) {
            View view = LayoutInflater.from(container.getContext()).inflate(R.layout.item_imager, container, false);
            ImageView imageView = view.findViewById(R.id.imageView);
            imageView.setImageResource(bannerImages[position]);
            container.addView(view);
            return view;
        }

        @Override
        public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
            container.removeView((View) object);
        }
    }

    // ============ ViewHolder 定义 ============
    static class BannerViewHolder extends RecyclerView.ViewHolder {
        ViewPager viewPager;
        TextView tvIndicator;
        public BannerViewHolder(@NonNull View itemView) {
            super(itemView);
            viewPager = itemView.findViewById(R.id.bannerViewPager);
            tvIndicator = itemView.findViewById(R.id.tvIndicator);
        }
    }

    static class PoemViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvAuthor, tvContent;
        public PoemViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvAuthor = itemView.findViewById(R.id.tvAuthor);
            tvContent = itemView.findViewById(R.id.tvContent);
        }
    }
}
