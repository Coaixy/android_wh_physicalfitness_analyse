package com.zjwh.android_wh_physicalfitness.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class BlurDialogItem implements Parcelable {
    public static final Parcelable.Creator<BlurDialogItem> CREATOR = new Parcelable.Creator<BlurDialogItem>() { // from class: com.zjwh.android_wh_physicalfitness.entity.BlurDialogItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BlurDialogItem createFromParcel(Parcel source) {
            return new BlurDialogItem(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BlurDialogItem[] newArray(int size) {
            return new BlurDialogItem[size];
        }
    };
    private int resId;
    private String txt;
    private int txtColor;

    public BlurDialogItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getResId() {
        return this.resId;
    }

    public String getTxt() {
        return this.txt;
    }

    public int getTxtColor() {
        return this.txtColor;
    }

    public void setResId(int resId) {
        this.resId = resId;
    }

    public void setTxt(String txt) {
        this.txt = txt;
    }

    public void setTxtColor(int txtColor) {
        this.txtColor = txtColor;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.resId);
        dest.writeString(this.txt);
        dest.writeInt(this.txtColor);
    }

    public BlurDialogItem(int resId, String txt, int txtColor) {
        this.resId = resId;
        this.txt = txt;
        this.txtColor = txtColor;
    }

    public BlurDialogItem(Parcel in) {
        this.resId = in.readInt();
        this.txt = in.readString();
        this.txtColor = in.readInt();
    }
}
