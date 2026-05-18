package com.zjwh.android_wh_physicalfitness.entity.dynamic;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class DynamicCommentBean implements Parcelable {
    public static final Parcelable.Creator<DynamicCommentBean> CREATOR = new Parcelable.Creator<DynamicCommentBean>() { // from class: com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicCommentBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DynamicCommentBean createFromParcel(Parcel source) {
            return new DynamicCommentBean(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DynamicCommentBean[] newArray(int size) {
            return new DynamicCommentBean[size];
        }
    };
    private String commentContent;
    private int commentId;
    private String commentName;

    public DynamicCommentBean(int commentId, String commentName, String commentContent) {
        this.commentId = commentId;
        this.commentName = commentName;
        this.commentContent = commentContent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCommentContent() {
        return this.commentContent;
    }

    public int getCommentId() {
        return this.commentId;
    }

    public String getCommentName() {
        return this.commentName;
    }

    public void setCommentContent(String commentContent) {
        this.commentContent = commentContent;
    }

    public void setCommentId(int commentId) {
        this.commentId = commentId;
    }

    public void setCommentName(String commentName) {
        this.commentName = commentName;
    }

    public String toString() {
        return "DynamicCommentBean{commentId=" + this.commentId + ", commentName='" + this.commentName + "', commentContent='" + this.commentContent + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.commentId);
        dest.writeString(this.commentName);
        dest.writeString(this.commentContent);
    }

    public DynamicCommentBean() {
    }

    public DynamicCommentBean(Parcel in) {
        this.commentId = in.readInt();
        this.commentName = in.readString();
        this.commentContent = in.readString();
    }
}
