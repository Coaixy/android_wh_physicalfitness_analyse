package com.huawei.hms.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.huawei.openalliance.ad.beans.server.AppConfigRsp;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ej {
    private static final int B = 0;
    private static final int C = 30;
    private static final String Code = "SpHandler";
    private static ej D = null;
    private static final long I = 5;
    private static final int V = 60;
    private static final int Z = 200;

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f5363a = new byte[0];
    private static final int e = 85;
    private static final int f = 119;
    private static final int g = 5;
    private static final int h = 60;
    private static final int i = 10080;
    private SharedPreferences F;
    private Map<String, String> L;
    private final SharedPreferences S;
    private final byte[] b = new byte[0];
    private String c;
    private Context d;

    private ej(Context context) {
        this.L = new HashMap();
        Context L = com.huawei.openalliance.ad.utils.q.L(context.getApplicationContext());
        this.d = L;
        this.S = L.getSharedPreferences(com.huawei.openalliance.ad.constant.w.Code, 0);
        try {
            this.F = context.getSharedPreferences(com.huawei.openalliance.ad.constant.w.Code, 0);
        } catch (Throwable unused) {
            this.F = null;
            fh.I(Code, "create sp error.");
        }
        au();
        this.c = new com.huawei.openalliance.ad.utils.n(this.d).Code();
        this.L = (Map) com.huawei.openalliance.ad.utils.ad.V(aw(), Map.class, new Class[0]);
    }

    private int Code(String str, int i2) {
        if (com.huawei.openalliance.ad.utils.bc.Code(str)) {
            return i2;
        }
        synchronized (this.b) {
            try {
                Map<String, String> map = this.L;
                if (map == null) {
                    return i2;
                }
                return com.huawei.openalliance.ad.utils.bc.Code(map.get(str), i2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void au() {
        if (av()) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = this.F;
            if (sharedPreferences == null) {
                if (fh.Code()) {
                    fh.Code(Code, "there is no old config file");
                    return;
                }
                return;
            }
            Map<String, ?> all = sharedPreferences.getAll();
            if (all != null && !all.isEmpty()) {
                Set<Map.Entry<String, ?>> entrySet = all.entrySet();
                if (entrySet != null && !entrySet.isEmpty()) {
                    SharedPreferences.Editor edit = this.S.edit();
                    Iterator<Map.Entry<String, ?>> it = entrySet.iterator();
                    while (it.hasNext()) {
                        Code(it.next(), edit);
                    }
                    edit.commit();
                }
                B(true);
                return;
            }
            if (fh.Code()) {
                fh.Code(Code, "there is no old config file");
            }
        } catch (Throwable th) {
            fh.I(Code, "restore config error:" + th.getClass().getSimpleName());
        }
    }

    private boolean av() {
        boolean z;
        synchronized (this.b) {
            z = this.S.getBoolean(com.huawei.openalliance.ad.constant.w.al, false);
        }
        return z;
    }

    private String aw() {
        String string;
        synchronized (this.b) {
            string = this.S.getString(com.huawei.openalliance.ad.constant.w.an, "");
        }
        return string;
    }

    private String ax() {
        String string;
        synchronized (this.b) {
            string = this.S.getString(com.huawei.openalliance.ad.constant.w.o, "");
        }
        return string;
    }

    private int ay() {
        int i2;
        synchronized (this.b) {
            i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.ag, 2);
        }
        return i2;
    }

    public int A() {
        int intValue;
        synchronized (this.b) {
            try {
                Map<String, String> map = this.L;
                Integer F = map != null ? com.huawei.openalliance.ad.utils.bc.F(map.get(com.huawei.openalliance.ad.constant.w.E)) : null;
                intValue = (F != null && F.intValue() >= 0 && F.intValue() <= 24) ? F.intValue() : 3;
            } finally {
            }
        }
        return intValue;
    }

    public int B() {
        int i2;
        synchronized (this.b) {
            try {
                int i3 = 0;
                i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.S, 0);
                if (i2 == 0) {
                    int ay = ay();
                    if (ay != 1) {
                        i3 = ay;
                    }
                    i2 = i3;
                }
            } finally {
            }
        }
        return i2;
    }

    public void C(int i2) {
        synchronized (this.b) {
            this.S.edit().putInt("splash_skip_area", i2).commit();
        }
    }

    public int D() {
        int i2;
        synchronized (this.b) {
            i2 = this.S.getInt("splash_skip_area", 0);
        }
        return i2;
    }

    public String E() {
        String V2;
        synchronized (this.b) {
            try {
                Map<String, String> map = this.L;
                V2 = map != null ? com.huawei.openalliance.ad.utils.bc.V(map.get(com.huawei.openalliance.ad.constant.w.G)) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return V2;
    }

    public long F() {
        long max;
        synchronized (this.b) {
            max = Math.max(this.S.getLong(com.huawei.openalliance.ad.constant.w.I, 1800000L), 300000L);
        }
        return max;
    }

    public int G() {
        int intValue;
        synchronized (this.b) {
            try {
                Map<String, String> map = this.L;
                Integer F = map != null ? com.huawei.openalliance.ad.utils.bc.F(map.get(com.huawei.openalliance.ad.constant.w.H)) : null;
                intValue = (F != null && F.intValue() > 0) ? F.intValue() : 0;
            } finally {
            }
        }
        return intValue;
    }

    public String H() {
        String V2;
        synchronized (this.b) {
            try {
                Map<String, String> map = this.L;
                V2 = map != null ? com.huawei.openalliance.ad.utils.bc.V(map.get(com.huawei.openalliance.ad.constant.w.J)) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return V2;
    }

    public int I() {
        int i2;
        synchronized (this.b) {
            i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.C, 5000);
        }
        return i2;
    }

    public int J() {
        int i2;
        synchronized (this.b) {
            try {
                Integer F = !com.huawei.openalliance.ad.utils.al.Code(this.L) ? com.huawei.openalliance.ad.utils.bc.F(this.L.get(com.huawei.openalliance.ad.constant.w.K)) : null;
                i2 = 35;
                if (F != null && F.intValue() >= 35) {
                    i2 = F.intValue();
                }
            } finally {
            }
        }
        return i2;
    }

    public int K() {
        int intValue;
        synchronized (this.b) {
            try {
                Integer F = !com.huawei.openalliance.ad.utils.al.Code(this.L) ? com.huawei.openalliance.ad.utils.bc.F(this.L.get(com.huawei.openalliance.ad.constant.w.M)) : null;
                intValue = (F != null && F.intValue() >= 10) ? F.intValue() : 15;
            } finally {
            }
        }
        return intValue;
    }

    public int L() {
        int i2;
        synchronized (this.b) {
            i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.L, 0);
        }
        return i2;
    }

    public int M() {
        int intValue;
        synchronized (this.b) {
            try {
                Map<String, String> map = this.L;
                Integer F = map != null ? com.huawei.openalliance.ad.utils.bc.F(map.get(com.huawei.openalliance.ad.constant.w.N)) : null;
                intValue = (F != null && F.intValue() > 0) ? F.intValue() : 56;
            } finally {
            }
        }
        return intValue;
    }

    public int N() {
        int intValue;
        synchronized (this.b) {
            try {
                Map<String, String> map = this.L;
                Integer F = map != null ? com.huawei.openalliance.ad.utils.bc.F(map.get(com.huawei.openalliance.ad.constant.w.P)) : null;
                intValue = (F != null && F.intValue() > 0) ? F.intValue() : 16;
            } finally {
            }
        }
        return intValue;
    }

    public int O() {
        int intValue;
        synchronized (this.b) {
            try {
                Map<String, String> map = this.L;
                Integer F = map != null ? com.huawei.openalliance.ad.utils.bc.F(map.get(com.huawei.openalliance.ad.constant.w.Q)) : null;
                intValue = (F != null && F.intValue() > 0) ? F.intValue() : 36;
            } finally {
            }
        }
        return intValue;
    }

    public int P() {
        int intValue;
        synchronized (this.b) {
            synchronized (this.b) {
                try {
                    Map<String, String> map = this.L;
                    Integer F = map != null ? com.huawei.openalliance.ad.utils.bc.F(map.get(com.huawei.openalliance.ad.constant.w.T)) : null;
                    intValue = (F != null && F.intValue() >= 0) ? F.intValue() : 60;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return intValue;
    }

    public int Q() {
        int intValue;
        synchronized (this.b) {
            synchronized (this.b) {
                try {
                    Map<String, String> map = this.L;
                    Integer F = map != null ? com.huawei.openalliance.ad.utils.bc.F(map.get(com.huawei.openalliance.ad.constant.w.W)) : null;
                    intValue = (F != null && F.intValue() > 0) ? F.intValue() : 200;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return intValue;
    }

    public Map<String, String> R() {
        Map<String, String> map;
        synchronized (this.b) {
            synchronized (this.b) {
                try {
                    Map<String, String> map2 = this.L;
                    map = map2 != null ? (Map) com.huawei.openalliance.ad.utils.ad.V(map2.get(com.huawei.openalliance.ad.constant.w.U), Map.class, new Class[0]) : null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return map;
    }

    public long S() {
        long j;
        synchronized (this.b) {
            j = this.S.getLong(com.huawei.openalliance.ad.constant.w.V, 1800000L);
        }
        return j;
    }

    public Long T() {
        Long valueOf;
        synchronized (this.b) {
            valueOf = Long.valueOf(this.S.getLong(com.huawei.openalliance.ad.constant.w.ab, 0L));
        }
        return valueOf;
    }

    public int U() {
        int i2;
        synchronized (this.b) {
            i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.ac, 0);
        }
        return i2;
    }

    public int V() {
        int i2;
        synchronized (this.b) {
            i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.B, 3000);
        }
        return i2;
    }

    public String W() {
        String string;
        synchronized (this.b) {
            string = this.S.getString(com.huawei.openalliance.ad.constant.w.ad, null);
        }
        return string;
    }

    public int X() {
        int i2;
        synchronized (this.b) {
            i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.ae, 100);
        }
        return i2;
    }

    public String Y() {
        String string;
        synchronized (this.b) {
            string = this.S.getString(com.huawei.openalliance.ad.constant.w.af, this.c);
        }
        return string;
    }

    public int Z() {
        int i2;
        synchronized (this.b) {
            i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.S, ay());
        }
        return i2;
    }

    public int a() {
        int i2;
        synchronized (this.b) {
            i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.f5778a, 2000);
        }
        return i2;
    }

    public boolean aa() {
        boolean z;
        synchronized (this.b) {
            z = this.S.getBoolean("full_screen_notify", true);
        }
        return z;
    }

    public int ab() {
        int i2;
        synchronized (this.b) {
            i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.ai, 0);
        }
        return i2;
    }

    public int ac() {
        synchronized (this.b) {
            try {
                if (!cp.Code(this.d).V()) {
                    return 0;
                }
                return this.S.getInt(com.huawei.openalliance.ad.constant.w.aq, 0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int ad() {
        int i2;
        synchronized (this.b) {
            i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.aj, 0) * 1000;
        }
        return i2;
    }

    public boolean ae() {
        boolean z;
        synchronized (this.b) {
            z = this.S.getBoolean(com.huawei.openalliance.ad.constant.w.ak, false);
        }
        return z;
    }

    public int af() {
        synchronized (this.b) {
            try {
                Integer F = !com.huawei.openalliance.ad.utils.al.Code(this.L) ? com.huawei.openalliance.ad.utils.bc.F(this.L.get("preRequest")) : null;
                if (F == null) {
                    return 0;
                }
                return F.intValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean ag() {
        boolean z;
        synchronized (this.b) {
            try {
                Map<String, String> map = this.L;
                Integer F = map != null ? com.huawei.openalliance.ad.utils.bc.F(map.get(com.huawei.openalliance.ad.constant.w.X)) : null;
                if (F != null) {
                    z = true;
                    if (F.intValue() == 1) {
                    }
                }
                z = false;
            } finally {
            }
        }
        return z;
    }

    public long ah() {
        long j;
        synchronized (this.b) {
            j = this.S.getLong(com.huawei.openalliance.ad.constant.w.b, 0L);
        }
        return j;
    }

    public int ai() {
        int i2;
        synchronized (this.b) {
            i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.as, 30);
        }
        return i2;
    }

    public String aj() {
        String string;
        synchronized (this.b) {
            string = this.S.getString(com.huawei.openalliance.ad.constant.w.ar, "");
        }
        return string;
    }

    public Set<String> ak() {
        Set<String> stringSet;
        synchronized (this.b) {
            stringSet = this.S.getStringSet(com.huawei.openalliance.ad.constant.w.at, new HashSet());
        }
        return stringSet;
    }

    public boolean al() {
        synchronized (this.b) {
            try {
                if (!com.huawei.openalliance.ad.utils.q.V(this.d)) {
                    return false;
                }
                fh.Code(Code, "isSingleMediaPlayerInstance, is tv");
                Set<String> stringSet = this.S.getStringSet(com.huawei.openalliance.ad.constant.w.au, new HashSet());
                String Code2 = com.huawei.openalliance.ad.utils.q.Code();
                if (!com.huawei.openalliance.ad.utils.ag.Code(stringSet) && !TextUtils.isEmpty(Code2)) {
                    return com.huawei.openalliance.ad.utils.bc.Code(stringSet, Code2.toUpperCase(Locale.ENGLISH));
                }
                return true;
            } finally {
            }
        }
    }

    public int am() {
        int i2;
        synchronized (this.b) {
            try {
                Map<String, String> map = this.L;
                i2 = 0;
                int Code2 = (map == null || TextUtils.isEmpty(map.get(com.huawei.openalliance.ad.constant.w.am))) ? 0 : com.huawei.openalliance.ad.utils.bc.Code(this.L.get(com.huawei.openalliance.ad.constant.w.am), 0);
                if (Code2 == 0 || Code2 == 1) {
                    i2 = Code2;
                }
            } finally {
            }
        }
        return i2;
    }

    public String an() {
        String string;
        synchronized (this.b) {
            string = this.S.getString("sha256", "");
        }
        return string;
    }

    public long ao() {
        synchronized (this.b) {
            try {
                Map<String, String> map = this.L;
                if (map == null) {
                    return 5000L;
                }
                String str = map.get(com.huawei.openalliance.ad.constant.w.aw);
                if (TextUtils.isEmpty(str)) {
                    return 5000L;
                }
                long Code2 = com.huawei.openalliance.ad.utils.bc.Code(str, 5L);
                return Code2 >= 0 ? Code2 * 1000 : 5000L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Map<String, String> ap() {
        Map<String, String> map;
        synchronized (this.b) {
            try {
                String packageName = this.d.getPackageName();
                Map<String, String> map2 = this.L;
                Map map3 = map2 != null ? (Map) com.huawei.openalliance.ad.utils.ad.V(map2.get(com.huawei.openalliance.ad.constant.w.ax), Map.class, new Class[0]) : null;
                return (map3 == null || !map3.containsKey(packageName) || (map = (Map) com.huawei.openalliance.ad.utils.ad.V((String) map3.get(packageName), Map.class, new Class[0])) == null) ? new HashMap() : map;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long aq() {
        long j;
        synchronized (this.b) {
            j = this.S.getLong(com.huawei.openalliance.ad.constant.w.aD, 0L);
        }
        return j;
    }

    public Map<String, String> ar() {
        Map<String, String> map;
        try {
            synchronized (this.b) {
                try {
                    Map<String, String> map2 = this.L;
                    map = map2 != null ? (Map) com.huawei.openalliance.ad.utils.ad.V(map2.get(com.huawei.openalliance.ad.constant.w.aF), Map.class, new Class[0]) : null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return map;
        } catch (Throwable th2) {
            fh.Z(Code, "getIconListTitleMap err: %s", th2.getClass().getSimpleName());
            return null;
        }
    }

    public Map<String, String> as() {
        Map<String, String> map;
        try {
            synchronized (this.b) {
                try {
                    Map<String, String> map2 = this.L;
                    map = map2 != null ? (Map) com.huawei.openalliance.ad.utils.ad.V(map2.get(com.huawei.openalliance.ad.constant.w.aG), Map.class, new Class[0]) : null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return map;
        } catch (Throwable th2) {
            fh.Z(Code, "getSingleSlotAdsCountMap err: %s", th2.getClass().getSimpleName());
            return null;
        }
    }

    public int at() {
        return Code(com.huawei.openalliance.ad.constant.w.aH, 1000);
    }

    public int b() {
        int i2;
        synchronized (this.b) {
            try {
                int L = 1 == Z() ? L() : 2000;
                if (com.huawei.openalliance.ad.utils.q.V(this.d)) {
                    L = a();
                }
                i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.D, L);
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    public long c() {
        long j;
        synchronized (this.b) {
            j = this.S.getLong(com.huawei.openalliance.ad.constant.w.c, 300L);
        }
        return j;
    }

    public int d() {
        int i2;
        synchronized (this.b) {
            i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.d, 0);
        }
        return i2;
    }

    public int e() {
        int i2;
        synchronized (this.b) {
            i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.e, 0);
        }
        return i2;
    }

    public String f() {
        String string;
        synchronized (this.b) {
            string = this.S.getString(com.huawei.openalliance.ad.constant.w.f, "");
        }
        return string;
    }

    public boolean g() {
        boolean z;
        synchronized (this.b) {
            z = this.S.getBoolean(com.huawei.openalliance.ad.constant.w.j, false);
        }
        return z;
    }

    public long h() {
        long Code2 = Code(com.huawei.openalliance.ad.constant.w.l, 5L) * 60000;
        if (Code2 < 0) {
            return 300000L;
        }
        return Code2;
    }

    public boolean i() {
        boolean z;
        synchronized (this.b) {
            z = this.S.getBoolean(com.huawei.openalliance.ad.constant.w.k, true);
        }
        return z;
    }

    public long j() {
        long j;
        synchronized (this.b) {
            j = this.S.getLong(com.huawei.openalliance.ad.constant.w.m, 0L);
        }
        return j;
    }

    public int k() {
        int i2;
        synchronized (this.b) {
            i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.h, 360);
        }
        return i2;
    }

    public long l() {
        long j;
        synchronized (this.b) {
            j = this.S.getLong(com.huawei.openalliance.ad.constant.w.i, 0L);
        }
        return j;
    }

    public boolean m() {
        Integer Code2 = com.huawei.openalliance.ad.utils.bd.Code(ax(), 1);
        return Code2 != null && Code2.intValue() == 1;
    }

    public Set<String> n() {
        Set<String> stringSet;
        synchronized (this.b) {
            stringSet = this.S.getStringSet(com.huawei.openalliance.ad.constant.w.p, com.huawei.openalliance.ad.constant.aa.Code);
        }
        return stringSet;
    }

    public int o() {
        int i2;
        synchronized (this.b) {
            i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.q, 0);
        }
        return i2;
    }

    public long p() {
        long j;
        synchronized (this.b) {
            j = this.S.getLong(com.huawei.openalliance.ad.constant.w.s, 30L);
        }
        return j;
    }

    public long q() {
        long j;
        synchronized (this.b) {
            j = this.S.getInt(com.huawei.openalliance.ad.constant.w.u, 60);
        }
        return j;
    }

    public long r() {
        long j;
        synchronized (this.b) {
            j = this.S.getLong(com.huawei.openalliance.ad.constant.w.t, 120L);
        }
        return j;
    }

    public int s() {
        int i2;
        synchronized (this.b) {
            i2 = this.S.getInt(com.huawei.openalliance.ad.constant.w.n, com.huawei.openalliance.ad.constant.x.e);
        }
        return i2;
    }

    public String t() {
        String string;
        synchronized (this.b) {
            string = this.S.getString("country_code", null);
        }
        return string;
    }

    public float u() {
        float f2;
        synchronized (this.b) {
            f2 = this.S.getFloat(com.huawei.openalliance.ad.constant.w.x, 0.05f);
        }
        return f2;
    }

    public int v() {
        try {
            return ((Integer) Class.forName("com.huawei.openalliance.ad.ppskit.utils.SdkSpFunctionWrapper").getMethod("getAdsCoreSelection", null).invoke(null, null)).intValue();
        } catch (Throwable unused) {
            fh.V(Code, "function wrapper not found");
            int i2 = 1;
            if (!cp.V(this.d) && cp.Code(this.d).V()) {
                return 1;
            }
            synchronized (this.b) {
                try {
                    String Code2 = com.huawei.openalliance.ad.utils.bg.Code(this.d, com.huawei.openalliance.ad.constant.x.bS);
                    if (!TextUtils.isEmpty(Code2)) {
                        int i3 = com.huawei.openalliance.ad.constant.f.Z.equalsIgnoreCase(Code2) ? 1 : com.huawei.openalliance.ad.constant.f.B.equalsIgnoreCase(Code2) ? 0 : com.huawei.openalliance.ad.constant.f.C.equalsIgnoreCase(Code2) ? 2 : -1;
                        if (i3 != -1) {
                            return i3;
                        }
                    }
                    if (cp.V(this.d) && !cp.Code(this.d).V()) {
                        i2 = 0;
                    }
                    return this.S.getInt(com.huawei.openalliance.ad.constant.w.Y, i2);
                } finally {
                }
            }
        }
    }

    public String w() {
        String string;
        synchronized (this.b) {
            string = this.S.getString(com.huawei.openalliance.ad.constant.w.aa, "");
        }
        return string;
    }

    public int x() {
        int intValue;
        synchronized (this.b) {
            synchronized (this.b) {
                try {
                    Map<String, String> map = this.L;
                    Integer F = map != null ? com.huawei.openalliance.ad.utils.bc.F(map.get(com.huawei.openalliance.ad.constant.w.y)) : null;
                    intValue = (F != null && F.intValue() > 0) ? F.intValue() : 10;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return intValue;
    }

    public int y() {
        synchronized (this.b) {
            try {
                Map<String, String> map = this.L;
                Integer F = map != null ? com.huawei.openalliance.ad.utils.bc.F(map.get(com.huawei.openalliance.ad.constant.w.z)) : null;
                if (F != null && F.intValue() >= 0) {
                    if (F.intValue() <= 4) {
                        return F.intValue();
                    }
                    return 0;
                }
                return 0;
            } finally {
            }
        }
    }

    public String z() {
        String V2;
        synchronized (this.b) {
            try {
                Map<String, String> map = this.L;
                V2 = map != null ? com.huawei.openalliance.ad.utils.bc.V(map.get(com.huawei.openalliance.ad.constant.w.A)) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return V2;
    }

    private long Code(String str, long j) {
        if (com.huawei.openalliance.ad.utils.bc.Code(str)) {
            return j;
        }
        synchronized (this.b) {
            try {
                Map<String, String> map = this.L;
                if (map == null) {
                    return j;
                }
                return com.huawei.openalliance.ad.utils.bc.Code(map.get(str), j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static ej I(Context context) {
        ej ejVar;
        synchronized (f5363a) {
            try {
                if (D == null) {
                    D = new ej(context);
                }
                ejVar = D;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ejVar;
    }

    public void B(int i2) {
        synchronized (this.b) {
            if (i2 > 0) {
                try {
                    this.S.edit().putInt(com.huawei.openalliance.ad.constant.w.ae, i2).commit();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void C(String str) {
        synchronized (this.b) {
            this.S.edit().putString("sha256", str).commit();
        }
    }

    public boolean D(String str) {
        boolean equals;
        synchronized (this.b) {
            try {
                Map<String, String> map = this.L;
                equals = "1".equals(map != null ? map.get(com.huawei.openalliance.ad.constant.w.aA) : null);
            } catch (Throwable th) {
                throw th;
            }
        }
        return equals;
    }

    public String F(String str) {
        if (com.huawei.openalliance.ad.utils.bc.Code(str)) {
            return null;
        }
        synchronized (this.b) {
            try {
                if (com.huawei.openalliance.ad.utils.al.Code(this.L)) {
                    return null;
                }
                return this.L.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int L(String str) {
        int Code2;
        synchronized (this.b) {
            try {
                Map<String, String> map = this.L;
                Code2 = (map != null ? com.huawei.openalliance.ad.utils.bc.Code(map.get(com.huawei.openalliance.ad.constant.w.aB), 60) : 60) * 60000;
            } catch (Throwable th) {
                throw th;
            }
        }
        return Code2;
    }

    public void S(int i2) {
        synchronized (this.b) {
            this.S.edit().putInt(com.huawei.openalliance.ad.constant.w.ag, i2).commit();
        }
    }

    public int V(Context context) {
        int i2;
        synchronized (this.b) {
            try {
                boolean h2 = com.huawei.openalliance.ad.utils.z.h(context);
                i2 = h2 ? 98 : 64;
                int i3 = h2 ? 119 : 85;
                Map<String, String> map = this.L;
                Integer F = map != null ? com.huawei.openalliance.ad.utils.bc.F(map.get(com.huawei.openalliance.ad.constant.w.O)) : null;
                if (F != null && F.intValue() > 0 && F.intValue() <= i3) {
                    i2 = F.intValue();
                }
            } finally {
            }
        }
        return i2;
    }

    public void Z(int i2) {
        synchronized (this.b) {
            if (i2 > 0) {
                try {
                    this.S.edit().putInt(com.huawei.openalliance.ad.constant.w.ac, i2).commit();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public int a(String str) {
        int i2;
        synchronized (this.b) {
            try {
                Map<String, String> map = this.L;
                int i3 = i;
                if (map != null) {
                    i3 = com.huawei.openalliance.ad.utils.bc.Code(map.get(com.huawei.openalliance.ad.constant.w.aC), i);
                }
                i2 = i3 * 60000;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    public static ej Code(Context context) {
        return I(context);
    }

    public void B(String str) {
        synchronized (this.b) {
            this.S.edit().putString(com.huawei.openalliance.ad.constant.w.ar, str).commit();
        }
    }

    public boolean C() {
        synchronized (this.b) {
            try {
                return this.S.getInt(com.huawei.openalliance.ad.constant.w.Z, 0) == 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void F(int i2) {
        synchronized (this.b) {
            this.S.edit().putInt(com.huawei.openalliance.ad.constant.w.ai, i2).commit();
        }
    }

    public void I(int i2) {
        synchronized (this.b) {
            SharedPreferences.Editor edit = this.S.edit();
            edit.putInt(com.huawei.openalliance.ad.constant.w.q, i2);
            edit.commit();
        }
    }

    public boolean S(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Map<String, String> map = this.L;
        List list = (List) com.huawei.openalliance.ad.utils.ad.V(map != null ? map.get(com.huawei.openalliance.ad.constant.w.g) : null, List.class, String.class);
        return list == null ? com.huawei.openalliance.ad.constant.dh.V(str) : list.contains(str);
    }

    public void V(int i2) {
        synchronized (this.b) {
            this.S.edit().putInt(com.huawei.openalliance.ad.constant.w.f5778a, i2).commit();
        }
    }

    public void Z(long j) {
        if (j <= 0) {
            return;
        }
        synchronized (this.b) {
            this.S.edit().putLong(com.huawei.openalliance.ad.constant.w.aD, j).commit();
        }
    }

    private void B(boolean z) {
        synchronized (this.b) {
            this.S.edit().putBoolean(com.huawei.openalliance.ad.constant.w.al, z).commit();
        }
    }

    public String Code() {
        String string;
        synchronized (this.b) {
            string = this.S.getString(com.huawei.openalliance.ad.constant.w.ap, "");
        }
        return string;
    }

    public void I(long j) {
        synchronized (this.b) {
            this.S.edit().putLong(com.huawei.openalliance.ad.constant.w.b, j).commit();
        }
    }

    public void V(long j) {
        synchronized (this.b) {
            if (j > 0) {
                try {
                    this.S.edit().putLong(com.huawei.openalliance.ad.constant.w.ab, j).commit();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void Z(String str) {
        synchronized (this.b) {
            try {
                if (!com.huawei.openalliance.ad.utils.bc.Code(str)) {
                    this.S.edit().putString(com.huawei.openalliance.ad.constant.w.af, str).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void V(SharedPreferences.Editor editor, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            editor.putString(com.huawei.openalliance.ad.constant.w.an, jSONObject.toString());
            this.L = (Map) com.huawei.openalliance.ad.utils.ad.V(jSONObject.toString(), Map.class, new Class[0]);
        } catch (JSONException unused) {
            fh.Z(Code, "putConfigMap JSONException");
        }
    }

    public void Code(int i2) {
        synchronized (this.b) {
            this.S.edit().putInt(com.huawei.openalliance.ad.constant.w.L, i2).commit();
        }
    }

    public void I(String str) {
        synchronized (this.b) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    this.S.edit().putString(com.huawei.openalliance.ad.constant.w.o, str).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Z(boolean z) {
        synchronized (this.b) {
            this.S.edit().putBoolean(com.huawei.openalliance.ad.constant.w.ak, z).commit();
        }
    }

    public void Code(long j) {
        synchronized (this.b) {
            this.S.edit().putLong(com.huawei.openalliance.ad.constant.w.i, j).commit();
        }
    }

    public void I(boolean z) {
        synchronized (this.b) {
            this.S.edit().putBoolean("full_screen_notify", z).commit();
        }
    }

    public void V(String str) {
        synchronized (this.b) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    this.S.edit().putString(com.huawei.openalliance.ad.constant.w.ad, str).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void Code(SharedPreferences.Editor editor, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("trustAppList", jSONObject);
            Code(editor, com.huawei.openalliance.ad.constant.w.ap, jSONObject2.toString());
        } catch (JSONException unused) {
            fh.Z(Code, "putTrustAppList JSONException");
        }
    }

    public void V(boolean z) {
        synchronized (this.b) {
            this.S.edit().putBoolean(com.huawei.openalliance.ad.constant.w.k, z).commit();
        }
    }

    private void Code(SharedPreferences.Editor editor, String str, Integer num) {
        if (num != null) {
            editor.putInt(str, num.intValue());
        }
    }

    private void Code(SharedPreferences.Editor editor, String str, Integer num, int i2) {
        if (num != null) {
            editor.putInt(str, num.intValue());
        } else {
            editor.putInt(str, i2);
        }
    }

    private void Code(SharedPreferences.Editor editor, String str, Long l) {
        if (l != null) {
            editor.putLong(str, l.longValue());
        }
    }

    private void Code(SharedPreferences.Editor editor, String str, String str2) {
        if (str2 != null) {
            editor.putString(str, str2);
        }
    }

    @SuppressLint({"ApplySharedPref"})
    public void Code(AppConfigRsp appConfigRsp) {
        synchronized (this.b) {
            try {
                SharedPreferences.Editor edit = this.S.edit();
                edit.putLong(com.huawei.openalliance.ad.constant.w.V, appConfigRsp.f().longValue());
                edit.putLong(com.huawei.openalliance.ad.constant.w.I, appConfigRsp.h().longValue());
                edit.putInt(com.huawei.openalliance.ad.constant.w.Z, appConfigRsp.g());
                edit.putInt(com.huawei.openalliance.ad.constant.w.B, appConfigRsp.C());
                edit.putInt(com.huawei.openalliance.ad.constant.w.C, appConfigRsp.S());
                Code(edit, com.huawei.openalliance.ad.constant.w.S, appConfigRsp.F());
                edit.putInt("splash_skip_area", appConfigRsp.D());
                if (com.huawei.openalliance.ad.utils.q.V(this.d)) {
                    Code(edit, com.huawei.openalliance.ad.constant.w.D, appConfigRsp.B());
                } else {
                    Code(edit, com.huawei.openalliance.ad.constant.w.D, appConfigRsp.B(), 2000);
                }
                edit.putLong(com.huawei.openalliance.ad.constant.w.c, appConfigRsp.Z());
                edit.putInt(com.huawei.openalliance.ad.constant.w.d, appConfigRsp.I());
                Code(edit, com.huawei.openalliance.ad.constant.w.h, appConfigRsp.L());
                edit.putLong(com.huawei.openalliance.ad.constant.w.i, System.currentTimeMillis());
                edit.putString(com.huawei.openalliance.ad.constant.w.o, appConfigRsp.a());
                edit.putLong(com.huawei.openalliance.ad.constant.w.r, appConfigRsp.c());
                edit.putFloat(com.huawei.openalliance.ad.constant.w.x, (float) appConfigRsp.i());
                Code(edit, com.huawei.openalliance.ad.constant.w.s, appConfigRsp.d());
                Code(edit, com.huawei.openalliance.ad.constant.w.t, appConfigRsp.e());
                Code(edit, com.huawei.openalliance.ad.constant.w.Y, appConfigRsp.j());
                edit.putString(com.huawei.openalliance.ad.constant.w.aa, appConfigRsp.k());
                V(edit, appConfigRsp.l());
                Code(edit, com.huawei.openalliance.ad.constant.w.u, appConfigRsp.m());
                Code(edit, appConfigRsp.V());
                Code(edit, com.huawei.openalliance.ad.constant.w.aq, appConfigRsp.n());
                Code(edit, com.huawei.openalliance.ad.constant.w.aj, appConfigRsp.o());
                Code(edit, com.huawei.openalliance.ad.constant.w.as, appConfigRsp.p());
                Code(appConfigRsp.q());
                Code(edit, "sha256", appConfigRsp.r());
                List<String> b = appConfigRsp.b();
                if (!com.huawei.openalliance.ad.utils.ag.Code(b)) {
                    edit.putStringSet(com.huawei.openalliance.ad.constant.w.p, new HashSet(b));
                }
                edit.commit();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Code(String str) {
        synchronized (this.b) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    this.S.edit().putString("country_code", str).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Code(List<String> list) {
        synchronized (this.b) {
            try {
                if (!com.huawei.openalliance.ad.utils.ag.Code(list)) {
                    this.S.edit().putStringSet(com.huawei.openalliance.ad.constant.w.au, com.huawei.openalliance.ad.utils.ag.Code(list, true)).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void Code(Map.Entry<String, ?> entry, SharedPreferences.Editor editor) {
        if (entry == null || editor == null) {
            return;
        }
        Object value = entry.getValue();
        String key = entry.getKey();
        if (value instanceof Integer) {
            editor.putInt(key, ((Integer) value).intValue());
            return;
        }
        if (value instanceof Boolean) {
            editor.putBoolean(key, ((Boolean) value).booleanValue());
            return;
        }
        if (value instanceof Long) {
            editor.putLong(key, ((Long) value).longValue());
            return;
        }
        if (value instanceof Float) {
            editor.putFloat(key, ((Float) value).floatValue());
        } else if (value instanceof String) {
            editor.putString(key, (String) value);
        } else if (value instanceof Set) {
            editor.putStringSet(key, new HashSet((Set) value));
        }
    }

    public void Code(Set<String> set) {
        synchronized (this.b) {
            try {
                SharedPreferences.Editor edit = this.S.edit();
                if (com.huawei.openalliance.ad.utils.ag.Code(set)) {
                    edit.putStringSet(com.huawei.openalliance.ad.constant.w.at, null);
                } else {
                    edit.putStringSet(com.huawei.openalliance.ad.constant.w.at, set);
                }
                edit.commit();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Code(boolean z) {
        synchronized (this.b) {
            this.S.edit().putBoolean(com.huawei.openalliance.ad.constant.w.j, z).commit();
        }
    }
}
