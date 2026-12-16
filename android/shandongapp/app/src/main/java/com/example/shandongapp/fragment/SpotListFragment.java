package com.example.shandongapp.fragment;

import com.example.shandongapp.model.ContentItem;

/** 山东景点列表页。 */
public class SpotListFragment extends ContentListFragment {
    @Override
    protected String getItemType() {
        return ContentItem.TYPE_SPOT;
    }
}
