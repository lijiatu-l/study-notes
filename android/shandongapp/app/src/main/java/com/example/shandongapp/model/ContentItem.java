package com.example.shandongapp.model;

/** 景点与美食共用的数据模型。 */
public class ContentItem {
    public static final String TYPE_SPOT = "spot";
    public static final String TYPE_FOOD = "food";

    private final int id;
    private final String title;
    private final String summary;
    private final String detail;
    private final String image;
    private final String tags;
    private final String itemType;

    public ContentItem(int id, String title, String summary, String detail,
                       String image, String tags, String itemType) {
        this.id = id;
        this.title = title;
        this.summary = summary;
        this.detail = detail;
        this.image = image;
        this.tags = tags;
        this.itemType = itemType;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getSummary() { return summary; }
    public String getDetail() { return detail; }
    public String getImage() { return image; }
    public String getTags() { return tags; }
    public String getItemType() { return itemType; }
}
