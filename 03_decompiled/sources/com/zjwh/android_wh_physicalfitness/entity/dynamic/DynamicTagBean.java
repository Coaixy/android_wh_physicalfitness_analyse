package com.zjwh.android_wh_physicalfitness.entity.dynamic;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class DynamicTagBean {
    private String tagContent;
    private int tagType;
    private String tagUrl;

    public DynamicTagBean() {
    }

    public String getTagContent() {
        return this.tagContent;
    }

    public int getTagType() {
        return this.tagType;
    }

    public String getTagUrl() {
        return this.tagUrl;
    }

    public void setTagContent(String tagContent) {
        this.tagContent = tagContent;
    }

    public void setTagType(int tagType) {
        this.tagType = tagType;
    }

    public void setTagUrl(String tagUrl) {
        this.tagUrl = tagUrl;
    }

    public String toString() {
        return "DynamicTagBean{tagType=" + this.tagType + ", tagUrl='" + this.tagUrl + "', tagContent='" + this.tagContent + "'}";
    }

    public DynamicTagBean(int tagType, String tagContent) {
        this.tagType = tagType;
        this.tagContent = tagContent;
    }
}
