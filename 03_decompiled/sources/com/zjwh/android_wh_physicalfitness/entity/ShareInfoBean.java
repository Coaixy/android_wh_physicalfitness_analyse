package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ShareInfoBean {
    private String imageUrl;
    private int isShare;
    private String shareUrl;
    private String summary;
    private String title;

    public ShareInfoBean() {
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getSummary() {
        return this.summary;
    }

    public String getTitle() {
        return this.title;
    }

    public int isHasShare() {
        return this.isShare;
    }

    public void setHasShare(int hasShare) {
        this.isShare = hasShare;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String toString() {
        return "ShareInfoBean{isShare=" + this.isShare + ", title='" + this.title + "', summary='" + this.summary + "', imageUrl='" + this.imageUrl + "', shareUrl='" + this.shareUrl + "'}";
    }

    public ShareInfoBean(int hasShare, String title, String summary, String imageUrl, String shareUrl) {
        this.isShare = hasShare;
        this.title = title;
        this.summary = summary;
        this.imageUrl = imageUrl;
        this.shareUrl = shareUrl;
    }
}
