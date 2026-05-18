package com.zjwh.android_wh_physicalfitness.entity;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class BlurDialogMsg implements Parcelable {
    public static final Parcelable.Creator<BlurDialogMsg> CREATOR = new Parcelable.Creator<BlurDialogMsg>() { // from class: com.zjwh.android_wh_physicalfitness.entity.BlurDialogMsg.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BlurDialogMsg createFromParcel(Parcel source) {
            return new BlurDialogMsg(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BlurDialogMsg[] newArray(int size) {
            return new BlurDialogMsg[size];
        }
    };
    private List<BlurDialogItem> items;
    private int tip;
    private int title;
    private String validSpeed;
    private String validStep;

    public BlurDialogMsg() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<BlurDialogItem> getItems() {
        return this.items;
    }

    public int getTip() {
        return this.tip;
    }

    public int getTitle() {
        return this.title;
    }

    public String getValidSpeed() {
        return this.validSpeed;
    }

    public String getValidStep() {
        return this.validStep;
    }

    public void setItems(List<BlurDialogItem> items) {
        this.items = items;
    }

    public void setTip(int tip) {
        this.tip = tip;
    }

    public void setTitle(int title) {
        this.title = title;
    }

    public void setValidSpeed(String validSpeed) {
        this.validSpeed = validSpeed;
    }

    public void setValidStep(String validStep) {
        this.validStep = validStep;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.title);
        dest.writeList(this.items);
        dest.writeInt(this.tip);
        dest.writeString(this.validSpeed);
        dest.writeString(this.validStep);
    }

    public BlurDialogMsg(Parcel in) {
        this.title = in.readInt();
        ArrayList arrayList = new ArrayList();
        this.items = arrayList;
        in.readList(arrayList, BlurDialogItem.class.getClassLoader());
        this.tip = in.readInt();
        this.validSpeed = in.readString();
        this.validStep = in.readString();
    }
}
