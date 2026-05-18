package com.tianmu.c.p;

import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.utils.TianmuNativeDetiveUtil;
import com.tianmu.biz.utils.e0;
import com.tianmu.biz.utils.f0;
import com.tianmu.biz.utils.i1;
import com.tianmu.biz.utils.j0;
import com.tianmu.biz.utils.n0;
import com.tianmu.config.TianmuCustomController;
import com.tianmu.config.TianmuInitConfig;
import com.tianmu.config.TianmuLocationProvider;
import java.util.List;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class j {
    private static j K;
    private TianmuInitConfig E;
    private TianmuCustomController F;
    private Location G;
    private String H;
    private long I;
    private long J;

    /* renamed from: a, reason: collision with root package name */
    private String f10754a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private String p;
    private String q;
    private i1.a r;
    private long s;
    private long t;
    private long u;
    private long v;
    private boolean w = false;
    private boolean x = false;
    private boolean y = false;
    private boolean z = false;
    private boolean A = false;
    private boolean B = false;
    private boolean C = false;
    private boolean D = false;

    public class a implements com.tianmu.c.m.a.b {

        /* renamed from: a, reason: collision with root package name */
        final j f10755a;

        public a(j jVar) {
            this.f10755a = jVar;
        }

        @Override // com.tianmu.c.m.a.b
        public void a(Exception exc) {
        }

        @Override // com.tianmu.c.m.a.b
        public void a(String str) {
            f0.a("get tianmu real time oaid : " + str);
            com.tianmu.biz.utils.u.a(TianmuSDK.getInstance().getContext(), str);
            this.f10755a.f = str;
        }
    }

    private String I() {
        if (TianmuSDK.getInstance().getContext() != null) {
            return com.tianmu.biz.utils.u.a(TianmuSDK.getInstance().getContext());
        }
        return null;
    }

    private TianmuInitConfig J() {
        if (this.E == null) {
            this.E = TianmuSDK.getInstance().getConfig();
        }
        return this.E;
    }

    private TianmuCustomController K() {
        try {
            if (this.F == null && J() != null) {
                this.F = J().getCustomController();
            }
        } catch (Exception unused) {
        }
        return this.F;
    }

    public static j L() {
        if (K == null) {
            synchronized (j.class) {
                try {
                    if (K == null) {
                        K = new j();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return K;
    }

    private void M() {
        if (this.B) {
            return;
        }
        this.B = true;
        if (J() != null) {
            if (J().isCanUseWifiState()) {
                List<String> a2 = j0.a();
                if (!a2.isEmpty()) {
                    String str = a2.get(0);
                    this.o = str;
                    n0.d(str);
                }
            }
            if (TextUtils.isEmpty(this.o)) {
                String d = n0.d();
                if (TextUtils.isEmpty(d)) {
                    return;
                }
                this.o = d;
            }
        }
    }

    private void N() {
        if (this.D) {
            return;
        }
        this.D = true;
        this.v = System.currentTimeMillis();
        i1.a a2 = i1.a(TianmuSDK.getInstance().getConfig().isCanUseWifiState());
        this.r = a2;
        if (a2 != null) {
            if (!TextUtils.isEmpty(a2.f10386a)) {
                n0.j(this.r.f10386a);
            }
            if (TextUtils.isEmpty(this.r.b)) {
                return;
            }
            n0.i(this.r.b);
        }
    }

    private Location a(Context context, long j) {
        if (!this.C) {
            this.C = true;
            this.u = j;
            Location a2 = e0.a(context);
            if (a2 != null) {
                this.G = a2;
            }
        }
        return this.G;
    }

    public void A() {
        this.B = false;
    }

    public void B() {
        this.C = false;
    }

    public void C() {
        this.y = false;
    }

    public void D() {
        this.D = false;
    }

    public void E() {
        if (r.L().s()) {
            if ((r.L().t() || TextUtils.isEmpty(this.d)) && !this.w) {
                this.w = true;
                try {
                    String I = I();
                    if (!TextUtils.isEmpty(I)) {
                        f0.a("get catch ads oaid success");
                        this.f = I;
                    }
                    com.tianmu.c.m.a.a.a(TianmuSDK.getInstance().getContext(), new a(this));
                } catch (Throwable unused) {
                }
            }
        }
    }

    public void F() {
        String str;
        StringBuilder sb;
        if (!TextUtils.isEmpty(this.d)) {
            sb = new StringBuilder();
        } else {
            if (J() == null || K() == null) {
                return;
            }
            String devOaid = K().getDevOaid();
            this.d = devOaid;
            if (TextUtils.isEmpty(devOaid)) {
                str = "getCustomOAID : is null";
                f0.a(str);
            }
            sb = new StringBuilder();
        }
        sb.append("getCustomOAID : ");
        sb.append(this.d);
        str = sb.toString();
        f0.a(str);
    }

    public String G() {
        String str;
        if (!TextUtils.isEmpty(this.e)) {
            f0.a("getCustomVAID : " + this.e);
            return this.e;
        }
        if (J() != null && K() != null) {
            String devVaid = K().getDevVaid();
            this.e = devVaid;
            if (TextUtils.isEmpty(devVaid)) {
                str = "getCustomVAID : is null";
            } else {
                str = "getCustomVAID : " + this.e;
            }
            f0.a(str);
        }
        return "";
    }

    public void H() {
        String a2 = TianmuNativeDetiveUtil.b().a();
        if (TextUtils.isEmpty(a2)) {
            return;
        }
        n0.h(a2);
        this.q = a2;
    }

    public String b() {
        if (!TextUtils.isEmpty(this.q)) {
            return this.q;
        }
        H();
        return q();
    }

    public String c() {
        String str = this.f10754a;
        if (str != null) {
            return str;
        }
        if (K() != null) {
            String androidId = K().getAndroidId();
            if (!TextUtils.isEmpty(androidId)) {
                this.f10754a = androidId;
                return androidId;
            }
        }
        return "";
    }

    public String d() {
        if (this.H == null) {
            this.H = Locale.getDefault().getCountry();
        }
        return this.H;
    }

    public String e() {
        if (this.p == null) {
            this.p = String.valueOf(com.tianmu.biz.utils.w.a());
        }
        return this.p;
    }

    public String f() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        if (K() != null) {
            String devImei = K().getDevImei();
            if (!TextUtils.isEmpty(devImei)) {
                this.b = devImei;
                return devImei;
            }
        }
        return "";
    }

    public String g() {
        String str = this.c;
        return str != null ? str : "";
    }

    public String h() {
        String str = this.o;
        return str != null ? str : "";
    }

    public String i() {
        TianmuLocationProvider tianmuLocation;
        if (!TextUtils.isEmpty(this.l)) {
            return this.l;
        }
        if (TianmuSDK.getInstance().getConfig() == null || K() == null || (tianmuLocation = K().getTianmuLocation()) == null) {
            return "";
        }
        String valueOf = String.valueOf(tianmuLocation.getLatitude());
        this.l = valueOf;
        return valueOf;
    }

    public String j() {
        TianmuLocationProvider tianmuLocation;
        if (!TextUtils.isEmpty(this.m)) {
            return this.m;
        }
        if (TianmuSDK.getInstance().getConfig() == null || K() == null || (tianmuLocation = K().getTianmuLocation()) == null) {
            return "";
        }
        String valueOf = String.valueOf(tianmuLocation.getLongitude());
        this.m = valueOf;
        return valueOf;
    }

    public String k() {
        String str = this.g;
        if (str != null) {
            return str;
        }
        if (K() != null) {
            String macAddress = K().getMacAddress();
            if (!TextUtils.isEmpty(macAddress)) {
                this.g = macAddress;
                return macAddress;
            }
        }
        return "";
    }

    public String l() {
        if (this.k == null) {
            this.k = Build.MODEL;
        }
        return this.k.toUpperCase();
    }

    public String m() {
        return (r.L().t() || TextUtils.isEmpty(this.d)) ? !TextUtils.isEmpty(this.f) ? this.f : "" : this.d;
    }

    public long n() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    public long o() {
        long j = this.J;
        if (j > 0) {
            return j;
        }
        long j2 = Build.TIME;
        if (j2 > 0) {
            this.J = j2;
        }
        return this.J;
    }

    public String p() {
        if (this.i == null) {
            this.i = Build.VERSION.RELEASE;
        }
        return this.i;
    }

    public String q() {
        String str = this.q;
        return str != null ? str : "";
    }

    public String r() {
        return !TextUtils.isEmpty(this.e) ? this.e : "";
    }

    public String s() {
        if (this.j == null) {
            this.j = Build.BRAND;
        }
        return this.j.toUpperCase();
    }

    public String t() {
        i1.a aVar = this.r;
        return (aVar == null || TextUtils.isEmpty(aVar.b)) ? "" : this.r.b;
    }

    public String u() {
        i1.a aVar = this.r;
        return (aVar == null || TextUtils.isEmpty(aVar.f10386a)) ? "" : this.r.f10386a;
    }

    public void v() {
        long currentTimeMillis = System.currentTimeMillis();
        if (this.r != null && currentTimeMillis - this.v > 600000) {
            D();
        }
        N();
    }

    public void w() {
        long currentTimeMillis = System.currentTimeMillis();
        if ((currentTimeMillis - this.I) / 1000 < 600) {
            return;
        }
        this.I = currentTimeMillis;
        F();
        G();
        E();
    }

    public void x() {
        this.x = false;
    }

    public void y() {
        this.z = false;
    }

    public void z() {
        this.A = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (android.text.TextUtils.isEmpty(r2) == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void i(android.content.Context r2) {
        /*
            r1 = this;
            boolean r0 = r1.x
            if (r0 == 0) goto L5
            goto L53
        L5:
            r0 = 1
            r1.x = r0
            com.tianmu.config.TianmuInitConfig r0 = r1.J()
            if (r0 == 0) goto L53
            com.tianmu.config.TianmuInitConfig r0 = r1.J()
            boolean r0 = r0.isCanUsePhoneState()
            if (r0 == 0) goto L29
            java.lang.String r2 = com.tianmu.biz.utils.x.a(r2)
            r1.f10754a = r2
            com.tianmu.biz.utils.n0.a(r2)
            java.lang.String r2 = r1.f10754a
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L53
        L29:
            com.tianmu.config.TianmuCustomController r2 = r1.K()
            if (r2 == 0) goto L40
            com.tianmu.config.TianmuCustomController r2 = r1.K()
            java.lang.String r2 = r2.getAndroidId()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L40
        L3d:
            r1.f10754a = r2
            goto L53
        L40:
            java.lang.String r2 = r1.f10754a
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L53
            java.lang.String r2 = com.tianmu.biz.utils.n0.a()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L53
            goto L3d
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.c.p.j.i(android.content.Context):void");
    }

    private void j(Context context) {
        if (this.z) {
            return;
        }
        this.z = true;
        if (J() != null) {
            if (J().isCanUsePhoneState()) {
                String b = com.tianmu.biz.utils.x.b(context);
                this.b = b;
                n0.b(b);
                if (!TextUtils.isEmpty(this.b)) {
                    return;
                }
            }
            if (K() != null) {
                String devImei = K().getDevImei();
                if (!TextUtils.isEmpty(devImei)) {
                    this.b = devImei;
                }
            }
            if (TextUtils.isEmpty(this.b)) {
                String b2 = n0.b();
                if (TextUtils.isEmpty(b2)) {
                    return;
                }
                this.b = b2;
            }
        }
    }

    private void k(Context context) {
        if (this.A) {
            return;
        }
        this.A = true;
        if (J() != null) {
            if (J().isCanUsePhoneState()) {
                String c = com.tianmu.biz.utils.x.c(context);
                this.c = c;
                n0.c(c);
            }
            if (TextUtils.isEmpty(this.c)) {
                String c2 = n0.c();
                if (TextUtils.isEmpty(c2)) {
                    return;
                }
                this.c = c2;
            }
        }
    }

    public String a() {
        if (!TextUtils.isEmpty(this.o)) {
            return this.o;
        }
        M();
        return h();
    }

    public String b(Context context) {
        if (!TextUtils.isEmpty(this.f10754a)) {
            return this.f10754a;
        }
        i(context);
        return c();
    }

    public String c(Context context) {
        if (!TextUtils.isEmpty(this.b)) {
            return this.b;
        }
        j(context);
        return f();
    }

    public String d(Context context) {
        if (!TextUtils.isEmpty(this.c)) {
            return this.c;
        }
        k(context);
        return g();
    }

    public String e(Context context) {
        long currentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(this.l)) {
            if (currentTimeMillis - this.u <= 600000) {
                return this.l;
            }
            B();
        }
        b(context, currentTimeMillis);
        return i();
    }

    public String f(Context context) {
        long currentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(this.m)) {
            if (currentTimeMillis - this.u <= 600000) {
                return this.m;
            }
            B();
        }
        c(context, currentTimeMillis);
        return j();
    }

    public String g(Context context) {
        long currentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(this.g)) {
            if (currentTimeMillis - this.t <= 600000) {
                return this.g;
            }
            C();
        }
        d(context, currentTimeMillis);
        return k();
    }

    public String h(Context context) {
        long currentTimeMillis = System.currentTimeMillis();
        if (this.h == null || currentTimeMillis - this.s > 600000) {
            this.s = currentTimeMillis;
            String a2 = j0.a(context);
            if ("unknown".equals(a2)) {
                a2 = "";
            }
            this.h = a2;
        }
        return this.h;
    }

    private void b(Context context, long j) {
        TianmuLocationProvider tianmuLocation;
        TianmuInitConfig config = TianmuSDK.getInstance().getConfig();
        if (config == null) {
            return;
        }
        if (!config.isCanUseLocation()) {
            if (K() == null || (tianmuLocation = K().getTianmuLocation()) == null) {
                return;
            }
            this.l = String.valueOf(tianmuLocation.getLatitude());
            return;
        }
        if (context != null) {
            Location a2 = a(context, j);
            String str = "";
            if (a2 != null) {
                str = a2.getLatitude() + "";
            }
            this.l = str;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            n0.e(this.l);
        }
    }

    private void c(Context context, long j) {
        TianmuLocationProvider tianmuLocation;
        TianmuInitConfig config = TianmuSDK.getInstance().getConfig();
        if (config == null) {
            return;
        }
        if (!config.isCanUseLocation()) {
            if (K() == null || (tianmuLocation = K().getTianmuLocation()) == null) {
                return;
            }
            this.m = String.valueOf(tianmuLocation.getLongitude());
            return;
        }
        if (context != null) {
            Location a2 = a(context, j);
            String str = "";
            if (a2 != null) {
                str = a2.getLongitude() + "";
            }
            this.m = str;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            n0.f(this.m);
        }
    }

    private void d(Context context, long j) {
        if (this.y) {
            return;
        }
        this.t = j;
        this.y = true;
        if (J() != null) {
            if (J().isCanUseWifiState()) {
                String d = com.tianmu.biz.utils.x.d(context);
                this.g = d;
                n0.g(d);
                if (!TextUtils.isEmpty(this.g)) {
                    return;
                }
            }
            if (K() != null) {
                String macAddress = K().getMacAddress();
                if (!TextUtils.isEmpty(macAddress)) {
                    this.g = macAddress;
                }
            }
            if (TextUtils.isEmpty(this.g)) {
                String g = n0.g();
                if (TextUtils.isEmpty(g)) {
                    return;
                }
                this.g = g;
            }
        }
    }

    public String a(Context context) {
        if (context != null && this.n == null) {
            this.n = "PHONE";
            try {
                if ((context.getResources().getConfiguration().screenLayout & 15) >= 3) {
                    this.n = "PAD";
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return this.n;
    }
}
