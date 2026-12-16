package com.example.shandongapp;

import com.example.shandongapp.model.ContentItem;

/** 山东美食独立详情 Activity。 */
public class FoodDetailActivity extends BaseDetailActivity {
    @Override
    protected String getItemType() {
        return ContentItem.TYPE_FOOD;
    }
}
