package com.zjwh.android_wh_physicalfitness.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AutoFixBean implements Parcelable {
    public static final Parcelable.Creator<AutoFixBean> CREATOR = new Parcelable.Creator<AutoFixBean>() { // from class: com.zjwh.android_wh_physicalfitness.entity.AutoFixBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoFixBean createFromParcel(Parcel source) {
            return new AutoFixBean(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoFixBean[] newArray(int size) {
            return new AutoFixBean[size];
        }
    };
    private State state;
    private String subTitle;
    private String text;
    private String title;
    private Type type;

    public enum State {
        Loading,
        Normal,
        Error,
        Jump
    }

    public enum Type {
        VIVO_BACKSTAGE_POWER,
        VIVO_AUTO_START,
        XIAOMI_AUTO_START,
        XIAOMI_BATTERY,
        OPPO_AUTO_START,
        OPPO_BACKGROUND_FREEZE,
        MEIZU_AUTO_START,
        MEIZU_BATTERY,
        HUAWEI_AUTO_START,
        HUAWEI_LOCK,
        GPS_PERMISSION,
        GPS_SWITCH,
        NETWORK
    }

    public AutoFixBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public State getState() {
        return this.state;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public String getText() {
        return this.text;
    }

    public String getTitle() {
        return this.title;
    }

    public Type getType() {
        return this.type;
    }

    public void setState(State state) {
        this.state = state;
    }

    public void setSubTitle(String subTitle) {
        this.subTitle = subTitle;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public String toString() {
        return "AutoFixBean{title='" + this.title + "', subTitle='" + this.subTitle + "', text='" + this.text + "', state=" + this.state + ", type=" + this.type + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeString(this.subTitle);
        dest.writeString(this.text);
        State state = this.state;
        dest.writeInt(state == null ? -1 : state.ordinal());
        Type type = this.type;
        dest.writeInt(type != null ? type.ordinal() : -1);
    }

    public AutoFixBean(String title, String subTitle, State state) {
        this.title = title;
        this.subTitle = subTitle;
        this.state = state;
    }

    public AutoFixBean(String title, String subTitle, String text, State state, Type type) {
        this.title = title;
        this.subTitle = subTitle;
        this.text = text;
        this.state = state;
        this.type = type;
    }

    public AutoFixBean(Parcel in) {
        this.title = in.readString();
        this.subTitle = in.readString();
        this.text = in.readString();
        int readInt = in.readInt();
        this.state = readInt == -1 ? null : State.values()[readInt];
        int readInt2 = in.readInt();
        this.type = readInt2 != -1 ? Type.values()[readInt2] : null;
    }
}
