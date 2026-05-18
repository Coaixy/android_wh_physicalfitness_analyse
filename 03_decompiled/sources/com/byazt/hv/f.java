package com.byazt.hv;

import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.zjwh.android_wh_physicalfitness.utils.DeviceInfo;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 26, 107})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class f {
    public static volatile boolean ab = false;
    public static volatile String ax = null;
    public static volatile boolean by = false;
    public static volatile boolean c = false;
    public static volatile boolean dw = false;
    public static volatile String e = null;
    public static volatile String eb = null;
    public static volatile String ek = null;
    public static volatile String f = null;
    public static volatile boolean gi = false;
    public static volatile boolean i = false;
    public static volatile String ix = "";
    public static volatile String iy;
    public static volatile TelephonyManager j;
    public static volatile String k;
    public static volatile String l;
    public static volatile String lg;
    public static volatile String mi;
    public static volatile boolean mp;
    public static volatile boolean p;
    public static volatile String q;
    public static volatile boolean qj;
    public static volatile String re;
    public static String st;
    public static volatile String t;
    public static volatile WifiInfo uh;
    public static volatile long ut;
    public static volatile String vr;
    public static volatile boolean wy;
    public static volatile boolean x;
    public static volatile WifiManager yq;
    public static volatile boolean z;
    public static AtomicBoolean dm = new AtomicBoolean(false);
    public static volatile String m = "";
    public static volatile String v = "";
    public static volatile boolean sl = true;
    public static volatile String g = null;
    public static AtomicBoolean jf = new AtomicBoolean(false);
    public static AtomicBoolean y = new AtomicBoolean(false);

    private static String ab() {
        if (mp) {
            return g;
        }
        synchronized (f.class) {
            try {
                if (mp) {
                    return g;
                }
                g = wy();
                mp = true;
                return g;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String ax() {
        dw();
        return ax;
    }

    private static String c() {
        if (dw) {
            return mi;
        }
        synchronized (f.class) {
            try {
                if (dw) {
                    return mi;
                }
                mi = lg();
                dw = true;
                return mi;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String dm() {
        com.byazt.cy.k f2 = dm.iy().f();
        if (f2 != null && !f2.l()) {
            return null;
        }
        if (TextUtils.isEmpty(q) && !wy) {
            synchronized (f.class) {
                try {
                    if (wy) {
                        return q;
                    }
                    if (Build.VERSION.SDK_INT >= 28) {
                        try {
                            q = Build.getSerial();
                        } catch (Throwable unused) {
                        }
                    } else {
                        q = Build.SERIAL;
                    }
                    wy = true;
                    return q;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return q;
    }

    private static void dw() {
        String str;
        String str2;
        String str3;
        if (ab) {
            return;
        }
        synchronized (f.class) {
            try {
                if (ab) {
                    return;
                }
                TelephonyManager st2 = st();
                String str4 = null;
                try {
                    str = st2.getNetworkOperator();
                } catch (Throwable unused) {
                    str = null;
                }
                if (TextUtils.isEmpty(str) || str.length() < 5) {
                    str = v();
                }
                try {
                    str2 = st2.getSimOperatorName();
                } catch (Throwable unused2) {
                    str2 = null;
                }
                if (TextUtils.isEmpty(str) || str.length() <= 4) {
                    str3 = null;
                } else {
                    str4 = str.substring(0, 3);
                    str3 = str.substring(3);
                }
                if (!TextUtils.isEmpty(str4)) {
                    t = str4;
                }
                if (!TextUtils.isEmpty(str3)) {
                    ek = str3;
                }
                if (!TextUtils.isEmpty(str2)) {
                    iy = str2;
                }
                try {
                    gi();
                } catch (Throwable th) {
                    com.byazt.hd.ax.st(th);
                }
                ab = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static String e() {
        dw();
        return e;
    }

    public static boolean eb() {
        return i;
    }

    public static String ek() {
        dw();
        return ek;
    }

    public static String f() {
        if (!TextUtils.isEmpty(ix)) {
            return ix;
        }
        String st2 = com.byazt.hd.dw.st();
        ix = st2;
        return st2;
    }

    private static WifiManager g() {
        if (yq != null) {
            return yq;
        }
        synchronized (f.class) {
            try {
                if (yq != null) {
                    return yq;
                }
                yq = (WifiManager) jf.getContext().getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
                return yq;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static synchronized void gi() {
        String valueOf;
        String valueOf2;
        synchronized (f.class) {
            if (by) {
                return;
            }
            synchronized (f.class) {
                by = true;
                SubscriptionManager subscriptionManager = (SubscriptionManager) jf.getContext().getSystemService("telephony_subscription_service");
                if (subscriptionManager.getActiveSubscriptionInfoCount() < 2) {
                    return;
                }
                List<SubscriptionInfo> activeSubscriptionInfoList = subscriptionManager.getActiveSubscriptionInfoList();
                if (activeSubscriptionInfoList.size() < 2) {
                    return;
                }
                for (int i2 = 0; i2 < 2; i2++) {
                    SubscriptionInfo subscriptionInfo = activeSubscriptionInfoList.get(i2);
                    if (Build.VERSION.SDK_INT >= 29) {
                        valueOf = subscriptionInfo.getMccString();
                        valueOf2 = subscriptionInfo.getMncString();
                    } else {
                        valueOf = String.valueOf(subscriptionInfo.getMcc());
                        valueOf2 = String.valueOf(subscriptionInfo.getMnc());
                    }
                    if (i2 == 0) {
                        if (!TextUtils.isEmpty(valueOf)) {
                            t = valueOf;
                        }
                        if (!TextUtils.isEmpty(valueOf2)) {
                            ek = valueOf2;
                        }
                    } else {
                        if (!TextUtils.isEmpty(valueOf)) {
                            ax = valueOf;
                        }
                        if (!TextUtils.isEmpty(valueOf2)) {
                            e = valueOf2;
                        }
                    }
                }
            }
        }
    }

    private static void i() {
        synchronized (f.class) {
            try {
                if (p) {
                    return;
                }
                if (x) {
                    return;
                }
                if (com.byazt.ixa.ix.st(jf.getContext(), "android.permission.READ_PHONE_STATE") == 0) {
                    x = true;
                    TelephonyManager st2 = st();
                    if (st2 == null) {
                        return;
                    }
                    try {
                        eb = st2.getImei();
                    } catch (Throwable unused) {
                    }
                    p = true;
                    com.byazt.br.l.ix(6, eb);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static WifiInfo ix() {
        com.byazt.cy.k f2 = dm.iy().f();
        if (f2 != null && (!f2.k() || !f2.st())) {
            return uh;
        }
        if (uh != null) {
            return uh;
        }
        synchronized (f.class) {
            try {
                if (uh != null) {
                    return uh;
                }
                WifiManager g2 = g();
                if (g2 == null) {
                    return uh;
                }
                uh = g2.getConnectionInfo();
                return uh;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String iy() {
        dw();
        return iy;
    }

    private static void jf() {
        synchronized (f.class) {
            try {
                if (i) {
                    return;
                }
                k = qj();
                com.byazt.br.l.ix(9, k);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String k() {
        if (!TextUtils.isEmpty(f)) {
            return f;
        }
        String valueOf = String.valueOf(Build.TIME);
        f = valueOf;
        return valueOf;
    }

    public static String l() {
        if (!TextUtils.isEmpty(l)) {
            return l;
        }
        String str = ix.st().get("did", st);
        l = str;
        return str;
    }

    public static String lg() {
        try {
            WifiInfo ix2 = ix();
            if (ix2 == null) {
                return DeviceInfo.DEFAULT_MAC_ADDRESS;
            }
            String bssid = ix2.getBSSID();
            return TextUtils.isEmpty(bssid) ? DeviceInfo.DEFAULT_MAC_ADDRESS : bssid;
        } catch (Throwable unused) {
            return DeviceInfo.DEFAULT_MAC_ADDRESS;
        }
    }

    public static void m() {
        TelephonyManager st2;
        if (x) {
            return;
        }
        com.byazt.cy.k f2 = dm.iy().f();
        if ((f2 == null || f2.l()) && com.byazt.ixa.ix.st(jf.getContext(), "android.permission.READ_PHONE_STATE") == 0 && (st2 = st()) != null) {
            synchronized (f.class) {
                try {
                    x = true;
                    if (TextUtils.isEmpty(eb)) {
                        try {
                            eb = st2.getImei();
                        } catch (Throwable unused) {
                        }
                        com.byazt.br.l.ix(6, eb);
                    }
                    if (TextUtils.isEmpty(lg)) {
                        try {
                            lg = st2.getSubscriberId();
                        } catch (Throwable unused2) {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static String mi() {
        if (!TextUtils.isEmpty(mi) || dw) {
            return mi;
        }
        if (dm.get()) {
            return null;
        }
        dm.set(true);
        com.byazt.id.mi.ix(new com.byazt.id.lg("") { // from class: com.byazt.hv.f.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.iv.v.lg();
                f.dm.set(false);
            }
        });
        return null;
    }

    private static String p() {
        if (gi) {
            return lg;
        }
        synchronized (f.class) {
            try {
                if (gi) {
                    return lg;
                }
                if (x) {
                    return eb;
                }
                TelephonyManager st2 = st();
                if (st2 == null) {
                    return lg;
                }
                try {
                    lg = st2.getSubscriberId();
                } catch (Throwable unused) {
                }
                gi = true;
                return lg;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        if (r2.length() < 13) goto L17;
     */
    @android.annotation.SuppressLint({"TrulyRandom", "HardwareIds"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static synchronized java.lang.String qj() {
        /*
            java.lang.Class<com.byazt.hv.f> r0 = com.byazt.hv.f.class
            monitor-enter(r0)
            android.content.Context r1 = com.byazt.hv.jf.getContext()     // Catch: java.lang.Throwable -> L1a
            r2 = 0
            if (r1 != 0) goto Lc
            monitor-exit(r0)
            return r2
        Lc:
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            java.lang.String r3 = "android_id"
            java.lang.String r2 = android.provider.Settings.Secure.getString(r1, r3)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            r1 = 1
            com.byazt.hv.f.i = r1     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            goto L1c
        L1a:
            r1 = move-exception
            goto L2e
        L1c:
            boolean r1 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L1a
            if (r1 != 0) goto L2a
            int r1 = r2.length()     // Catch: java.lang.Throwable -> L1a
            r3 = 13
            if (r1 >= r3) goto L2c
        L2a:
            java.lang.String r2 = ""
        L2c:
            monitor-exit(r0)
            return r2
        L2e:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hv.f.qj():java.lang.String");
    }

    public static String re() {
        if (!TextUtils.isEmpty(k)) {
            return k;
        }
        com.byazt.cy.k f2 = dm.iy().f();
        if (f2 != null && z.k >= 4600 && !f2.re()) {
            if (z.k >= 4900) {
                return f2.ax();
            }
            return null;
        }
        if (i) {
            return k;
        }
        jf();
        return k;
    }

    public static boolean sl() {
        if (z) {
            return sl;
        }
        synchronized (f.class) {
            if (z) {
                return sl;
            }
            try {
                int simState = st().getSimState();
                if (1 == simState) {
                    sl = false;
                }
                if (simState == 0) {
                    sl = false;
                }
                z = true;
            } catch (Throwable unused) {
            }
            return sl;
        }
    }

    public static TelephonyManager st() {
        if (j != null) {
            return j;
        }
        synchronized (f.class) {
            try {
                if (j != null) {
                    return j;
                }
                j = (TelephonyManager) jf.getContext().getSystemService("phone");
                return j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String t() {
        try {
            dw();
            if (!TextUtils.isEmpty(t)) {
                return t;
            }
            if (!st(ut, 60000L)) {
                return vr;
            }
            if (!sl()) {
                return null;
            }
            int i2 = jf.getContext().getResources().getConfiguration().mcc;
            String valueOf = i2 != 0 ? String.valueOf(i2) : t;
            vr = valueOf;
            ut = System.currentTimeMillis();
            return valueOf;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String v() {
        com.byazt.cy.k f2 = dm.iy().f();
        if (f2 != null && !f2.l()) {
            return "";
        }
        if (TextUtils.isEmpty(m) && !qj) {
            synchronized (f.class) {
                try {
                    if (qj) {
                        return m;
                    }
                    TelephonyManager st2 = st();
                    if (st2 == null) {
                        return m;
                    }
                    try {
                        m = st2.getSimOperator();
                    } catch (Throwable unused) {
                    }
                    qj = true;
                    return m;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    private static String wy() {
        try {
            String l2 = com.byazt.eb.k.st().l("new_mac_address", "");
            if (!TextUtils.isEmpty(l2)) {
                JSONObject jSONObject = new JSONObject(l2);
                long j2 = jSONObject.getLong(CrashHianalyticsData.TIME);
                String l3 = com.byazt.hd.st.l(jSONObject.getString("value"));
                if (System.currentTimeMillis() - j2 <= 864000000) {
                    if (!TextUtils.isEmpty(l3)) {
                        return l3;
                    }
                }
            }
        } catch (Exception unused) {
        }
        z();
        return g;
    }

    private static String x() {
        WifiInfo ix2;
        if (c) {
            return re;
        }
        synchronized (f.class) {
            if (c) {
                return re;
            }
            try {
                ix2 = ix();
            } catch (Throwable unused) {
            }
            if (ix2 == null) {
                return re;
            }
            re = ix2.getSSID();
            c = true;
            return re;
        }
    }

    private static void z() {
        String st2 = com.byazt.iv.q.st();
        if (TextUtils.isEmpty(st2)) {
            st2 = "DU:MM:YA:DD:RE:SS";
        }
        com.byazt.eb.k.st().k("mac_address", st2);
        com.byazt.eb.k.st().k("new_mac_address", com.byazt.hd.st.ix(st2));
        g = st2;
    }

    public static String eb(Boolean bool) {
        if (!TextUtils.isEmpty(g)) {
            return g;
        }
        com.byazt.cy.k f2 = dm.iy().f();
        if (bool == null) {
            if (f2 != null && !f2.k()) {
                return f2.v();
            }
        } else {
            if (mp) {
                return g;
            }
            if (f2 != null && !bool.booleanValue()) {
                return f2.v();
            }
        }
        return ab();
    }

    public static String k(Boolean bool) {
        if (!TextUtils.isEmpty(mi)) {
            return mi;
        }
        if (bool == null) {
            com.byazt.cy.k f2 = dm.iy().f();
            if (f2 != null && (!f2.k() || !f2.st())) {
                return null;
            }
        } else {
            if (dw) {
                return mi;
            }
            if (bool.booleanValue()) {
                return null;
            }
        }
        return c();
    }

    public static String l(Boolean bool) {
        if (!TextUtils.isEmpty(re)) {
            return re;
        }
        if (bool == null) {
            com.byazt.cy.k f2 = dm.iy().f();
            if (f2 != null && (!f2.k() || !f2.st())) {
                return null;
            }
        } else {
            if (c) {
                return re;
            }
            if (bool.booleanValue()) {
                return null;
            }
        }
        return x();
    }

    public static void st(String str) {
        if (com.byazt.mw.st.st() != null) {
            com.byazt.mw.st.st().st(str);
        }
        if (TextUtils.isEmpty(str) || str.equals(l)) {
            return;
        }
        ix.st().put("did", str);
        l = str;
    }

    public static String ix(Boolean bool) {
        if (!TextUtils.isEmpty(lg)) {
            return lg;
        }
        if (bool == null) {
            com.byazt.cy.k f2 = dm.iy().f();
            if (f2 != null && !f2.l()) {
                return null;
            }
        } else if (!gi && !x) {
            if (!bool.booleanValue()) {
                return null;
            }
        } else {
            return lg;
        }
        return p();
    }

    public static String st(Boolean bool) {
        if (!TextUtils.isEmpty(eb)) {
            return eb;
        }
        com.byazt.cy.k f2 = dm.iy().f();
        if (bool == null) {
            return st(f2, f2 != null && f2.l());
        }
        if (p) {
            return eb;
        }
        return st(f2, bool.booleanValue());
    }

    private static String st(com.byazt.cy.k kVar, boolean z2) {
        if (kVar != null && !z2) {
            String m2 = kVar.m();
            eb = m2;
            com.byazt.br.l.ix(6, m2);
            return m2;
        }
        if (p) {
            return eb;
        }
        i();
        return eb;
    }

    private static boolean st(long j2, long j3) {
        return System.currentTimeMillis() - j2 > j3;
    }
}
