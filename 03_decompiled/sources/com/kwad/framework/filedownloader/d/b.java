package com.kwad.framework.filedownloader.d;

import android.os.Parcel;
import android.os.Parcelable;
import com.kwad.sdk.utils.az;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new Parcelable.Creator<b>() { // from class: com.kwad.framework.filedownloader.d.b.1
        private static b[] cK(int i) {
            return new b[i];
        }

        private static b d(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ b createFromParcel(Parcel parcel) {
            return d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ b[] newArray(int i) {
            return cK(i);
        }
    };
    private HashMap<String, List<String>> aCe;

    public b() {
    }

    public final HashMap<String, List<String>> CV() {
        return this.aCe;
    }

    public final void cd(String str) {
        HashMap<String, List<String>> hashMap = this.aCe;
        if (hashMap == null) {
            return;
        }
        hashMap.remove(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return this.aCe.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.aCe);
    }

    public final void z(String str, String str2) {
        az.hX(str);
        az.hX(str2);
        if (this.aCe == null) {
            this.aCe = new HashMap<>();
        }
        List<String> list = this.aCe.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.aCe.put(str, list);
        }
        if (list.contains(str2)) {
            return;
        }
        list.add(str2);
    }

    public b(Parcel parcel) {
        this.aCe = parcel.readHashMap(String.class.getClassLoader());
    }
}
