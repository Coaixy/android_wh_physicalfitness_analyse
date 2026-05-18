package com.byazt.yon;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

@com.byazt.od.st(st = {0, 1, 144, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements Parcelable, Comparable {
    public static final Parcelable.Creator<l> CREATOR = new Parcelable.Creator<l>() { // from class: com.byazt.yon.l.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public l createFromParcel(Parcel parcel) {
            return new l(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public l[] newArray(int i) {
            return new l[i];
        }
    };
    public final String ix;
    public final String st;

    public l(String str, String str2) {
        this.st = str;
        this.ix = str2;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (!(obj instanceof l)) {
            return 1;
        }
        l lVar = (l) obj;
        if (TextUtils.equals(this.st, lVar.st())) {
            return 0;
        }
        String str = this.st;
        if (str == null) {
            return -1;
        }
        int compareTo = str.compareTo(lVar.st());
        if (compareTo > 0) {
            return 1;
        }
        return compareTo < 0 ? -1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            l lVar = (l) obj;
            if (TextUtils.equals(this.st, lVar.st) && TextUtils.equals(this.ix, lVar.ix)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.st;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ix;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String ix() {
        return this.ix;
    }

    public String st() {
        return this.st;
    }

    public String toString() {
        return "HttpHeader{name='" + this.st + "', value='" + this.ix + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.st);
        parcel.writeString(this.ix);
    }

    public l(Parcel parcel) {
        this.st = parcel.readString();
        this.ix = parcel.readString();
    }
}
