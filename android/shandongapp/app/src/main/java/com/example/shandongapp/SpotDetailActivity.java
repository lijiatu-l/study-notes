package com.example.shandongapp;

import com.example.shandongapp.model.ContentItem;

/** 山东景点独立详情 Activity。 */
public class SpotDetailActivity extends BaseDetailActivity {
    @Override
    protected String getItemType() {
        return ContentItem.TYPE_SPOT;
    }
}
