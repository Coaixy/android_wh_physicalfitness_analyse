package com.zjwh.android_wh_physicalfitness.entity.message;

import com.google.gson.annotations.SerializedName;
import com.zjwh.android_wh_physicalfitness.entity.umengpush.MultiAdapterBean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MessageCommentBean extends MultiAdapterBean {
    private String avatarUrl;

    @SerializedName(alternate = {"showMessage"}, value = "content")
    private String content;
    private int gender;
    private int id;
    private int isDeleted;
    private boolean mIsNew;
    private int mTabIndex;
    private String nickName;
    private MessageParentCommentBean parentComment;
    private MessageRootCommentBean root;
    private boolean talent;
    private long time;
    private int uid;
    private String university;

    public MessageCommentBean() {
        setViewType(1);
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public String getContent() {
        return this.content;
    }

    public int getGender() {
        return this.gender;
    }

    public int getId() {
        return this.id;
    }

    public int getIsDeleted() {
        return this.isDeleted;
    }

    public String getNickName() {
        return this.nickName;
    }

    public MessageParentCommentBean getParentComment() {
        return this.parentComment;
    }

    public MessageRootCommentBean getRoot() {
        return this.root;
    }

    public int getTabIndex() {
        return this.mTabIndex;
    }

    public long getTime() {
        return this.time;
    }

    public int getUid() {
        return this.uid;
    }

    public String getUniversity() {
        return this.university;
    }

    public boolean isNew() {
        return this.mIsNew;
    }

    public boolean isTalent() {
        return this.talent;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setGender(int gender) {
        this.gender = gender;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setIsDeleted(int isDeleted) {
        this.isDeleted = isDeleted;
    }

    public void setNew(boolean aNew) {
        this.mIsNew = aNew;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public void setParentComment(MessageParentCommentBean parentComment) {
        this.parentComment = parentComment;
    }

    public void setRoot(MessageRootCommentBean root) {
        this.root = root;
    }

    public void setTabIndex(int tabIndex) {
        this.mTabIndex = tabIndex;
    }

    public void setTalent(boolean talent) {
        this.talent = talent;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    public String toString() {
        return "MessageCommentBean{id=" + this.id + ", content='" + this.content + "', uid=" + this.uid + ", nickName='" + this.nickName + "', university='" + this.university + "', avatarUrl='" + this.avatarUrl + "', time=" + this.time + ", isDeleted=" + this.isDeleted + ", gender=" + this.gender + ", parentComment=" + this.parentComment + ", root=" + this.root + ", mIsNew=" + this.mIsNew + ", mTabIndex=" + this.mTabIndex + ", talent=" + this.talent + '}';
    }
}
