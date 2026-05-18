package com.byazt.exi;

import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.byazt.kz.k;

@com.byazt.od.st(st = {0, 1, 1396, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public final String dm;
    public final String eb;
    public final String ix;
    public final String k;
    public final String l;
    public final String lg;
    public final String m;
    public final String mi;
    public final String re;
    public final String sl;
    public final String st;
    public final String v;

    public ix() {
        this.l = "";
        this.st = "";
        this.ix = "";
        this.k = "";
        this.eb = "";
        this.re = "";
        this.mi = "";
        this.dm = "";
        this.lg = "";
        this.m = "";
        this.v = "";
        this.sl = "";
    }

    @Nullable
    public String ix() {
        return this.l;
    }

    public boolean k() {
        return TextUtils.equals(this.sl, "1");
    }

    @Nullable
    public String l() {
        return this.k;
    }

    public SparseArray<Object> st() {
        k st = k.st();
        st.st(8003, this.l);
        st.st(8534, this.st);
        st.st(8535, this.ix);
        st.st(8536, this.k);
        st.st(8537, this.eb);
        st.st(8538, this.re);
        st.st(8539, this.mi);
        st.st(8540, this.dm);
        st.st(8541, this.lg);
        st.st(8542, this.m);
        st.st(8543, this.v);
        st.st(8544, this.sl);
        return st.ix();
    }

    public String toString() {
        return "GMCustomInitConfig{mAppId='" + this.st + "', mAppKey='" + this.ix + "', mADNName='" + this.l + "', mAdnInitClassName='" + this.k + "', mBannerClassName='" + this.eb + "', mInterstitialClassName='" + this.re + "', mRewardClassName='" + this.mi + "', mFullVideoClassName='" + this.dm + "', mSplashClassName='" + this.lg + "', mDrawClassName='" + this.v + "', mFeedClassName='" + this.m + "'}";
    }

    public ix(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.l = str;
        this.st = str2;
        this.ix = str3;
        this.k = str4;
        this.eb = str5;
        this.re = str6;
        this.mi = str7;
        this.dm = str8;
        this.lg = str9;
        this.m = str10;
        this.v = str11;
        this.sl = str12;
    }

    @Nullable
    public st st(int i, int i2) {
        switch (i) {
            case 1:
                return new st(this.eb, com.byazt.mmu.st.class);
            case 2:
                return new st(this.re, com.byazt.yp.st.class);
            case 3:
                return new st(this.lg, com.byazt.pf.st.class);
            case 4:
            case 6:
            default:
                return null;
            case 5:
                if (i2 == 4) {
                    return new st(this.m, com.byazt.hmy.st.class);
                }
                if (i2 == 5) {
                    return new st(this.v, com.byazt.xcg.st.class);
                }
                if (i2 == 3) {
                    return new st(this.eb, com.byazt.mmu.st.class);
                }
                return new st(this.m, com.byazt.hmy.st.class);
            case 7:
                if (i2 == 6) {
                    return new st(this.mi, com.byazt.ay.st.class);
                }
                if (i2 == 7) {
                    return new st(this.dm, com.byazt.wk.st.class);
                }
                if (i2 == 8) {
                    return new st(this.re, com.byazt.yp.st.class);
                }
                return new st(this.mi, com.byazt.ay.st.class);
            case 8:
                return new st(this.dm, com.byazt.wk.st.class);
            case 9:
                break;
            case 10:
                if (i2 == 1) {
                    return new st(this.re, com.byazt.yp.st.class);
                }
                if (i2 == 2) {
                    return new st(this.dm, com.byazt.wk.st.class);
                }
                break;
        }
        return new st(this.v, com.byazt.xcg.st.class);
    }
}
