package com.zjwh.android_wh_physicalfitness.entity;

import androidx.annotation.Nullable;
import com.zjwh.android_wh_physicalfitness.entity.message.MessageBodyBean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class BannerBean {
    public static final int TYPE_ACTIVITY = 6;
    public static final int TYPE_ALBUM_DETAIL = 8;
    public static final int TYPE_ALI_MINI_PROGRAM = 9;
    public static final int TYPE_ARTICLE = 1;
    public static final int TYPE_DEFAULT = -1;
    public static final int TYPE_LU_JI_JIN = 12;
    public static final int TYPE_MO_XI_GAME = 13;
    public static final int TYPE_TOPIC = 2;
    public static final int TYPE_WEB = 5;
    public static final int TYPE_WECHAT_MINI_PROGRAM = 7;
    private String actId;
    private String adExposingCodes;
    private MessageBodyBean body;
    private int id;
    private String imgUrl;
    private int position;
    private long publishTime;
    private int type;
    private String title = "";

    @Nullable
    private PromosEntity promosEntity = null;

    public String getActId() {
        return this.actId;
    }

    public String getAdExposingCodes() {
        return this.adExposingCodes;
    }

    public MessageBodyBean getBody() {
        return this.body;
    }

    public int getId() {
        return this.id;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public int getPosition() {
        return this.position;
    }

    @Nullable
    public PromosEntity getPromosEntity() {
        return this.promosEntity;
    }

    public long getPublishTime() {
        return this.publishTime;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public void setActId(String actId) {
        this.actId = actId;
    }

    public void setAdExposingCodes(String adExposingCodes) {
        this.adExposingCodes = adExposingCodes;
    }

    public void setBody(MessageBodyBean body) {
        this.body = body;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void setPromosEntity(@Nullable PromosEntity promosEntity) {
        this.promosEntity = promosEntity;
    }

    public void setPublishTime(long publishTime) {
        this.publishTime = publishTime;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String toString() {
        return "BannerBean{id=" + this.id + ", imgUrl='" + this.imgUrl + "', type=" + this.type + ", body=" + this.body + ", adExposingCodes='" + this.adExposingCodes + "', title='" + this.title + "', publishTime=" + this.publishTime + ", position=" + this.position + '}';
    }
}
