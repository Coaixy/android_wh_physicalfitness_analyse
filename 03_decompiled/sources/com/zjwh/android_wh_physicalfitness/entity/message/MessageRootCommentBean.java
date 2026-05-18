package com.zjwh.android_wh_physicalfitness.entity.message;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MessageRootCommentBean {
    private int isDeleted;
    private int rootId;
    private int rootType;
    private String summary;
    private String thumbUrl;
    private String title;

    public int getIsDeleted() {
        return this.isDeleted;
    }

    public int getRootId() {
        return this.rootId;
    }

    public int getRootType() {
        return this.rootType;
    }

    public String getSummary() {
        return this.summary;
    }

    public String getThumbUrl() {
        return this.thumbUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public void setIsDeleted(int isDeleted) {
        this.isDeleted = isDeleted;
    }

    public void setRootId(int rootId) {
        this.rootId = rootId;
    }

    public void setRootType(int rootType) {
        this.rootType = rootType;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setThumbUrl(String thumbUrl) {
        this.thumbUrl = thumbUrl;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String toString() {
        return "RootCommentBean{rootId=" + this.rootId + ", rootType=" + this.rootType + ", title='" + this.title + "', summary='" + this.summary + "', thumbUrl='" + this.thumbUrl + "', isDeleted=" + this.isDeleted + '}';
    }
}
