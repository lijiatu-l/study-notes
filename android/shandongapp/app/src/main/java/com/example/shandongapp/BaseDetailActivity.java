package com.example.shandongapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shandongapp.adapter.ContentAdapter;
import com.example.shandongapp.data.DatabaseHelper;
import com.example.shandongapp.model.ContentItem;
import com.example.shandongapp.util.DetailNavigator;
import com.example.shandongapp.util.InsetsHelper;
import com.example.shandongapp.util.SessionManager;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

/** 景点与美食详情页的共同实现，子类分别声明独立 Activity 与内容类型。 */
public abstract class BaseDetailActivity extends AppCompatActivity {
    private DatabaseHelper database;
    private SessionManager session;
    private ContentItem item;
    private FloatingActionButton favoriteButton;

    protected abstract String getItemType();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);
        InsetsHelper.applySystemBars(findViewById(R.id.root_detail));
        database = DatabaseHelper.getInstance(this);
        session = new SessionManager(this);

        MaterialToolbar toolbar = findViewById(R.id.detail_toolbar);
        boolean isSpot = ContentItem.TYPE_SPOT.equals(getItemType());
        toolbar.setTitle(isSpot ? R.string.spot_detail_title : R.string.food_detail_title);
        toolbar.setNavigationOnClickListener(v -> finish());
        toolbar.inflateMenu(R.menu.detail_menu);
        toolbar.setOnMenuItemClickListener(menuItem -> {
            if (menuItem.getItemId() == R.id.action_share) {
                shareCurrentItem();
                return true;
            }
            return false;
        });

        int itemId = getIntent().getIntExtra(DetailNavigator.EXTRA_ITEM_ID, -1);
        item = database.getItemById(getItemType(), itemId);
        if (item == null) {
            Toast.makeText(this, R.string.error_content_missing, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        bindContent(isSpot);
    }

    private void bindContent(boolean isSpot) {
        ImageView image = findViewById(R.id.iv_detail_image);
        int imageRes = getResources().getIdentifier(item.getImage(), "drawable", getPackageName());
        image.setImageResource(imageRes != 0 ? imageRes : R.drawable.ic_image_placeholder);
        image.setContentDescription(item.getTitle());

        ((TextView) findViewById(R.id.tv_detail_title)).setText(item.getTitle());
        ((TextView) findViewById(R.id.tv_detail_tags)).setText(
                getString(R.string.detail_tag_prefix, item.getTags().replace(",", "  ·  ")));
        ((TextView) findViewById(R.id.tv_detail_summary)).setText(item.getSummary());
        ((TextView) findViewById(R.id.tv_detail_section_one_title)).setText(
                isSpot ? R.string.spot_intro : R.string.food_intro);
        ((TextView) findViewById(R.id.tv_detail_section_two_title)).setText(
                isSpot ? R.string.spot_tips : R.string.food_tips);

        String[] sections = item.getDetail().split("\\n\\n", 2);
        ((TextView) findViewById(R.id.tv_detail_section_one)).setText(sections[0]);
        ((TextView) findViewById(R.id.tv_detail_section_two)).setText(
                sections.length > 1 ? sections[1] : item.getSummary());

        RecyclerView related = findViewById(R.id.rv_related);
        related.setLayoutManager(new LinearLayoutManager(this));
        related.setNestedScrollingEnabled(false);
        List<ContentItem> relatedItems = database.getRelatedItems(getItemType(), item.getId());
        related.setAdapter(new ContentAdapter(relatedItems,
                relatedItem -> DetailNavigator.open(this, relatedItem)));

        favoriteButton = findViewById(R.id.fab_favorite);
        favoriteButton.setOnClickListener(v -> toggleFavorite());
        updateFavoriteState();
    }

    private void toggleFavorite() {
        if (!session.isLoggedIn()) {
            Toast.makeText(this, R.string.login_before_favorite, Toast.LENGTH_SHORT).show();
            return;
        }
        long userId = session.getUserId();
        boolean favorite = database.isFavorite(userId, getItemType(), item.getId());
        boolean success = favorite
                ? database.removeFavorite(userId, getItemType(), item.getId())
                : database.addFavorite(userId, getItemType(), item.getId());
        if (!success) {
            Toast.makeText(this, R.string.favorite_operation_failed, Toast.LENGTH_SHORT).show();
            return;
        }
        updateFavoriteState();
        Toast.makeText(this, favorite ? R.string.favorite_removed : R.string.favorite_added,
                Toast.LENGTH_SHORT).show();

        // 收藏反馈：先旋转放大，再弹性恢复，兼顾可见性与点击响应。
        favoriteButton.animate().cancel();
        favoriteButton.animate().rotationBy(360f).scaleX(1.22f).scaleY(1.22f)
                .setDuration(180L).withEndAction(() ->
                        favoriteButton.animate().scaleX(1f).scaleY(1f)
                                .setDuration(140L).start()).start();
    }

    private void updateFavoriteState() {
        if (favoriteButton == null || item == null) return;
        boolean favorite = session.isLoggedIn() && database.isFavorite(
                session.getUserId(), getItemType(), item.getId());
        favoriteButton.setImageResource(favorite
                ? R.drawable.ic_favorite_filled : R.drawable.ic_favorite_border);
        favoriteButton.setContentDescription(getString(
                favorite ? R.string.cancel_favorite : R.string.add_favorite));
    }

    /** 调用系统分享，把当前内容的标题与摘要分享到其他应用。 */
    private void shareCurrentItem() {
        if (item == null) return;
        String text = item.getTitle() + "\n" + item.getSummary();
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_SUBJECT, item.getTitle());
        intent.putExtra(Intent.EXTRA_TEXT, text);
        try {
            startActivity(Intent.createChooser(intent, getString(R.string.share)));
        } catch (Exception e) {
            Toast.makeText(this, R.string.share_failed, Toast.LENGTH_SHORT).show();
        }
    }
}
