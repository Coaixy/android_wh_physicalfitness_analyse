package com.byazt.np;

import android.text.TextUtils;
import com.byazt.ys.v;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 1457, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m implements Comparable<m> {
    public int ax;
    public int c;
    public int dm;
    public int e;
    public int ek;
    public dm f;
    public int g;
    public int i;
    public String ix;
    public int iy;
    public String jf;
    public String l;
    public int lg;
    public String m;
    public int mi;
    public com.byazt.pk.lg p;
    public Map<String, String> q;
    public int re;
    public String sl;
    public String st;
    public int t;
    public String v;
    public com.byazt.pk.mi x;
    public String k = "1";
    public String eb = "0";

    public boolean ab() {
        return this.re == 2;
    }

    public String ax() {
        return this.k;
    }

    public String by() {
        return this.jf;
    }

    public int c() {
        return this.dm;
    }

    public int dm() {
        return this.t;
    }

    public String dw() {
        return this.v;
    }

    public String e() {
        return this.ix;
    }

    public m eb() {
        ConcurrentHashMap concurrentHashMap;
        List<String> ix = v.ix();
        m mVar = new m();
        mVar.st = this.st;
        v.st(ix, "mAdnetworkName");
        mVar.l = this.l;
        v.st(ix, "mAdnetwokrSlotId");
        mVar.k = this.k;
        v.st(ix, "mExchangeRate");
        mVar.eb = this.eb;
        v.st(ix, "mEcpm");
        mVar.re = this.re;
        v.st(ix, "mAdnetworkSlotType");
        mVar.mi = this.mi;
        v.st(ix, "mLoadSort");
        mVar.dm = this.dm;
        v.st(ix, "mShowSort");
        mVar.lg = this.lg;
        v.st(ix, "mRitType");
        mVar.ek = this.ek;
        v.st(ix, "originType");
        mVar.g = this.g;
        v.st(ix, "mSubAdType");
        mVar.m = this.m;
        v.st(ix, "mLoaderAdapterName");
        mVar.v = this.v;
        v.st(ix, "mWaterfallAbTestParam");
        mVar.sl = this.sl;
        v.st(ix, "mServerBiddingExtra");
        mVar.t = this.t;
        v.st(ix, "adExpiredTime");
        mVar.ax = this.ax;
        v.st(ix, "ifReuseAds");
        mVar.e = this.e;
        v.st(ix, "ifPreRequest");
        mVar.iy = this.iy;
        v.st(ix, "ifIsReady");
        mVar.c = this.c;
        v.st(ix, "isRefresh");
        mVar.ix = this.ix;
        v.st(ix, "mCustomAdnetworkName");
        Map<String, String> map = this.q;
        if (map == null || map.size() <= 0) {
            concurrentHashMap = null;
        } else {
            concurrentHashMap = new ConcurrentHashMap();
            concurrentHashMap.putAll(this.q);
        }
        mVar.q = concurrentHashMap;
        v.st(ix, "mMultilevelSlotCpm");
        mVar.jf = this.jf;
        v.st(ix, "mCustomAdapterJson");
        mVar.i = this.i;
        v.st(ix, "mAdnRitTimingMode");
        mVar.x = this.x;
        v.st(ix, "mIntervalFreqctlBean");
        mVar.p = this.p;
        v.st(ix, "mIntervalPacingBean");
        v.ix(ix, "WaterFallConfig");
        return mVar;
    }

    public String ek() {
        return this.st;
    }

    public String f() {
        return this.l;
    }

    public boolean g() {
        int i = this.re;
        return i == 0 || i == 100;
    }

    public String gi() {
        return this.sl;
    }

    public double i() {
        dm dmVar = this.f;
        if (dmVar != null && !TextUtils.isEmpty(dmVar.re())) {
            try {
                return Double.valueOf(this.f.re()).doubleValue();
            } catch (Exception e) {
                com.byazt.orw.ix.k("WaterFallConfig", "getServerBiddingLoadEcpm error " + e.toString());
            }
        }
        return -1.0d;
    }

    public com.byazt.pk.mi ix() {
        return this.x;
    }

    public String iy() {
        return TextUtils.isEmpty(this.st) ? this.ix : this.st;
    }

    public boolean j() {
        return com.byazt.cm.ix.ix().l(this.st);
    }

    public double jf() {
        dm dmVar = this.f;
        if (dmVar != null && !TextUtils.isEmpty(dmVar.eb())) {
            try {
                return Double.valueOf(this.f.eb()).doubleValue();
            } catch (Exception e) {
                com.byazt.orw.ix.k("WaterFallConfig", "getServerBiddingShowEcpm error " + e.toString());
            }
        }
        return -1.0d;
    }

    public boolean k() {
        return this.i == 1;
    }

    public com.byazt.pk.lg l() {
        return this.p;
    }

    public int lg() {
        return this.ax;
    }

    public int m() {
        return this.ek;
    }

    public String mi() {
        return this.m;
    }

    public boolean mp() {
        return this.re == 100;
    }

    public double p() {
        try {
            return Double.valueOf(this.eb).doubleValue() * Double.valueOf(this.k).doubleValue();
        } catch (Exception e) {
            com.byazt.orw.ix.k("WaterFallConfig", "getEcpm error " + e.toString());
            return 0.0d;
        }
    }

    public int q() {
        return this.re;
    }

    public dm qj() {
        return this.f;
    }

    public int re() {
        return this.g;
    }

    public int sl() {
        return this.iy;
    }

    public void st(int i) {
        this.c = i;
    }

    public int t() {
        return this.lg;
    }

    public String toString() {
        return "WaterFallConfig{mAdnetworkName='" + this.st + "', mCustomAdnetworkName='" + this.ix + "', mAdnetwokrSlotId='" + this.l + "', mExchangeRate=" + this.k + ", mSlotEcpm=" + this.eb + ", mAdnetworkSlotType=" + this.re + ", mLoadSort=" + this.mi + ", mShowSort=" + this.dm + '}';
    }

    public boolean ut() {
        return this.re == 0;
    }

    public int v() {
        return this.e;
    }

    public boolean vr() {
        return ab() || wy() || y();
    }

    public boolean wy() {
        return this.re == 1;
    }

    public int x() {
        return this.mi;
    }

    public boolean y() {
        return this.re == 3;
    }

    public Map<String, String> z() {
        return this.q;
    }

    public void dm(int i) {
        this.iy = i;
    }

    public void ix(int i) {
        this.i = i;
    }

    public void k(int i) {
        this.t = i;
    }

    public void l(int i) {
        this.g = i;
    }

    public void lg(int i) {
        this.lg = i;
    }

    public void m(int i) {
        this.re = i;
    }

    public void mi(int i) {
        this.e = i;
    }

    public void re(int i) {
        this.ek = i;
    }

    public void sl(int i) {
        this.dm = i;
    }

    public int st() {
        return this.c;
    }

    public void v(int i) {
        this.mi = i;
    }

    public void dm(String str) {
        this.sl = str;
    }

    public void ix(String str) {
        this.k = str;
    }

    public void k(String str) {
        this.ix = str;
    }

    public void l(String str) {
        this.st = str;
    }

    public void lg(String str) {
        this.jf = str;
    }

    public void mi(String str) {
        this.v = str;
    }

    public void re(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "0";
        }
        this.eb = str;
    }

    public void st(com.byazt.pk.mi miVar) {
        this.x = miVar;
    }

    public void st(com.byazt.pk.lg lgVar) {
        this.p = lgVar;
    }

    public void st(String str) {
        this.m = str;
    }

    public void st(dm dmVar) {
        this.f = dmVar;
    }

    public void st(Map<String, String> map) {
        this.q = map;
    }

    @Override // java.lang.Comparable
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public int compareTo(m mVar) {
        if (mVar == null || this.mi > mVar.x()) {
            return 1;
        }
        if (this.mi < mVar.x()) {
            return -1;
        }
        if (this.dm > mVar.c()) {
            return 1;
        }
        return this.dm < mVar.c() ? -1 : 0;
    }

    public void eb(int i) {
        this.ax = i;
    }

    public void eb(String str) {
        this.l = str;
    }
}
