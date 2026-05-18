package com.zjwh.android_wh_physicalfitness.view.recycler.expendable;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class ExpandableGroup<T extends Parcelable> implements Parcelable {
    public static final Parcelable.Creator<ExpandableGroup> CREATOR = new Parcelable.Creator<ExpandableGroup>() { // from class: com.zjwh.android_wh_physicalfitness.view.recycler.expendable.ExpandableGroup.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ExpandableGroup createFromParcel(Parcel in) {
            return new ExpandableGroup(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ExpandableGroup[] newArray(int size) {
            return new ExpandableGroup[size];
        }
    };
    private Integer hasFinish;
    private boolean isExpand;
    private List<T> items;
    private String title;

    public ExpandableGroup(String title, List<T> items, Integer hasFinish) {
        this.title = title;
        this.items = items;
        this.hasFinish = hasFinish;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Integer getHasFinish() {
        return this.hasFinish;
    }

    public int getItemCount() {
        List<T> list = this.items;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<T> getItems() {
        return this.items;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isExpand() {
        return this.isExpand;
    }

    public void setExpand(boolean expand) {
        this.isExpand = expand;
    }

    public String toString() {
        return "ExpandableGroup{title='" + this.title + "', items=" + this.items + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeInt(this.hasFinish.intValue());
        if (this.items == null) {
            dest.writeByte((byte) 0);
            dest.writeInt(0);
        } else {
            dest.writeByte((byte) 1);
            dest.writeInt(this.items.size());
            dest.writeSerializable(this.items.get(0).getClass());
            dest.writeList(this.items);
        }
    }

    public ExpandableGroup(Parcel in) {
        this.title = in.readString();
        this.hasFinish = Integer.valueOf(in.readInt());
        byte readByte = in.readByte();
        int readInt = in.readInt();
        if (readByte == 1) {
            this.items = new ArrayList(readInt);
            in.readList(this.items, ((Class) in.readSerializable()).getClassLoader());
            return;
        }
        this.items = null;
    }
}
