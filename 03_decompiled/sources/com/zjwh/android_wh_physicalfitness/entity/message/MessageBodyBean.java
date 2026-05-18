package com.zjwh.android_wh_physicalfitness.entity.message;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MessageBodyBean {
    private int id = -1;
    private String url = "";
    private int type = 0;

    public int getId() {
        return this.id;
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

    public void setType(int type) {
        this.type = type;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String toString() {
        return "MessageBodyBean{id=" + this.id + ", url='" + this.url + "', type=" + this.type + '}';
    }
}
