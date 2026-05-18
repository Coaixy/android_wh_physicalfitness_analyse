package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class NoticeDetailBean {
    private int annoType;
    private String buttonText;
    private String buttonUrl;
    private String content;
    private int id;
    private String imageUrl;
    private long publishDate;
    private String publisher;
    private String publisherRole;
    private int sid;
    private String title;

    public int getAnnoType() {
        return this.annoType;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public String getButtonUrl() {
        return this.buttonUrl;
    }

    public String getContent() {
        return this.content;
    }

    public int getId() {
        return this.id;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public long getPublishDate() {
        return this.publishDate;
    }

    public String getPublisher() {
        return this.publisher;
    }

    public String getPublisherRole() {
        return this.publisherRole;
    }

    public int getSid() {
        return this.sid;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAnnoType(int annoType) {
        this.annoType = annoType;
    }

    public void setButtonText(String buttonText) {
        this.buttonText = buttonText;
    }

    public void setButtonUrl(String buttonUrl) {
        this.buttonUrl = buttonUrl;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setPublishDate(long publishDate) {
        this.publishDate = publishDate;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setPublisherRole(String publisherRole) {
        this.publisherRole = publisherRole;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String toString() {
        return "NoticeDetailBean{buttonText='" + this.buttonText + "', buttonUrl='" + this.buttonUrl + "', content='" + this.content + "', id=" + this.id + ", imageUrl='" + this.imageUrl + "', publishDate=" + this.publishDate + ", publisher='" + this.publisher + "', publisherRole='" + this.publisherRole + "', title='" + this.title + "', sid=" + this.sid + ", annoType=" + this.annoType + '}';
    }
}
