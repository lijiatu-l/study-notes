package com.example.shandongapp.util;

import android.content.Context;
import android.content.Intent;

import com.example.shandongapp.FoodDetailActivity;
import com.example.shandongapp.SpotDetailActivity;
import com.example.shandongapp.model.ContentItem;

/** 统一按内容类型打开对应独立详情页，仅通过 Intent 传递 id。 */
public final class DetailNavigator {
    public static final String EXTRA_ITEM_ID = "item_id";

    private DetailNavigator() { }

    public static void open(Context context, ContentItem item) {
        open(context, item.getItemType(), item.getId());
    }

    public static void open(Context context, String itemType, int itemId) {
        Class<?> target = ContentItem.TYPE_SPOT.equals(itemType)
                ? SpotDetailActivity.class : FoodDetailActivity.class;
        Intent intent = new Intent(context, target);
        intent.putExtra(EXTRA_ITEM_ID, itemId);
        context.startActivity(intent);
    }
}
