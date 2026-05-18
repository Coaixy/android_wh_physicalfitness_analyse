package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class NoticeListBean {
    private int id;
    private boolean newAdd;
    private long publishDate;
    private String publisher;
    private String publisherRole;
    private int sid;
    private String title;
    private int type;

    public int getId() {
        return this.id;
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

    public int getType() {
        return this.type;
    }

    public boolean isNewAdd() {
        return this.newAdd;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNewAdd(boolean newAdd) {
        this.newAdd = newAdd;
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

    public void setType(int type) {
        this.type = type;
    }

    public String toString() {
        return "NoticeListBean{id=" + this.id + ", publishDate=" + this.publishDate + ", publisher='" + this.publisher + "', publisherRole='" + this.publisherRole + "', title='" + this.title + "', newAdd=" + this.newAdd + ", sid=" + this.sid + ", type=" + this.type + '}';
    }
}
