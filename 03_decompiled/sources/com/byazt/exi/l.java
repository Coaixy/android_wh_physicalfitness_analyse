package com.byazt.exi;

import android.util.SparseArray;
import com.byazt.kz.k;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 1396, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class l {
    public final String eb;
    public final String ix;
    public final int k;
    public final int l;
    public final String st;

    public l(String str, String str2, int i, int i2, String str3) {
        this.st = str;
        this.ix = str2;
        this.l = i;
        this.k = i2;
        this.eb = str3;
    }

    public int ix() {
        return this.l;
    }

    public SparseArray<Object> st() {
        k st = k.st();
        st.st(8003, this.st);
        st.st(2, this.ix);
        st.st(AVMDLDataLoader.KeyIsLiveMaxTrySwitchP2pTimes, Integer.valueOf(this.l));
        st.st(8094, Integer.valueOf(this.k));
        st.st(8547, this.eb);
        if (com.byazt.cm.st.v().ut() != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("live_ad_custom_config", com.byazt.cm.st.v().ut());
            st.st(8075, hashMap);
        }
        return st.ix();
    }
}
