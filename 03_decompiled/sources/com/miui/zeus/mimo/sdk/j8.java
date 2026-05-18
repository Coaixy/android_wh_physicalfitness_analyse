package com.miui.zeus.mimo.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class j8 implements Parcelable {
    public static final Parcelable.Creator<j8> CREATOR = new a();
    public boolean k;
    public boolean r;

    /* renamed from: a, reason: collision with root package name */
    public View f6770a = null;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public boolean g = false;
    public int h = 255;
    public int i = -1;
    public int j = -1;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;
    public int q = android.R.color.black;

    public class a implements Parcelable.Creator<j8> {
        @Override // android.os.Parcelable.Creator
        public j8 createFromParcel(Parcel parcel) {
            j8 j8Var = new j8();
            j8Var.h = parcel.readInt();
            j8Var.i = parcel.readInt();
            j8Var.j = parcel.readInt();
            j8Var.q = parcel.readInt();
            j8Var.l = parcel.readInt();
            j8Var.n = parcel.readInt();
            j8Var.m = parcel.readInt();
            j8Var.o = parcel.readInt();
            j8Var.b = parcel.readInt();
            j8Var.c = parcel.readInt();
            j8Var.d = parcel.readInt();
            j8Var.e = parcel.readInt();
            j8Var.f = parcel.readInt();
            j8Var.p = parcel.readInt();
            j8Var.r = parcel.readByte() == 1;
            j8Var.k = parcel.readByte() == 1;
            j8Var.g = parcel.readByte() == 1;
            return j8Var;
        }

        @Override // android.os.Parcelable.Creator
        public j8[] newArray(int i) {
            return new j8[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.q);
        parcel.writeInt(this.l);
        parcel.writeInt(this.n);
        parcel.writeInt(this.m);
        parcel.writeInt(this.o);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.p);
        parcel.writeByte(this.r ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
    }
}
