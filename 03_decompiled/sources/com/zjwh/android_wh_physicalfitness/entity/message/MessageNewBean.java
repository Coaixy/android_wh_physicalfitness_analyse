package com.zjwh.android_wh_physicalfitness.entity.message;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MessageNewBean implements Parcelable {
    public static final Parcelable.Creator<MessageNewBean> CREATOR = new Parcelable.Creator<MessageNewBean>() { // from class: com.zjwh.android_wh_physicalfitness.entity.message.MessageNewBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageNewBean createFromParcel(Parcel source) {
            return new MessageNewBean(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageNewBean[] newArray(int size) {
            return new MessageNewBean[size];
        }
    };
    private int count;
    private int messageType;

    public MessageNewBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCount() {
        return this.count;
    }

    public int getMessageType() {
        return this.messageType;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setMessageType(int messageType) {
        this.messageType = messageType;
    }

    public String toString() {
        return "MessageNewBean{messageType=" + this.messageType + ", count=" + this.count + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.messageType);
        dest.writeInt(this.count);
    }

    public MessageNewBean(Parcel in) {
        this.messageType = in.readInt();
        this.count = in.readInt();
    }
}
