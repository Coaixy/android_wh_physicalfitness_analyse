package com.zjwh.android_wh_physicalfitness.entity.message;

import com.zjwh.android_wh_physicalfitness.entity.umengpush.MultiAdapterBean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MessageNoticeBean extends MultiAdapterBean {
    private int id;
    private String notificationImage;
    private String summary;
    private long time;
    private String title;
    private int type;
    private String url;

    public MessageNoticeBean() {
        setViewType(2);
    }

    public int getId() {
        return this.id;
    }

    public String getNotificationImage() {
        return this.notificationImage;
    }

    public String getSummary() {
        return this.summary;
    }

    public long getTime() {
        return this.time;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNotificationImage(String notificationImage) {
        this.notificationImage = notificationImage;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String toString() {
        return "MessageNoticeBean{id=" + this.id + ", title='" + this.title + "', summary='" + this.summary + "', time=" + this.time + ", type=" + this.type + ", url='" + this.url + "', notificationImage='" + this.notificationImage + "'}";
    }
}
