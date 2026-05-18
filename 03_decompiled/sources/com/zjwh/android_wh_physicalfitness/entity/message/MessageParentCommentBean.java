package com.zjwh.android_wh_physicalfitness.entity.message;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MessageParentCommentBean {
    private String content;
    private int isDeleted;
    private String nickName;

    public String getContent() {
        return this.content;
    }

    public int getIsDeleted() {
        return this.isDeleted;
    }

    public String getNickName() {
        return this.nickName;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setIsDeleted(int isDeleted) {
        this.isDeleted = isDeleted;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public String toString() {
        return "ParentCommentBean{content='" + this.content + "', isDeleted='" + this.isDeleted + "', nickName='" + this.nickName + "'}";
    }
}
