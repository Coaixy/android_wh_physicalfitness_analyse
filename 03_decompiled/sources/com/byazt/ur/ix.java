package com.byazt.ur;

import android.os.Parcel;
import android.os.Parcelable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ALGORITHM, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements Parcelable {
    public static final Parcelable.Creator<ix> CREATOR = new Parcelable.Creator<ix>() { // from class: com.byazt.ur.ix.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public ix createFromParcel(Parcel parcel) {
            return new ix(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public ix[] newArray(int i) {
            return new ix[i];
        }
    };
    public String eb;
    public int ix;
    public int k;
    public String l;
    public String re;
    public int st;

    public ix() {
        this.l = "";
        this.eb = "";
        this.re = "";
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
            ix ixVar = (ix) obj;
            if (this.st == ixVar.st && this.ix == ixVar.ix) {
                String str = this.l;
                if (str != null) {
                    return str.equals(ixVar.l);
                }
                if (ixVar.l == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int i = ((this.st * 31) + this.ix) * 31;
        String str = this.l;
        return i + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.st);
        parcel.writeInt(this.ix);
        parcel.writeString(this.l);
        parcel.writeString(this.eb);
        parcel.writeString(this.re);
        parcel.writeInt(this.k);
    }

    public ix(Parcel parcel) {
        this.l = "";
        this.eb = "";
        this.re = "";
        this.st = parcel.readInt();
        this.ix = parcel.readInt();
        this.l = parcel.readString();
        this.eb = parcel.readString();
        this.re = parcel.readString();
        this.k = parcel.readInt();
    }
}
