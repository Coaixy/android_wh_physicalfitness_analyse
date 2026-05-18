package com.autonavi.aps.amapapi;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.ms;
import com.amap.api.col.p0003nsl.nv;
import com.amap.api.col.p0003nsl.pb;
import com.amap.api.col.p0003nsl.rr;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.autonavi.aps.amapapi.restruct.e;
import com.autonavi.aps.amapapi.restruct.g;
import com.autonavi.aps.amapapi.restruct.k;
import com.autonavi.aps.amapapi.trans.f;
import com.autonavi.aps.amapapi.utils.h;
import com.autonavi.aps.amapapi.utils.j;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.hjq.permissions.Permission;
import com.tencent.connect.common.Constants;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import java.util.ArrayList;
import java.util.Locale;

@SuppressLint({"NewApi"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class b {
    static int A = -1;
    private static boolean K = false;
    boolean F;
    private Handler N;
    private g O;
    private String P;
    private c R;
    public static String[] D = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
    public static String E = Permission.ACCESS_BACKGROUND_LOCATION;
    private static volatile boolean Q = false;

    /* renamed from: a, reason: collision with root package name */
    Context f3456a = null;
    ConnectivityManager b = null;
    k c = null;
    e d = null;
    com.autonavi.aps.amapapi.storage.a e = null;
    com.autonavi.aps.amapapi.trans.e f = null;
    ArrayList<rr> g = new ArrayList<>();
    a h = null;
    AMapLocationClientOption i = new AMapLocationClientOption();
    com.autonavi.aps.amapapi.model.a j = null;
    long k = 0;
    private int I = 0;
    f l = null;
    boolean m = false;
    private String J = null;
    com.autonavi.aps.amapapi.trans.c n = null;
    StringBuilder o = new StringBuilder();
    boolean p = true;
    boolean q = true;
    AMapLocationClientOption.GeoLanguage r = AMapLocationClientOption.GeoLanguage.DEFAULT;
    boolean s = true;
    boolean t = false;
    private String L = null;
    StringBuilder u = null;
    boolean v = false;
    public boolean w = false;
    int x = 12;
    private boolean M = true;
    com.autonavi.aps.amapapi.restruct.b y = null;
    boolean z = false;
    com.autonavi.aps.amapapi.filters.a B = null;
    String C = null;
    IntentFilter G = null;
    LocationManager H = null;

    /* renamed from: com.autonavi.aps.amapapi.b$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3457a;

        static {
            int[] iArr = new int[AMapLocationClientOption.GeoLanguage.values().length];
            f3457a = iArr;
            try {
                iArr[AMapLocationClientOption.GeoLanguage.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3457a[AMapLocationClientOption.GeoLanguage.ZH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3457a[AMapLocationClientOption.GeoLanguage.EN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            k kVar;
            k kVar2;
            if (context == null || intent == null) {
                return;
            }
            try {
                String action = intent.getAction();
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                    k kVar3 = b.this.c;
                    if (kVar3 != null) {
                        kVar3.j();
                    }
                    try {
                        if (intent.getExtras() == null || !intent.getExtras().getBoolean("resultsUpdated", true) || (kVar2 = b.this.c) == null) {
                            return;
                        }
                        kVar2.i();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                if (action.equals("android.net.wifi.WIFI_STATE_CHANGED")) {
                    k kVar4 = b.this.c;
                    if (kVar4 != null) {
                        kVar4.k();
                        return;
                    }
                    return;
                }
                if (!action.equals("android.net.wifi.STATE_CHANGE") || (kVar = b.this.c) == null) {
                    return;
                }
                kVar.h();
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "Aps", "onReceive");
            }
        }
    }

    public b(boolean z) {
        this.F = z;
    }

    private void i() {
        if (this.n != null) {
            try {
                if (this.i == null) {
                    this.i = new AMapLocationClientOption();
                }
                this.n.a(this.i.getHttpTimeOut(), this.i.getLocationProtocol().equals(AMapLocationClientOption.AMapLocationProtocol.HTTPS), j());
            } catch (Throwable unused) {
            }
        }
    }

    private int j() {
        int i;
        if (this.i.getGeoLanguage() == null || (i = AnonymousClass1.f3457a[this.i.getGeoLanguage().ordinal()]) == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    private void k() {
        boolean z;
        boolean z2;
        boolean z3;
        AMapLocationClientOption.GeoLanguage geoLanguage = AMapLocationClientOption.GeoLanguage.DEFAULT;
        boolean z4 = true;
        try {
            geoLanguage = this.i.getGeoLanguage();
            z = this.i.isNeedAddress();
            try {
                z3 = this.i.isOffset();
            } catch (Throwable unused) {
                z2 = true;
            }
        } catch (Throwable unused2) {
            z = true;
            z2 = true;
        }
        try {
            z4 = this.i.isLocationCacheEnable();
            this.t = this.i.isOnceLocationLatest();
            this.z = this.i.isSensorEnable();
            if (z3 != this.q || z != this.p || z4 != this.s || geoLanguage != this.r) {
                s();
            }
        } catch (Throwable unused3) {
            z2 = z4;
            z4 = z3;
            boolean z5 = z2;
            z3 = z4;
            z4 = z5;
            this.q = z3;
            this.p = z;
            this.s = z4;
            this.r = geoLanguage;
        }
        this.q = z3;
        this.p = z;
        this.s = z4;
        this.r = geoLanguage;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void l() {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r1 = r4.f3456a     // Catch: java.lang.Throwable -> Ld
            if (r1 == 0) goto Lf
            com.autonavi.aps.amapapi.b$a r2 = r4.h     // Catch: java.lang.Throwable -> Ld
            if (r2 == 0) goto Lf
            r1.unregisterReceiver(r2)     // Catch: java.lang.Throwable -> Ld
            goto Lf
        Ld:
            r1 = move-exception
            goto L12
        Lf:
            r4.h = r0
            goto L1a
        L12:
            java.lang.String r2 = "Aps"
            java.lang.String r3 = "destroy"
            com.autonavi.aps.amapapi.utils.b.a(r1, r2, r3)     // Catch: java.lang.Throwable -> L2d
            goto Lf
        L1a:
            com.autonavi.aps.amapapi.restruct.e r0 = r4.d
            if (r0 == 0) goto L23
            boolean r1 = r4.F
            r0.a(r1)
        L23:
            com.autonavi.aps.amapapi.restruct.k r0 = r4.c
            if (r0 == 0) goto L2c
            boolean r1 = r4.F
            r0.c(r1)
        L2c:
            return
        L2d:
            r1 = move-exception
            r4.h = r0
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autonavi.aps.amapapi.b.l():void");
    }

    private void m() {
        try {
            if (this.h == null) {
                this.h = new a();
            }
            if (this.G == null) {
                IntentFilter intentFilter = new IntentFilter();
                this.G = intentFilter;
                intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                this.G.addAction("android.net.wifi.SCAN_RESULTS");
                this.G.addAction("android.net.wifi.STATE_CHANGE");
            }
            this.f3456a.registerReceiver(this.h, this.G);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "Aps", "initBroadcastListener");
        }
    }

    private byte[] n() throws Throwable {
        if (this.l == null) {
            this.l = new f();
        }
        if (this.i == null) {
            this.i = new AMapLocationClientOption();
        }
        if (this.d != null && this.c != null) {
            this.l.a(this.f3456a, this.i.isNeedAddress(), this.i.isOffset(), this.d, this.c, this.b, this.C, this.O);
        }
        return this.l.a();
    }

    private boolean o() {
        return this.k == 0 || j.b() - this.k > SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US;
    }

    private void p() {
        k kVar = this.c;
        if (kVar == null) {
            return;
        }
        kVar.a(this.m);
    }

    private boolean q() {
        k kVar = this.c;
        if (kVar != null) {
            this.g = kVar.e();
        }
        ArrayList<rr> arrayList = this.g;
        return arrayList == null || arrayList.size() <= 0;
    }

    private void r() {
        if (this.L != null) {
            this.L = null;
        }
        StringBuilder sb = this.u;
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }

    private void s() {
        try {
            com.autonavi.aps.amapapi.storage.a aVar = this.e;
            if (aVar != null) {
                aVar.a();
            }
            d(null);
            this.M = false;
            com.autonavi.aps.amapapi.filters.a aVar2 = this.B;
            if (aVar2 != null) {
                aVar2.a();
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "Aps", "cleanCache");
        }
    }

    public final void a(Handler handler) {
        this.N = handler;
    }

    public final void b() {
        this.n = com.autonavi.aps.amapapi.trans.c.a(this.f3456a);
        i();
        if (this.b == null) {
            this.b = (ConnectivityManager) j.a(this.f3456a, "connectivity");
        }
        if (this.l == null) {
            this.l = new f();
        }
    }

    public final void c() {
        if (this.y == null) {
            this.y = new com.autonavi.aps.amapapi.restruct.b(this.f3456a);
        }
        m();
        k kVar = this.c;
        if (kVar != null) {
            kVar.b(false);
            this.g = this.c.e();
        }
        e eVar = this.d;
        if (eVar != null) {
            eVar.a(false, q());
        }
        this.e.a(this.f3456a);
        b(this.f3456a);
        this.w = true;
    }

    public final void d() {
        if (this.o.length() > 0) {
            StringBuilder sb = this.o;
            sb.delete(0, sb.length());
        }
    }

    @SuppressLint({"NewApi"})
    public final void e() {
        this.C = null;
        this.v = false;
        this.w = false;
        com.autonavi.aps.amapapi.storage.a aVar = this.e;
        if (aVar != null) {
            aVar.b(this.f3456a);
        }
        com.autonavi.aps.amapapi.filters.a aVar2 = this.B;
        if (aVar2 != null) {
            aVar2.a();
        }
        if (this.f != null) {
            this.f = null;
        }
        g gVar = this.O;
        if (gVar != null) {
            gVar.a(this.F);
        }
        l();
        ArrayList<rr> arrayList = this.g;
        if (arrayList != null) {
            arrayList.clear();
        }
        com.autonavi.aps.amapapi.restruct.b bVar = this.y;
        if (bVar != null) {
            bVar.f();
        }
        this.j = null;
        this.f3456a = null;
        this.u = null;
        this.H = null;
    }

    public final void f() {
        c cVar = this.R;
        if (cVar != null) {
            cVar.d();
        }
    }

    public final void g() {
        k kVar;
        try {
            if (this.f3456a == null) {
                return;
            }
            if (this.R == null) {
                this.R = new c(this.f3456a);
            }
            e eVar = this.d;
            if (eVar == null || (kVar = this.c) == null) {
                return;
            }
            this.R.a(eVar, kVar, this.N);
        } catch (Throwable th) {
            nv.c(th, CommonNetImpl.AS, "stc");
        }
    }

    public final void h() {
        c cVar = this.R;
        if (cVar != null) {
            cVar.a();
        }
    }

    public final void a(Context context) {
        try {
            if (this.f3456a != null) {
                return;
            }
            this.B = new com.autonavi.aps.amapapi.filters.a();
            Context applicationContext = context.getApplicationContext();
            this.f3456a = applicationContext;
            j.b(applicationContext);
            if (this.c == null) {
                this.c = new k(this.f3456a, (WifiManager) j.a(this.f3456a, NetworkUtil.NETWORK_TYPE_WIFI), this.N);
            }
            if (this.d == null) {
                this.d = new e(this.f3456a, this.N);
            }
            this.O = new g(context, this.N);
            if (this.e == null) {
                this.e = new com.autonavi.aps.amapapi.storage.a();
            }
            if (this.f == null) {
                this.f = new com.autonavi.aps.amapapi.trans.e();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            com.autonavi.aps.amapapi.utils.b.a(th, "Aps", "initBase");
        }
    }

    private void d(com.autonavi.aps.amapapi.model.a aVar) {
        if (aVar != null) {
            this.j = aVar;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109 A[Catch: all -> 0x0085, TRY_LEAVE, TryCatch #0 {all -> 0x0085, blocks: (B:12:0x0052, B:14:0x007b, B:17:0x0089, B:19:0x0091, B:22:0x0099, B:23:0x009b, B:25:0x00a1, B:26:0x00ab, B:29:0x00b4, B:31:0x00c7, B:33:0x00cb, B:34:0x00d5, B:37:0x00eb, B:39:0x00f1, B:41:0x00f5, B:42:0x0105, B:44:0x0109, B:74:0x00fc, B:75:0x0102), top: B:11:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0141 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013a  */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.autonavi.aps.amapapi.model.a b(boolean r12, com.autonavi.aps.amapapi.a r13) {
        /*
            Method dump skipped, instructions count: 786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autonavi.aps.amapapi.b.b(boolean, com.autonavi.aps.amapapi.a):com.autonavi.aps.amapapi.model.a");
    }

    private String c(com.autonavi.aps.amapapi.a aVar) {
        e eVar = this.d;
        String str = "";
        if (eVar == null || this.c == null) {
            return "";
        }
        int h = eVar.h();
        com.autonavi.aps.amapapi.restruct.d e = this.d.e();
        com.autonavi.aps.amapapi.restruct.d f = this.d.f();
        ArrayList<rr> arrayList = this.g;
        boolean z = arrayList == null || arrayList.isEmpty();
        if (e == null && f == null && z) {
            if (this.b == null) {
                this.b = (ConnectivityManager) j.a(this.f3456a, "connectivity");
            }
            if (j.c() >= 31) {
                if (j.a(this.f3456a) && !this.c.m()) {
                    this.x = 18;
                    this.o.append("飞行模式下关闭了WIFI开关，请关闭飞行模式或者打开WIFI开关#1802");
                    h.a((String) null, 2132);
                    aVar.f("#1802");
                    return "";
                }
            } else if (j.a(this.f3456a) && !this.c.l()) {
                this.x = 18;
                this.o.append("飞行模式下关闭了WIFI开关，请关闭飞行模式或者打开WIFI开关#1801");
                h.a((String) null, 2132);
                aVar.f("#1801");
                return "";
            }
            if (j.c() >= 28) {
                if (this.H == null) {
                    this.H = (LocationManager) this.f3456a.getApplicationContext().getSystemService("location");
                }
                if (!((Boolean) com.autonavi.aps.amapapi.utils.f.a(this.H, "isLocationEnabled", new Object[0])).booleanValue()) {
                    this.x = 12;
                    this.o.append("定位服务没有开启，请在设置中打开定位服务开关#1206");
                    aVar.f("#1206");
                    h.a((String) null, 2121);
                    return "";
                }
            }
            if (!j.e(this.f3456a)) {
                this.x = 12;
                this.o.append("定位权限被禁用,请授予应用定位权限#1201");
                aVar.f("#1201");
                h.a((String) null, 2121);
                return "";
            }
            if (j.c() >= 24 && j.c() < 28 && Settings.Secure.getInt(this.f3456a.getContentResolver(), "location_mode", 0) == 0) {
                this.x = 12;
                aVar.f("#1206");
                this.o.append("定位服务没有开启，请在设置中打开定位服务开关#1206");
                h.a((String) null, 2121);
                return "";
            }
            String k = this.d.k();
            String d = this.c.d();
            if (this.c.a(this.b) && d != null) {
                this.x = 12;
                aVar.f("#1202");
                this.o.append("获取基站与获取WIFI的权限都被禁用，请在安全软件中打开应用的定位权限#1202");
                h.a((String) null, 2121);
                return "";
            }
            if (k != null) {
                this.x = 12;
                if (!this.c.l()) {
                    aVar.f("#1204");
                    this.o.append("WIFI开关关闭，并且获取基站权限被禁用，请在安全软件中打开应用的定位权限或者打开WIFI开关#1204");
                } else {
                    aVar.f("#1205");
                    this.o.append("获取的WIFI列表为空，并且获取基站权限被禁用，请在安全软件中打开应用的定位权限#1205");
                }
                h.a((String) null, 2121);
                return "";
            }
            if (!this.c.l() && !this.d.n()) {
                this.x = 19;
                aVar.f("#1901");
                this.o.append("没有检查到SIM卡，并且WIFI开关关闭，请打开WIFI开关或者插入SIM卡#1901");
                h.a((String) null, 2133);
                return "";
            }
            if (!this.c.l()) {
                aVar.f("#1301");
                this.o.append("获取到的基站为空，并且关闭了WIFI开关，请您打开WIFI开关再发起定位#1301");
            } else {
                aVar.f("#1302");
                if (this.c.c() != null) {
                    this.o.append("获取到的基站和WIFI信息均为空，请检查是否授予APP定位权限");
                    if (!j.f(this.f3456a)) {
                        this.o.append("或后台运行没有后台定位权限");
                    }
                    this.o.append("#1302");
                } else {
                    this.o.append("获取到的基站和WIFI信息均为空，请移动到有WIFI的区域，若确定当前区域有WIFI，请检查是否授予APP定位权限");
                    if (!j.f(this.f3456a)) {
                        this.o.append("或后台运行没有后台定位权限");
                    }
                    this.o.append("#1302");
                }
            }
            this.x = 13;
            h.a((String) null, 2131);
            return "";
        }
        boolean a2 = k.a(this.c.n());
        String str2 = "cgiwifi";
        if (h == 0) {
            boolean z2 = !this.g.isEmpty() || a2;
            boolean z3 = f != null;
            if (!z3) {
                if (a2 && this.g.isEmpty()) {
                    this.x = 2;
                    aVar.f("#0201");
                    this.o.append("当前基站为伪基站，并且WIFI权限被禁用，请在安全软件中打开应用的定位权限#0201");
                    h.a((String) null, 2021);
                    return "";
                }
                if (this.g.size() == 1) {
                    this.x = 2;
                    if (!a2) {
                        aVar.f("#0202");
                        this.o.append("当前基站为伪基站，并且搜到的WIFI数量不足，请移动到WIFI比较丰富的区域#0202");
                        h.a((String) null, 2022);
                        return "";
                    }
                    if (this.g.get(0).h) {
                        aVar.f("#0202");
                        this.o.append("当前基站为伪基站，并且搜到的WIFI数量不足，请移动到WIFI比较丰富的区域#0202");
                        h.a((String) null, 2021);
                        return "";
                    }
                }
            }
            String format = String.format(Locale.US, "#%s#", "network");
            if (z3) {
                StringBuilder sb = new StringBuilder();
                sb.append(f.b());
                if (this.g.isEmpty() && !a2) {
                    str2 = "cgi";
                }
                sb.append("network");
                sb.append("#");
                sb.append(str2);
                str = sb.toString();
            } else if (z2) {
                str = format + NetworkUtil.NETWORK_TYPE_WIFI;
            } else {
                this.x = 2;
                if (!this.c.l()) {
                    aVar.f("#0203");
                    this.o.append("当前基站为伪基站,并且关闭了WIFI开关，请在设置中打开WIFI开关#0203");
                } else {
                    aVar.f("#0204");
                    this.o.append("当前基站为伪基站,并且没有搜索到WIFI，请移动到WIFI比较丰富的区域#0204");
                }
                h.a((String) null, 2022);
            }
        } else if (h != 1) {
            if (h != 2) {
                this.x = 11;
                h.a((String) null, 2111);
                aVar.f("#1101");
                this.o.append("get cgi failure#1101");
            } else if (e != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(e.f3471a);
                sb2.append("#");
                sb2.append(e.b);
                sb2.append("#");
                sb2.append(e.h);
                sb2.append("#");
                sb2.append(e.i);
                sb2.append("#");
                sb2.append(e.j);
                sb2.append("#");
                sb2.append("network");
                sb2.append("#");
                if (this.g.isEmpty() && !a2) {
                    str2 = "cgi";
                }
                sb2.append(str2);
                str = sb2.toString();
            }
        } else if (e != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(e.f3471a);
            sb3.append("#");
            sb3.append(e.b);
            sb3.append("#");
            sb3.append(e.c);
            sb3.append("#");
            sb3.append(e.d);
            sb3.append("#");
            sb3.append("network");
            sb3.append("#");
            if (this.g.isEmpty() && !a2) {
                str2 = "cgi";
            }
            sb3.append(str2);
            str = sb3.toString();
        }
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!str.startsWith("#")) {
            str = "#" + str;
        }
        return j.e() + str;
    }

    public final void a() {
        e eVar = this.d;
        if (eVar != null) {
            eVar.b();
        }
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        this.i = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.i = new AMapLocationClientOption();
        }
        k kVar = this.c;
        if (kVar != null) {
            this.i.isWifiActiveScan();
            kVar.a(this.i.isWifiScan(), this.i.isMockEnable(), AMapLocationClientOption.isOpenAlwaysScanWifi(), aMapLocationClientOption.getScanWifiInterval());
        }
        i();
        com.autonavi.aps.amapapi.storage.a aVar = this.e;
        if (aVar != null) {
            aVar.a(this.i);
        }
        com.autonavi.aps.amapapi.trans.e eVar = this.f;
        if (eVar != null) {
            eVar.a(this.i);
        }
        e eVar2 = this.d;
        if (eVar2 != null) {
            eVar2.c(this.i.isNoLocReqCgiEnable());
        }
        k();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:20|(2:22|(1:24)(1:25))|26|27|28|(8:33|34|(1:36)|38|39|(1:41)|43|(2:45|46)(2:47|(11:53|(1:100)(1:57)|58|(1:60)(2:86|(3:88|(1:90)|91)(4:92|(1:96)|97|(1:99)))|61|62|(2:65|(1:67)(2:68|(1:70)(2:71|(1:73)(1:74))))|75|(2:77|(1:82)(1:81))|83|84)(2:51|52)))|103|34|(0)|38|39|(0)|43|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x00a4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x00a5, code lost:
    
        com.autonavi.aps.amapapi.utils.b.a(r0, "Aps", "getLocation getCgiListParam");
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0087 A[Catch: all -> 0x0080, TRY_LEAVE, TryCatch #0 {all -> 0x0080, blocks: (B:28:0x006d, B:30:0x0075, B:34:0x0083, B:36:0x0087), top: B:27:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009c A[Catch: all -> 0x00a4, TRY_LEAVE, TryCatch #1 {all -> 0x00a4, blocks: (B:39:0x0098, B:41:0x009c), top: B:38:0x0098 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.autonavi.aps.amapapi.model.a a(com.autonavi.aps.amapapi.a r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autonavi.aps.amapapi.b.a(com.autonavi.aps.amapapi.a):com.autonavi.aps.amapapi.model.a");
    }

    private void b(Context context) {
        try {
            if (context.checkCallingOrSelfPermission(ms.c("EYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFQ1VSRV9TRVRUSU5HUw==")) == 0) {
                this.m = true;
            }
        } catch (Throwable unused) {
        }
    }

    public final void b(com.autonavi.aps.amapapi.a aVar) {
        try {
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "Aps", "initFirstLocateParam");
        }
        if (this.v) {
            return;
        }
        r();
        if (this.t) {
            m();
        }
        k kVar = this.c;
        if (kVar != null) {
            kVar.b(this.t);
            this.g = this.c.e();
        }
        e eVar = this.d;
        if (eVar != null) {
            eVar.a(true, q());
        }
        String c = c(aVar);
        this.L = c;
        if (!TextUtils.isEmpty(c)) {
            this.u = a(this.u);
        }
        this.v = true;
    }

    public final com.autonavi.aps.amapapi.model.a a(com.autonavi.aps.amapapi.model.a aVar) {
        this.B.a(this.s);
        return this.B.a(aVar);
    }

    public final void a(boolean z) {
        e eVar = this.d;
        if (eVar != null) {
            eVar.b(z);
        }
    }

    private boolean a(long j) {
        if (!this.M) {
            this.M = true;
            return false;
        }
        if (j.b() - j < 800) {
            return (j.a(this.j) ? j.a() - this.j.getTime() : 0L) <= 10000;
        }
        return false;
    }

    private StringBuilder a(StringBuilder sb) {
        if (sb == null) {
            sb = new StringBuilder(700);
        } else {
            sb.delete(0, sb.length());
        }
        e eVar = this.d;
        if (eVar != null && this.c != null) {
            sb.append(eVar.m());
            sb.append(this.c.p());
        }
        return sb;
    }

    public final com.autonavi.aps.amapapi.model.a b(boolean z) {
        k kVar = this.c;
        if (kVar != null && kVar.o()) {
            return a(15, "networkLocation has been mocked!#1502");
        }
        if (TextUtils.isEmpty(this.L)) {
            return a(this.x, this.o.toString());
        }
        com.autonavi.aps.amapapi.model.a a2 = this.e.a(this.f3456a, this.L, this.u, true, z);
        if (j.a(a2)) {
            d(a2);
        }
        return a2;
    }

    private com.autonavi.aps.amapapi.model.a a(com.autonavi.aps.amapapi.model.a aVar, pb pbVar, com.autonavi.aps.amapapi.a aVar2) {
        if (pbVar != null) {
            try {
                byte[] bArr = pbVar.f3083a;
                if (bArr != null && bArr.length != 0) {
                    com.autonavi.aps.amapapi.trans.e eVar = new com.autonavi.aps.amapapi.trans.e();
                    String str = new String(pbVar.f3083a, "UTF-8");
                    if (str.contains("\"status\":\"0\"")) {
                        com.autonavi.aps.amapapi.model.a a2 = eVar.a(str, this.f3456a, pbVar, aVar2);
                        a2.h(this.u.toString());
                        return a2;
                    }
                    if (!str.contains("</body></html>")) {
                        return null;
                    }
                    aVar.setErrorCode(5);
                    k kVar = this.c;
                    if (kVar != null && kVar.a(this.b)) {
                        aVar2.f("#0501");
                        this.o.append("您连接的是一个需要登录的网络，请确认已经登入网络#0501");
                        h.a((String) null, 2051);
                    } else {
                        aVar2.f("#0502");
                        this.o.append("请求可能被劫持了#0502");
                        h.a((String) null, 2052);
                    }
                    aVar.setLocationDetail(this.o.toString());
                    return aVar;
                }
            } catch (Throwable th) {
                aVar.setErrorCode(4);
                com.autonavi.aps.amapapi.utils.b.a(th, "Aps", "checkResponseEntity");
                aVar2.f("#0403");
                this.o.append("check response exception ex is" + th.getMessage() + "#0403");
                aVar.setLocationDetail(this.o.toString());
                return aVar;
            }
        }
        aVar.setErrorCode(4);
        this.o.append("网络异常,请求异常#0403");
        aVar2.f("#0403");
        aVar.h(this.u.toString());
        aVar.setLocationDetail(this.o.toString());
        if (pbVar != null) {
            h.a(pbVar.d, 2041);
        }
        return aVar;
    }

    public final void b(com.autonavi.aps.amapapi.model.a aVar) {
        if (j.a(aVar)) {
            this.e.a(this.L, this.u, aVar, this.f3456a, true);
        }
    }

    public final com.autonavi.aps.amapapi.model.a a(boolean z, com.autonavi.aps.amapapi.a aVar) {
        if (z) {
            aVar.e("statics");
        } else {
            aVar.e("first");
        }
        if (this.f3456a == null) {
            aVar.f("#0101");
            this.o.append("context is null#0101");
            h.a((String) null, 2011);
            return a(1, this.o.toString());
        }
        k kVar = this.c;
        if (kVar != null && kVar.o()) {
            aVar.f("#1502");
            return a(15, "networkLocation has been mocked!#1502");
        }
        b();
        if (TextUtils.isEmpty(this.L)) {
            return a(this.x, this.o.toString());
        }
        com.autonavi.aps.amapapi.model.a b = b(z, aVar);
        if (j.a(b) && !Q) {
            this.e.a(this.u.toString());
            e eVar = this.d;
            if (eVar != null) {
                this.e.a(eVar.e());
            }
            d(b);
        }
        Q = true;
        return b;
    }

    private static void c(com.autonavi.aps.amapapi.model.a aVar) {
        if (aVar.getErrorCode() == 0 && aVar.getLocationType() == 0) {
            if (!"-5".equals(aVar.d()) && !"1".equals(aVar.d()) && !"2".equals(aVar.d()) && !"14".equals(aVar.d()) && !Constants.VIA_REPORT_TYPE_CHAT_AIO.equals(aVar.d()) && !"-1".equals(aVar.d())) {
                aVar.setLocationType(6);
            } else {
                aVar.setLocationType(5);
            }
        }
    }

    public final com.autonavi.aps.amapapi.model.a a(double d, double d2) {
        try {
            String a2 = this.n.a(this.f3456a, d, d2);
            if (!a2.contains("\"status\":\"1\"")) {
                return null;
            }
            com.autonavi.aps.amapapi.model.a a3 = this.f.a(a2);
            a3.setLatitude(d);
            a3.setLongitude(d2);
            return a3;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void a(AMapLocation aMapLocation) {
        if (aMapLocation != null && aMapLocation.getErrorCode() == 0) {
            com.autonavi.aps.amapapi.restruct.f fVar = new com.autonavi.aps.amapapi.restruct.f();
            fVar.f3475a = aMapLocation.getLocationType();
            fVar.d = aMapLocation.getTime();
            fVar.e = (int) aMapLocation.getAccuracy();
            fVar.b = aMapLocation.getLatitude();
            fVar.c = aMapLocation.getLongitude();
            if (aMapLocation.getLocationType() == 1) {
                this.O.a(fVar);
            }
            if (aMapLocation.getLocationType() == 12) {
                this.O.b(fVar);
            }
        }
    }

    public final void a(com.autonavi.aps.amapapi.model.a aVar, int i) {
        if (aVar != null && aVar.getErrorCode() == 0) {
            com.autonavi.aps.amapapi.restruct.f fVar = new com.autonavi.aps.amapapi.restruct.f();
            fVar.d = aVar.getTime();
            fVar.e = (int) aVar.getAccuracy();
            fVar.b = aVar.getLatitude();
            fVar.c = aVar.getLongitude();
            fVar.f3475a = i;
            fVar.g = Integer.parseInt(aVar.d());
            fVar.h = aVar.l();
            this.O.c(fVar);
        }
    }

    private static com.autonavi.aps.amapapi.model.a a(int i, String str) {
        com.autonavi.aps.amapapi.model.a aVar = new com.autonavi.aps.amapapi.model.a("");
        aVar.setErrorCode(i);
        aVar.setLocationDetail(str);
        if (i == 15) {
            h.a((String) null, 2151);
        }
        return aVar;
    }
}
