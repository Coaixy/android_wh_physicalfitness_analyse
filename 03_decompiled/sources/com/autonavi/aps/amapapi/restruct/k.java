package com.autonavi.aps.amapapi.restruct;

import android.content.ContentResolver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.rr;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.umeng.analytics.pro.bm;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class k {
    static long d;
    static long e;
    static long f;
    public static long g;
    static long h;
    public static HashMap<String, Long> v = new HashMap<>(36);
    public static long w = 0;
    static int x = 0;
    public static long z = 0;
    private com.autonavi.aps.amapapi.c E;

    /* renamed from: a, reason: collision with root package name */
    WifiManager f3479a;
    Context i;
    i t;
    ArrayList<rr> b = new ArrayList<>();
    ArrayList<rr> c = new ArrayList<>();
    boolean j = false;
    StringBuilder k = null;
    boolean l = true;
    boolean m = true;
    boolean n = true;
    private volatile j B = null;
    String o = null;
    TreeMap<Integer, rr> p = null;
    public boolean q = true;
    public boolean r = true;
    public boolean s = false;
    private String C = "";
    long u = 0;
    ConnectivityManager y = null;
    private long D = 30000;
    volatile boolean A = false;

    public k(Context context, WifiManager wifiManager, Handler handler) {
        this.f3479a = wifiManager;
        this.i = context;
        i iVar = new i(context, "wifiAgee", handler);
        this.t = iVar;
        iVar.a();
    }

    private void A() {
        int i;
        try {
            if (this.f3479a == null) {
                return;
            }
            try {
                i = t();
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "OPENSDK_WMW", "cwsc");
                i = 4;
            }
            if (this.b == null) {
                this.b = new ArrayList<>();
            }
            if (i == 0 || i == 1 || i == 4) {
                g();
            }
        } catch (Throwable unused) {
        }
    }

    private void B() {
        try {
            if (com.autonavi.aps.amapapi.utils.j.c(this.i, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                this.r = this.f3479a.isWifiEnabled();
            }
        } catch (Throwable unused) {
            com.autonavi.aps.amapapi.utils.d.b();
        }
    }

    private boolean C() {
        this.q = w();
        B();
        if (!this.q || !this.l) {
            return false;
        }
        if (f != 0) {
            if (com.autonavi.aps.amapapi.utils.j.b() - f < 4900 || com.autonavi.aps.amapapi.utils.j.b() - g < 1500) {
                return false;
            }
            com.autonavi.aps.amapapi.utils.j.b();
        }
        return true;
    }

    public static long b() {
        return ((com.autonavi.aps.amapapi.utils.j.b() - w) / 1000) + 1;
    }

    public static String q() {
        return String.valueOf(com.autonavi.aps.amapapi.utils.j.b() - g);
    }

    private List<rr> s() {
        List<ScanResult> list;
        if (this.f3479a != null) {
            try {
                if (com.autonavi.aps.amapapi.utils.j.c(this.i, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                    list = this.f3479a.getScanResults();
                } else {
                    com.autonavi.aps.amapapi.utils.b.a(new Exception("gst_n_aws"), "OPENSDK_WMW", "gsr_n_aws");
                    list = null;
                }
                HashMap<String, Long> hashMap = new HashMap<>(36);
                if (list != null) {
                    for (ScanResult scanResult : list) {
                        hashMap.put(scanResult.BSSID, Long.valueOf(scanResult.timestamp));
                    }
                }
                if (v.isEmpty() || !v.equals(hashMap)) {
                    v = hashMap;
                    w = com.autonavi.aps.amapapi.utils.j.b();
                }
                this.o = null;
                ArrayList arrayList = new ArrayList();
                this.C = "";
                this.B = n();
                if (a(this.B)) {
                    this.C = this.B.a();
                }
                if (list != null && list.size() > 0) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        ScanResult scanResult2 = list.get(i);
                        rr rrVar = new rr(!TextUtils.isEmpty(this.C) && this.C.equals(scanResult2.BSSID));
                        rrVar.b = scanResult2.SSID;
                        rrVar.d = scanResult2.frequency;
                        rrVar.e = scanResult2.timestamp;
                        rrVar.f3129a = rr.a(scanResult2.BSSID);
                        rrVar.c = (short) scanResult2.level;
                        short elapsedRealtime = (short) ((SystemClock.elapsedRealtime() - (scanResult2.timestamp / 1000)) / 1000);
                        rrVar.g = elapsedRealtime;
                        if (elapsedRealtime < 0) {
                            rrVar.g = (short) 0;
                        }
                        rrVar.f = com.autonavi.aps.amapapi.utils.j.b();
                        arrayList.add(rrVar);
                    }
                }
                this.t.a((List) arrayList);
                return arrayList;
            } catch (SecurityException e2) {
                this.o = e2.getMessage();
            } catch (Throwable th) {
                this.o = null;
                com.autonavi.aps.amapapi.utils.b.a(th, "WifiManagerWrapper", "getScanResults");
            }
        }
        return null;
    }

    private int t() {
        WifiManager wifiManager = this.f3479a;
        if (wifiManager != null) {
            return wifiManager.getWifiState();
        }
        return 4;
    }

    private boolean u() {
        long b = com.autonavi.aps.amapapi.utils.j.b() - d;
        if (b < 4900) {
            return false;
        }
        if (v() && b < 9900) {
            return false;
        }
        if (x > 1) {
            long j = this.D;
            if (j == 30000) {
                j = com.autonavi.aps.amapapi.utils.a.o() != -1 ? com.autonavi.aps.amapapi.utils.a.o() : 30000L;
            }
            if (Build.VERSION.SDK_INT >= 28 && b < j) {
                return false;
            }
        }
        if (this.f3479a != null) {
            d = com.autonavi.aps.amapapi.utils.j.b();
            int i = x;
            if (i < 2) {
                x = i + 1;
            }
            if (com.autonavi.aps.amapapi.utils.j.c(this.i, "WYW5kcm9pZC5wZXJtaXNzaW9uLkNIQU5HRV9XSUZJX1NUQVRF")) {
                return this.f3479a.startScan();
            }
            com.autonavi.aps.amapapi.utils.b.a(new Exception("n_cws"), "OPENSDK_WMW", "wfs_n_cws");
        }
        return false;
    }

    private boolean v() {
        if (this.y == null) {
            this.y = (ConnectivityManager) com.autonavi.aps.amapapi.utils.j.a(this.i, "connectivity");
        }
        return a(this.y);
    }

    private boolean w() {
        if (this.f3479a == null) {
            return false;
        }
        return com.autonavi.aps.amapapi.utils.j.g(this.i);
    }

    private void x() {
        if (C()) {
            long b = com.autonavi.aps.amapapi.utils.j.b();
            if (b - e >= 10000) {
                this.b.clear();
                h = g;
            }
            y();
            if (b - e >= 10000) {
                for (int i = 20; i > 0 && g == h; i--) {
                    try {
                        Thread.sleep(150L);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    private void y() {
        if (C()) {
            try {
                if (u()) {
                    f = com.autonavi.aps.amapapi.utils.j.b();
                }
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "WifiManager", "wifiScan");
            }
        }
    }

    private void z() {
        List<rr> list;
        if (h != g) {
            try {
                list = s();
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "WifiManager", "updateScanResult");
                list = null;
            }
            h = g;
            if (list == null) {
                this.b.clear();
            } else {
                this.b.clear();
                this.b.addAll(list);
            }
        }
    }

    public final ArrayList<rr> a() {
        if (!this.s) {
            return this.c;
        }
        b(true);
        return this.c;
    }

    public final WifiInfo c() {
        try {
            if (this.f3479a == null) {
                return null;
            }
            if (com.autonavi.aps.amapapi.utils.j.c(this.i, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                return this.f3479a.getConnectionInfo();
            }
            com.autonavi.aps.amapapi.utils.b.a(new Exception("gci_n_aws"), "OPENSDK_WMW", "gci_n_aws");
            return null;
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "WifiManagerWrapper", "getConnectionInfo");
            return null;
        }
    }

    public final String d() {
        return this.o;
    }

    public final ArrayList<rr> e() {
        if (this.b == null) {
            return null;
        }
        ArrayList<rr> arrayList = new ArrayList<>();
        if (!this.b.isEmpty()) {
            arrayList.addAll(this.b);
        }
        return arrayList;
    }

    public final void f() {
        try {
            this.s = true;
            List<rr> s = s();
            if (s != null) {
                this.b.clear();
                this.b.addAll(s);
            }
            d(true);
        } catch (Throwable unused) {
        }
    }

    public final void g() {
        this.B = null;
        this.b.clear();
    }

    public final void h() {
        this.B = null;
    }

    public final void i() {
        z = System.currentTimeMillis();
        com.autonavi.aps.amapapi.c cVar = this.E;
        if (cVar != null) {
            cVar.b();
        }
    }

    public final void j() {
        if (this.f3479a != null && com.autonavi.aps.amapapi.utils.j.b() - g > 4900) {
            g = com.autonavi.aps.amapapi.utils.j.b();
        }
    }

    public final void k() {
        if (this.f3479a == null) {
            return;
        }
        this.A = true;
    }

    public final boolean l() {
        return this.q;
    }

    public final boolean m() {
        return this.r;
    }

    public final j n() {
        B();
        if (!m()) {
            return null;
        }
        if (this.B == null) {
            this.B = new j(c());
        }
        return this.B;
    }

    public final boolean o() {
        return this.j;
    }

    public final String p() {
        String str;
        StringBuilder sb = this.k;
        int i = 0;
        if (sb == null) {
            this.k = new StringBuilder(700);
        } else {
            sb.delete(0, sb.length());
        }
        this.j = false;
        int size = this.b.size();
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            boolean z4 = true;
            if (i >= size) {
                break;
            }
            String a2 = rr.a(this.b.get(i).f3129a);
            if (!this.m && !"<unknown ssid>".equals(this.b.get(i).b)) {
                z2 = true;
            }
            if (TextUtils.isEmpty(this.C) || !this.C.equals(a2)) {
                z4 = z3;
                str = "nb";
            } else {
                str = bm.Q;
            }
            this.k.append(String.format(Locale.US, "#%s,%s", a2, str));
            i++;
            z3 = z4;
        }
        if (this.b.size() == 0) {
            z2 = true;
        }
        if (!this.m && !z2) {
            this.j = true;
        }
        if (!z3 && !TextUtils.isEmpty(this.C)) {
            StringBuilder sb2 = this.k;
            sb2.append("#");
            sb2.append(this.C);
            this.k.append(",access");
        }
        return this.k.toString();
    }

    public final long r() {
        return this.u;
    }

    private void d(boolean z2) {
        ArrayList<rr> arrayList = this.b;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (com.autonavi.aps.amapapi.utils.j.b() - g > 3600000) {
            g();
        }
        if (this.p == null) {
            this.p = new TreeMap<>(Collections.reverseOrder());
        }
        this.p.clear();
        if (this.s && z2) {
            try {
                this.c.clear();
            } catch (Throwable unused) {
            }
        }
        int size = this.b.size();
        this.u = 0L;
        for (int i = 0; i < size; i++) {
            rr rrVar = this.b.get(i);
            if (rrVar.h) {
                this.u = rrVar.f;
            }
            if (com.autonavi.aps.amapapi.utils.j.a(rr.a(rrVar.f3129a)) && (size <= 20 || a(rrVar.c))) {
                if (this.s && z2) {
                    this.c.add(rrVar);
                }
                if (TextUtils.isEmpty(rrVar.b)) {
                    rrVar.b = "unkwn";
                } else if (!"<unknown ssid>".equals(rrVar.b)) {
                    rrVar.b = String.valueOf(i);
                }
                this.p.put(Integer.valueOf((rrVar.c * 25) + i), rrVar);
            }
        }
        this.b.clear();
        Iterator<rr> it = this.p.values().iterator();
        while (it.hasNext()) {
            this.b.add(it.next());
        }
        this.p.clear();
    }

    public final void b(boolean z2) {
        if (z2) {
            x();
        } else {
            y();
        }
        boolean z3 = false;
        if (this.A) {
            this.A = false;
            A();
        }
        z();
        if (com.autonavi.aps.amapapi.utils.j.b() - g > SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US) {
            this.b.clear();
        }
        e = com.autonavi.aps.amapapi.utils.j.b();
        if (this.b.isEmpty()) {
            g = com.autonavi.aps.amapapi.utils.j.b();
            List<rr> s = s();
            if (s != null) {
                this.b.addAll(s);
                z3 = true;
            }
        }
        d(z3);
    }

    public final boolean a(ConnectivityManager connectivityManager) {
        try {
            if (com.autonavi.aps.amapapi.utils.j.a(connectivityManager.getActiveNetworkInfo()) == 1) {
                return a(n());
            }
            return false;
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "WifiManagerWrapper", "wifiAccess");
            return false;
        }
    }

    public final void c(boolean z2) {
        g();
        this.b.clear();
        this.t.a(z2);
    }

    public final void a(boolean z2) {
        Context context = this.i;
        if (!com.autonavi.aps.amapapi.utils.a.n() || !this.n || this.f3479a == null || context == null || !z2 || com.autonavi.aps.amapapi.utils.j.c() <= 17) {
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            if (((Integer) com.autonavi.aps.amapapi.utils.f.a("android.provider.Settings$Global", "getInt", new Object[]{contentResolver, "wifi_scan_always_enabled"}, (Class<?>[]) new Class[]{ContentResolver.class, String.class})).intValue() == 0) {
                com.autonavi.aps.amapapi.utils.f.a("android.provider.Settings$Global", "putInt", new Object[]{contentResolver, "wifi_scan_always_enabled", 1}, (Class<?>[]) new Class[]{ContentResolver.class, String.class, Integer.TYPE});
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "WifiManagerWrapper", "enableWifiAlwaysScan");
        }
    }

    public static boolean a(j jVar) {
        if (jVar == null) {
            return false;
        }
        return jVar.d();
    }

    public final void a(boolean z2, boolean z3, boolean z4, long j) {
        this.l = z2;
        this.m = z3;
        this.n = z4;
        if (j < 10000) {
            this.D = 10000L;
        } else {
            this.D = j;
        }
    }

    public final void a(com.autonavi.aps.amapapi.c cVar) {
        this.E = cVar;
    }

    private static boolean a(int i) {
        int i2 = 20;
        try {
            i2 = WifiManager.calculateSignalLevel(i, 20);
        } catch (ArithmeticException e2) {
            com.autonavi.aps.amapapi.utils.b.a(e2, "Aps", "wifiSigFine");
        }
        return i2 > 0;
    }
}
