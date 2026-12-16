package com.example.shandongapp.fragment;

import com.example.shandongapp.model.ContentItem;

/** 山东美食列表页。 */
public class FoodListFragment extends ContentListFragment {
    @Override
    protected String getItemType() {
        return ContentItem.TYPE_FOOD;
    }
}
