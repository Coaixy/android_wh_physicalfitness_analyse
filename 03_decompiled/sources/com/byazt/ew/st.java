package com.byazt.ew;

import android.os.Parcel;
import android.os.Parcelable;

@com.byazt.od.st(st = {0, 1, 839, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class st implements Parcelable {
    public final Parcelable ix;
    public static final st st = new st() { // from class: com.byazt.ew.st.1
    };
    public static final Parcelable.Creator<st> CREATOR = new Parcelable.ClassLoaderCreator<st>() { // from class: com.byazt.ew.st.2
        @Override // android.os.Parcelable.Creator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public st createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public st createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return st.st;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public st[] newArray(int i) {
            return new st[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Parcelable st() {
        return this.ix;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.ix, i);
    }

    private st() {
        this.ix = null;
    }

    public st(Parcelable parcelable) {
        if (parcelable != null) {
            this.ix = parcelable == st ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public st(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.ix = readParcelable == null ? st : readParcelable;
    }
}
