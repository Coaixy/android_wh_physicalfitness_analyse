package com.byazt.np;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.ys.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.google.android.exoplayer2.ExoPlayer;
import com.hihonor.adsdk.base.g.j.e.a;
import com.xiaomi.onetrack.g.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1457, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public double ab;
    public int b;
    public int by;
    public int c;
    public String dm;
    public long dw;
    public int e;
    public long eb;
    public int ek;
    public int f;
    public String g;
    public boolean gi;
    public int i;
    public int ix;
    public long iy;
    public com.byazt.pk.lg j;
    public int jf;
    public long jz;
    public long k;
    public int l;
    public long mi;
    public int mp;
    public double oj;
    public int p;
    public String q;
    public boolean qj;
    public long re;
    public double rt;
    public String st;
    public JSONObject tp;
    public int uh;
    public int ut;
    public int vr;
    public int wy;
    public String x;
    public int y;
    public com.byazt.pk.mi yq;
    public int z;
    public int zw;
    public List<m> lg = new CopyOnWriteArrayList();
    public Map<Integer, List<m>> m = new HashMap();
    public Map<Integer, List<m>> v = new HashMap();
    public List<Integer> sl = new ArrayList();
    public double t = -1.0d;
    public double ax = -1.0d;
    public int gu = 1000;

    /* renamed from: a, reason: collision with root package name */
    public int f3803a = 0;
    public int ja = 2;
    public int an = 0;
    public int nh = 0;
    public long s = 0;
    public Map<String, Object> sp = new HashMap();

    public int a() {
        int i = this.vr;
        if (i <= 0) {
            return 1;
        }
        return i;
    }

    public String ab() {
        return this.q;
    }

    public boolean ax() {
        return this.uh == 1;
    }

    public int b() {
        return this.y;
    }

    public int by() {
        return this.ix;
    }

    public double c() {
        return this.t;
    }

    public int dm() {
        return this.zw;
    }

    public double dw() {
        return this.ax;
    }

    public int e() {
        int i = this.ja;
        if (i < 2) {
            return 2;
        }
        return i;
    }

    public double eb() {
        return this.rt;
    }

    public int ek() {
        return this.f3803a;
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public ix clone() {
        ix ixVar = new ix();
        ixVar.st = this.st;
        ixVar.ix = this.ix;
        ixVar.l = this.l;
        ixVar.k = this.k;
        ixVar.eb = this.eb;
        ixVar.re = this.re;
        ixVar.mi = this.mi;
        ixVar.dm = this.dm;
        ixVar.iy = this.iy;
        ixVar.p = this.p;
        ixVar.g = this.g;
        ixVar.f = this.f;
        ixVar.q = this.q;
        ixVar.jf = this.jf;
        ixVar.i = this.i;
        ixVar.x = this.x;
        ixVar.c = this.c;
        ixVar.dw = this.dw;
        ixVar.z = this.z;
        ixVar.ab = this.ab;
        ixVar.y = this.y;
        ixVar.vr = this.vr;
        ixVar.ut = this.ut;
        ixVar.wy = this.wy;
        ixVar.mp = this.mp;
        ixVar.uh = this.uh;
        ixVar.yq = this.yq;
        ixVar.j = this.j;
        ixVar.by = this.by;
        ixVar.gi = this.gi;
        ixVar.qj = this.qj;
        ixVar.tp = this.tp;
        ixVar.t = this.t;
        ixVar.e = this.e;
        ixVar.lg = new CopyOnWriteArrayList(this.lg);
        ixVar.m = new HashMap(this.m);
        ixVar.ek = this.ek;
        ixVar.sl = new ArrayList(this.sl);
        ixVar.sp = new HashMap(this.sp);
        ixVar.v = new HashMap(this.v);
        ixVar.zw = this.zw;
        ixVar.gu = this.gu;
        ixVar.ax = this.ax;
        ixVar.jz = this.jz;
        ixVar.rt = this.rt;
        ixVar.oj = this.oj;
        ixVar.f3803a = this.f3803a;
        ixVar.ja = this.ja;
        ixVar.an = this.an;
        ixVar.nh = this.nh;
        return ixVar;
    }

    public double g() {
        return this.ab;
    }

    public Map<Integer, List<m>> gi() {
        HashMap hashMap = new HashMap();
        Map<Integer, List<m>> map = this.m;
        if (map != null) {
            for (Map.Entry<Integer, List<m>> entry : map.entrySet()) {
                List<m> value = entry.getValue();
                Integer key = entry.getKey();
                key.intValue();
                hashMap.put(key, new ArrayList(value));
            }
        }
        return hashMap;
    }

    public int gu() {
        return this.mp;
    }

    public long i() {
        return this.dw;
    }

    public int ix() {
        return this.nh;
    }

    public ix iy() {
        List<String> st = v.st();
        ix ixVar = new ix();
        ixVar.st = this.st;
        v.st(st, "mRitId");
        ixVar.ix = this.ix;
        v.st(st, "mRitType");
        ixVar.l = this.l;
        v.st(st, "mLookType");
        ixVar.k = this.k;
        v.st(st, "mMinWaitTime");
        ixVar.eb = this.eb;
        v.st(st, "mLayerTimeOut");
        ixVar.re = this.re;
        v.st(st, "mTotalTimeOut");
        ixVar.mi = this.mi;
        v.st(st, "mCacheTimeOut");
        ixVar.dm = this.dm;
        v.st(st, "mVersion");
        ixVar.iy = this.iy;
        v.st(st, "mWaterFallId");
        ixVar.p = this.p;
        v.st(st, "reqType");
        ixVar.g = this.g;
        v.st(st, "mWaterfallAbTestParam");
        ixVar.f = this.f;
        v.st(st, "segmentId");
        ixVar.q = this.q;
        v.st(st, "segmentVersion");
        ixVar.jf = this.jf;
        v.st(st, "preLoadSortControl");
        ixVar.i = this.i;
        v.st(st, "preShowSortControl");
        ixVar.x = this.x;
        v.st(st, "waterfallExtra");
        ixVar.c = this.c;
        v.st(st, "mMultilevelAfterP");
        ixVar.dw = this.dw;
        v.st(st, "mMultilevelTimeOut");
        ixVar.z = this.z;
        v.st(st, "mRefreshTime");
        ixVar.ab = this.ab;
        v.st(st, "mBidFloor");
        ixVar.y = this.y;
        v.st(st, "mParallelType");
        ixVar.vr = this.vr;
        v.st(st, "mReqParallelNum");
        ixVar.ut = this.ut;
        v.st(st, "mAdCount");
        ixVar.wy = this.wy;
        v.st(st, "serverSideVerifyPreRequestTime");
        ixVar.mp = this.mp;
        v.st(st, "serverSideRewardType");
        ixVar.uh = this.uh;
        v.st(st, "mAdPrime");
        ixVar.ja = this.ja;
        v.st(st, "mRefreshNum");
        ixVar.f3803a = this.f3803a;
        v.st(st, "mIsRefresh");
        ixVar.yq = this.yq;
        v.st(st, "mIntervalFreqctlBean");
        ixVar.j = this.j;
        v.st(st, "mIntervalPacingBean");
        ixVar.by = this.by;
        v.st(st, "mWaterFallTimingMode");
        ixVar.jz = this.jz;
        v.st(st, "mReqInterval");
        ixVar.rt = this.rt;
        v.st(st, "mTotalTimeoutRate");
        ixVar.oj = this.oj;
        v.st(st, "mLayerTimeoutRate");
        ixVar.sp = new HashMap(this.sp);
        ixVar.zw = this.zw;
        ixVar.gu = this.gu;
        ixVar.ax = this.ax;
        ixVar.v = new HashMap(this.v);
        v.ix(st, "AdsenseRitConfig");
        ixVar.an = this.an;
        v.st(st, "mBehaviorTTL");
        ixVar.nh = this.nh;
        v.st(st, "mIsSamste");
        return ixVar;
    }

    public long j() {
        return this.k;
    }

    public int ja() {
        return this.an;
    }

    public String jf() {
        return this.x;
    }

    public String jz() {
        return this.g;
    }

    public double k() {
        return this.oj;
    }

    public int l() {
        return this.b;
    }

    public int lg() {
        int min = Math.min(this.gu, 1000);
        if (min <= 0) {
            return 1000;
        }
        return min;
    }

    public com.byazt.pk.mi m() {
        return this.yq;
    }

    public Map<String, Object> mi() {
        return this.sp;
    }

    public boolean mp() {
        return this.qj;
    }

    public List<m> oj() {
        return this.lg;
    }

    public int p() {
        return this.p;
    }

    public int q() {
        return this.ut;
    }

    public long qj() {
        return this.iy;
    }

    public long re() {
        return this.jz;
    }

    public Map<Integer, List<m>> rt() {
        return this.v;
    }

    public boolean sl() {
        return this.by == 1;
    }

    public void st(long j) {
        this.s = j;
    }

    public boolean t() {
        return this.y == 3;
    }

    public String toString() {
        return "AdsenseRitConfig{mRitId='" + this.st + "', mIsSpeed=" + t() + ", mHasServerbidding=" + this.gi + ", mHasClientOrMultiLevel=" + this.qj + ", mRitType=" + this.ix + ", mLookType=" + this.l + ", mMinWaitTime=" + this.k + ", mLayerTimeOut=" + this.eb + ", mTotalTimeOut=" + this.re + ", mWaterFallConfigList=" + this.lg + ", mWaterFallConfMap=" + this.m + ", mLoadSortLevelList=" + this.sl + ", mCurrentCommonAdMaxCpm=" + this.t + ", mTotalLoadLevelCount=" + this.ek + ", mTotalWaterFallCount=" + this.e + ", mWaterfallAbTestParam=" + this.g + ", mServerSideVerifyPreRequestTime=" + this.wy + ", mServerSideVerifyRewardType=" + this.mp + '}';
    }

    public long tp() {
        return this.mi;
    }

    public long uh() {
        return this.re;
    }

    public String ut() {
        return this.st;
    }

    public com.byazt.pk.lg v() {
        return this.j;
    }

    public List<Integer> vr() {
        return this.sl;
    }

    public boolean wy() {
        return this.gi;
    }

    public int x() {
        return this.e;
    }

    public String y() {
        return this.dm;
    }

    public long yq() {
        return this.eb;
    }

    public int z() {
        return this.f;
    }

    public int zw() {
        return this.wy;
    }

    private static Long i(int i) {
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 5) {
                    if (i != 7 && i != 8) {
                        return 0L;
                    }
                }
            }
            return 0L;
        }
        return 1000L;
    }

    private static Long p(int i) {
        if (i != 1 && i != 2) {
            if (i == 3) {
                return 5000L;
            }
            if (i != 5) {
                return (i == 7 || i == 8) ? 600000L : 10000L;
            }
        }
        return 10000L;
    }

    public void ax(int i) {
        this.f = i;
    }

    public void dm(int i) {
        this.ja = i;
    }

    public void e(int i) {
        this.l = i;
    }

    public void eb(int i) {
        this.uh = i;
    }

    public void ek(int i) {
        this.ix = i;
    }

    public void g(int i) {
        this.vr = i;
    }

    public void ix(int i) {
        this.b = i;
    }

    public void jf(int i) {
        this.an = i;
    }

    public void k(int i) {
        this.gu = i;
    }

    public void l(int i) {
        this.zw = i;
    }

    public void lg(int i) {
        this.ut = i;
    }

    public int m(int i) {
        if (dm() == 2) {
            int st = com.byazt.az.k.st(this.st, i, mi());
            if (this.z != 0 && st != 0) {
                return st;
            }
        }
        return this.z;
    }

    public void mi(int i) {
        this.f3803a = i;
    }

    public void q(int i) {
        this.y = i;
    }

    public void re(int i) {
        this.by = i;
    }

    public void sl(int i) {
        this.c = i;
    }

    public long st() {
        return this.s;
    }

    public void t(int i) {
        this.p = i;
    }

    public void v(int i) {
        this.z = i;
    }

    public void dm(long j) {
        this.mi = j;
    }

    public void eb(double d) {
        this.ax = d;
    }

    public void ix(double d) {
        if (d < 0.01d || d > 1.0d) {
            d = 0.01d;
        }
        this.rt = d;
    }

    public void k(double d) {
        this.t = d;
    }

    public void l(double d) {
        this.ab = d;
    }

    public void mi(long j) {
        this.re = j;
    }

    public void re(long j) {
        this.eb = j;
    }

    public void st(int i) {
        this.nh = i;
    }

    public static ix mi(String str) {
        if (TextUtils.isEmpty(str)) {
            com.byazt.orw.ix.st("AdsenseRitConfig", "TMe jsonStr is null or empty");
            return null;
        }
        try {
            return st(new JSONObject(str), true);
        } catch (JSONException e) {
            ax.st(e);
            return null;
        }
    }

    public void eb(long j) {
        this.k = j;
    }

    public void ix(long j) {
        if (j < 1000) {
            j = 1000;
        }
        this.jz = j;
    }

    public void k(long j) {
        this.iy = j;
    }

    public void l(long j) {
        this.dw = j;
    }

    public m re(String str) {
        List<m> list;
        if (!TextUtils.isEmpty(str) && (list = this.lg) != null && list.size() != 0) {
            for (m mVar : this.lg) {
                if (str.equals(mVar.f())) {
                    return mVar;
                }
            }
        }
        return null;
    }

    public void st(double d) {
        if (d < 0.1d || d > 1.0d) {
            d = 0.1d;
        }
        this.oj = d;
    }

    public void eb(String str) {
        this.g = str;
    }

    public void ix(String str) {
        this.q = str;
    }

    public void k(String str) {
        this.st = str;
    }

    public void l(String str) {
        this.dm = str;
    }

    public void st(com.byazt.pk.mi miVar) {
        this.yq = miVar;
    }

    private void k(List<m> list) {
        int i;
        List<m> list2;
        if (list == null) {
            return;
        }
        this.v.clear();
        int i2 = -1000;
        for (int i3 = 0; i3 < list.size(); i3++) {
            m mVar = list.get(i3);
            if (mVar != null) {
                if (mVar.x() != i2) {
                    list2 = new ArrayList<>();
                    i = mVar.x();
                } else {
                    i = i2;
                    list2 = this.v.get(Integer.valueOf(i2));
                }
                if (list2 != null) {
                    list2.add(mVar);
                    this.v.put(Integer.valueOf(i), list2);
                }
                i2 = i;
            }
        }
    }

    private void l(List<m> list) {
        int i;
        List<m> list2;
        if (list == null) {
            return;
        }
        this.v.clear();
        int i2 = -1000;
        for (int i3 = 0; i3 < list.size(); i3++) {
            m mVar = list.get(i3);
            if (mVar != null) {
                if (mVar.q() == 0) {
                    list2 = new ArrayList<>();
                    i = mVar.c();
                } else if (mVar.x() != i2) {
                    list2 = new ArrayList<>();
                    i = mVar.x();
                } else {
                    i = i2;
                    list2 = this.v.get(Integer.valueOf(i2));
                }
                if (list2 != null) {
                    list2.add(mVar);
                    this.v.put(Integer.valueOf(i), list2);
                }
                i2 = i;
            }
        }
    }

    public void ix(boolean z) {
        this.qj = z;
    }

    public void st(com.byazt.pk.lg lgVar) {
        this.j = lgVar;
    }

    public void ix(List<m> list) {
        int i;
        List<m> list2;
        l(list);
        this.lg = list;
        if (list == null) {
            return;
        }
        this.ek = 0;
        this.m.clear();
        this.sl.clear();
        this.e = this.lg.size();
        int i2 = -1000;
        for (int i3 = 0; i3 < this.lg.size(); i3++) {
            m mVar = list.get(i3);
            if (mVar != null) {
                if (mVar.q() == 0) {
                    this.ek++;
                    list2 = new ArrayList<>();
                    i = mVar.c();
                } else if (mVar.x() != i2) {
                    this.ek++;
                    list2 = new ArrayList<>();
                    i = mVar.x();
                } else {
                    i = i2;
                    list2 = this.m.get(Integer.valueOf(i2));
                }
                if (list2 != null) {
                    list2.add(mVar);
                    this.m.put(Integer.valueOf(i), list2);
                }
                i2 = i;
            }
        }
        this.sl.addAll(this.m.keySet());
    }

    public void st(String str) {
        this.x = str;
    }

    public void st(boolean z) {
        this.gi = z;
    }

    public void st(List<m> list) {
        int i;
        List<m> list2;
        k(list);
        this.lg = list;
        if (list == null) {
            return;
        }
        this.ek = 0;
        this.m.clear();
        this.sl.clear();
        this.e = this.lg.size();
        int i2 = -1000;
        for (int i3 = 0; i3 < this.lg.size(); i3++) {
            m mVar = list.get(i3);
            if (mVar != null) {
                if (mVar.x() != i2) {
                    this.ek++;
                    list2 = new ArrayList<>();
                    i = mVar.x();
                } else {
                    i = i2;
                    list2 = this.m.get(Integer.valueOf(i2));
                }
                if (list2 != null) {
                    list2.add(mVar);
                    this.m.put(Integer.valueOf(i), list2);
                }
                i2 = i;
            }
        }
        this.sl.addAll(this.m.keySet());
    }

    public void st(JSONObject jSONObject) {
        this.tp = jSONObject;
    }

    public static ix st(JSONObject jSONObject, boolean z) {
        JSONObject jSONObject2;
        m mVar;
        String str;
        String str2 = null;
        if (jSONObject == null) {
            return null;
        }
        ix ixVar = new ix();
        ixVar.st(jSONObject);
        ixVar.l(jSONObject.optDouble("bid_floor", 0.0d));
        ixVar.k(jSONObject.optString("rit_id"));
        ixVar.l(jSONObject.optString("version"));
        ixVar.k(jSONObject.optLong("waterfall_id", -1L));
        ixVar.ek(jSONObject.optInt("rit_type"));
        ixVar.e(jSONObject.optInt("look_type", 1));
        ixVar.eb(jSONObject.optLong("time_min", i(ixVar.by()).longValue()));
        ixVar.re(jSONObject.optLong("layer_time_out", ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS));
        ixVar.mi(jSONObject.optLong("total_time_out", p(ixVar.by()).longValue()));
        ixVar.l(jSONObject.optLong("multilevel_time_out", ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS));
        ixVar.dm(jSONObject.optLong("cache_time_out", 3000L));
        ixVar.t(jSONObject.optInt("req_type", 0));
        com.byazt.hxk.k.st().st(ixVar.ut(), ixVar.p());
        ixVar.ax(jSONObject.optInt("segment_id"));
        ixVar.ix(jSONObject.optString("segment_version"));
        ixVar.st(jSONObject.optString("waterfall_extra"));
        ixVar.sl(jSONObject.optInt("multilevel_after_p", 1));
        ixVar.v(jSONObject.optInt("refresh_time", 0));
        ixVar.mi(jSONObject.optInt("is_refresh", 0));
        ixVar.dm(jSONObject.optInt("refresh_num", 2));
        ixVar.q(jSONObject.optInt("parallel_type", 1));
        ixVar.eb(jSONObject.optInt("is_adprime", 0));
        ixVar.g(jSONObject.optInt("req_parallel_num", 1));
        ixVar.iy(jSONObject.optInt("reward_start_time", b.b));
        ixVar.f(jSONObject.optInt("reward_callback_type"));
        ixVar.ix(jSONObject.optLong("req_interval", 1000L));
        ixVar.ix(jSONObject.optDouble("total_time_rate", 0.01d));
        ixVar.st(jSONObject.optDouble("layer_time_rate", 0.1d));
        ixVar.ix(jSONObject.optInt("support_render_control", 0));
        ixVar.jf(jSONObject.optInt("behavior_ttl"));
        ixVar.st(jSONObject.optLong("save_time"));
        int optInt = jSONObject.optInt(a.O, 0);
        if (optInt < 0) {
            optInt = 0;
        } else if (optInt > 3) {
            optInt = 3;
        }
        ixVar.lg(optInt);
        ixVar.l(jSONObject.optInt("group_type"));
        ixVar.k(jSONObject.optInt("bidding_time_out", 1000));
        JSONObject optJSONObject = jSONObject.optJSONObject("waterfall_abtest");
        if (optJSONObject != null) {
            String optString = optJSONObject.optString("waterfall_ab_version");
            if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString.trim()) || TextUtils.equals(optString.trim(), com.igexin.push.core.b.m)) {
                optJSONObject.remove("waterfall_ab_version");
            }
            ixVar.eb(optJSONObject.toString());
        }
        int optInt2 = jSONObject.optInt("waterfall_timing_mode");
        ixVar.re(optInt2);
        if (ixVar.sl()) {
            JSONObject optJSONObject2 = jSONObject.optJSONObject("waterfall_show_pacing_rule");
            if (optJSONObject2 != null) {
                str = "waterfall_show_rules_version";
                ixVar.st(new com.byazt.pk.lg(ixVar.ut(), "", jSONObject.optString("waterfall_show_rules_version"), "", optInt2, optJSONObject2.optString("waterfall_show_pacing"), optJSONObject2.optString("waterfall_show_pacing_rule_id")));
            } else {
                str = "waterfall_show_rules_version";
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("waterfall_show_freqctl_rules");
            ixVar.st(new com.byazt.pk.mi(ixVar.ut(), "", jSONObject.optString(str), "", optInt2, optJSONArray == null ? HttpUrl.PATH_SEGMENT_ENCODE_SET_URI : optJSONArray.toString()));
        }
        ixVar.st(jSONObject.optInt("is_smaste", 0));
        JSONArray optJSONArray2 = jSONObject.optJSONArray("adn_rit_conf");
        ArrayList arrayList = new ArrayList();
        if (optJSONArray2 != null) {
            int i = 0;
            while (i < optJSONArray2.length()) {
                try {
                    jSONObject2 = optJSONArray2.getJSONObject(i);
                    mVar = new m();
                    mVar.l(jSONObject2.optString(MediationConstant.EXTRA_ADN_NAME));
                    if (com.byazt.cm.ix.ix().l(jSONObject2.optString(MediationConstant.EXTRA_ADN_NAME))) {
                        mVar.k(jSONObject2.optString("custom_adn_name"));
                    } else {
                        mVar.k(str2);
                    }
                    mVar.mi(ixVar.jz());
                    String optString2 = jSONObject2.optString("adn_slot_id");
                    mVar.eb(optString2);
                    if (!z && !TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(ixVar.ut())) {
                        com.byazt.fcy.k.ix.put(optString2, ixVar.ut());
                    }
                    mVar.st(jSONObject2.optInt("is_refresh", 0));
                    int optInt3 = jSONObject2.optInt("freqctl_timing_mode");
                    mVar.ix(optInt3);
                    if (mVar.k()) {
                        JSONObject optJSONObject3 = jSONObject2.optJSONObject("show_pacing_rule");
                        if (optJSONObject3 != null) {
                            mVar.st(new com.byazt.pk.lg(ixVar.ut(), optString2, "", "", optInt3, optJSONObject3.optString("pacing"), optJSONObject3.optString("rule_id")));
                        }
                        JSONArray optJSONArray3 = jSONObject2.optJSONArray("show_freqctl_rules");
                        mVar.st(new com.byazt.pk.mi(ixVar.ut(), optString2, "", jSONObject2.optString("show_freqctl_rules_version"), optInt3, optJSONArray3 == null ? HttpUrl.PATH_SEGMENT_ENCODE_SET_URI : optJSONArray3.toString()));
                    }
                    mVar.m(jSONObject2.optInt("req_bidding_type"));
                    mVar.re(jSONObject2.optString("slot_cpm", "0"));
                    mVar.ix(jSONObject2.optString("exchange_rate"));
                    mVar.v(jSONObject2.optInt("load_sort"));
                    mVar.sl(jSONObject2.optInt("show_sort"));
                    mVar.k(jSONObject2.optInt("ad_expired_time", 1800000));
                    com.byazt.hxk.k.st().st(ixVar.ut(), mVar.f(), mVar.dm());
                    com.byazt.jkx.st.st().st(ixVar.ut(), mVar.f(), mVar.dm());
                    mVar.dm(jSONObject2.optInt("if_is_ready", 1));
                    com.byazt.hxk.k.st().ix(ixVar.ut(), mVar.f(), mVar.sl());
                    com.byazt.jkx.st.st().ix(ixVar.ut(), mVar.f(), mVar.sl());
                    mVar.eb(jSONObject2.optInt("if_reuse_ads", 0));
                    com.byazt.jkx.st.st().l(ixVar.ut(), mVar.f(), mVar.lg());
                    mVar.mi(jSONObject2.optInt("if_pre_request", 0));
                    com.byazt.jkx.st.st().re(ixVar.ut(), mVar.f(), mVar.v());
                    mVar.lg(ixVar.by());
                    mVar.st("%1$s%2$sAdapter");
                    mVar.re(jSONObject2.optInt("origin_type"));
                    mVar.l(jSONObject2.optInt("sub_adtype"));
                    mVar.st(ix(jSONObject2.optJSONObject("multilevel_slot_cpm")));
                } catch (JSONException e) {
                    e = e;
                }
                if (mVar.q() == 1) {
                    ixVar.ix(true);
                } else if (mVar.q() == 2) {
                    try {
                        ixVar.st(true);
                    } catch (JSONException e2) {
                        e = e2;
                        ax.st(e);
                        i++;
                        str2 = null;
                    }
                } else {
                    if (mVar.q() == 3) {
                        try {
                            ixVar.ix(true);
                        } catch (JSONException e3) {
                            e = e3;
                            ax.st(e);
                            i++;
                            str2 = null;
                        }
                    } else if (mVar.q() != 100) {
                        if (ixVar.c() == -1.0d || ixVar.c() < mVar.p()) {
                            ixVar.k(mVar.p());
                        }
                        if (ixVar.dw() == -1.0d || ixVar.dw() > mVar.p()) {
                            ixVar.eb(mVar.p());
                        }
                    }
                    mVar.lg(jSONObject2.optString("customer_adapter_json"));
                    arrayList.add(mVar);
                    i++;
                    str2 = null;
                }
                mVar.lg(jSONObject2.optString("customer_adapter_json"));
                arrayList.add(mVar);
                i++;
                str2 = null;
            }
        }
        Collections.sort(arrayList);
        if (ixVar.t()) {
            ixVar.ix(arrayList);
        } else {
            ixVar.st(arrayList);
        }
        return ixVar;
    }

    private static Map<String, String> ix(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        try {
            Iterator<String> keys = jSONObject.keys();
            if (keys == null) {
                return null;
            }
            while (keys.hasNext()) {
                String next = keys.next();
                String optString = jSONObject.optString(next);
                if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(optString)) {
                    hashMap.put(next, optString);
                }
            }
            if (hashMap.size() == 0) {
                return null;
            }
            return hashMap;
        } catch (Exception unused) {
            return null;
        }
    }

    public void f(int i) {
        this.mp = i;
    }

    public void iy(int i) {
        this.wy = i;
    }
}
