package com.tianmu.b.c;

import android.content.Context;
import android.content.res.Configuration;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.tianmu.TianmuSDK;
import com.tianmu.apilib.utils.h;
import com.tianmu.biz.utils.c1;
import com.tianmu.biz.utils.f;
import com.tianmu.biz.utils.g0;
import com.tianmu.biz.utils.g1;
import com.tianmu.biz.utils.k0;
import com.tianmu.biz.utils.m0;
import com.tianmu.biz.utils.p0;
import com.tianmu.biz.utils.v;
import com.tianmu.biz.utils.z;
import com.tianmu.c.j.j;
import com.tianmu.c.p.m;
import com.tianmu.c.p.o;
import com.tianmu.c.p.r;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {
    private static final b d = new b();

    /* renamed from: a, reason: collision with root package name */
    private long f10337a = -1;
    private String b;
    private String c;

    private b() {
    }

    private String d() {
        j d2 = r.L().d();
        return d2 != null ? d2.d() : "";
    }

    public static b e() {
        b bVar;
        synchronized (b.class) {
            try {
                bVar = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    private String f() {
        String m = com.tianmu.c.p.j.L().m();
        return m == null ? "" : m;
    }

    private long g() {
        long j = this.f10337a;
        if (j != -1) {
            return j;
        }
        try {
            this.f10337a = Long.parseLong(p0.a("ro.build.date.utc", "0")) * 1000;
        } catch (Exception e) {
            e.printStackTrace();
            this.f10337a = 0L;
        }
        return this.f10337a;
    }

    private String h() {
        if (this.b == null) {
            this.b = g1.a();
        }
        return this.b;
    }

    private String i() {
        j d2 = r.L().d();
        return d2 != null ? d2.e() : "";
    }

    private String j() {
        String r = com.tianmu.c.p.j.L().r();
        return r == null ? "" : r;
    }

    private String k() {
        if (this.c == null) {
            this.c = f.e(TianmuSDK.getInstance().getContext());
        }
        return this.c;
    }

    public String a() {
        return m.b().a();
    }

    public int b() {
        try {
            Configuration configuration = TianmuSDK.getInstance().getContext().getResources().getConfiguration();
            if (configuration != null) {
                if (2 == configuration.orientation) {
                    return 1;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public String c() {
        return h.b().a();
    }

    public Map<String, Object> a(String str, Boolean bool) {
        Context context = TianmuSDK.getInstance().getContext();
        long c = o.h().c();
        HashMap hashMap = new HashMap();
        hashMap.put("appid", d());
        hashMap.put("os", "1");
        hashMap.put("osversion", com.tianmu.c.p.j.L().p());
        hashMap.put("appversion", k0.b(context));
        hashMap.put("androidid", m0.k().a());
        hashMap.put("imei", m0.k().b());
        hashMap.put(SocializeProtocolConstants.PROTOCOL_KEY_MAC, m0.k().g());
        hashMap.put("imsi", m0.k().c());
        hashMap.put(com.hihonor.adsdk.base.g.j.e.a.hnadsw, f());
        hashMap.put("vaid", j());
        String h = com.tianmu.c.p.j.L().h(context);
        if (!TextUtils.isEmpty(h)) {
            h = h.toLowerCase();
        }
        hashMap.put("network", h);
        hashMap.put(LiveConfigKey.STANDARD, z.a() + "");
        hashMap.put("vendor", com.tianmu.c.p.j.L().s());
        hashMap.put("model", com.tianmu.c.p.j.L().l());
        hashMap.put("machine", a());
        hashMap.put(com.umeng.analytics.pro.f.C, m0.k().e());
        hashMap.put(com.umeng.analytics.pro.f.D, m0.k().f());
        hashMap.put("package", k0.c(context));
        hashMap.put("orientation", b() + "");
        hashMap.put("elapseTime", Long.valueOf(SystemClock.elapsedRealtime()));
        hashMap.put("vivostorever", e().k());
        hashMap.put("storeVersion", f.a(context));
        hashMap.put("hmsVer", f.b(context));
        hashMap.put("osUiVer", f.a());
        hashMap.put("harmonyOsVer", f.c());
        hashMap.put("ip_v6", m0.k().d());
        String h2 = m0.k().h();
        if (!TextUtils.isEmpty(h2)) {
            hashMap.put("sysUpdateMark", h2);
        }
        String j = m0.k().j();
        if (!TextUtils.isEmpty(j)) {
            hashMap.put("wifiname", j);
        }
        String i = m0.k().i();
        if (!TextUtils.isEmpty(i)) {
            hashMap.put("wifimac", i);
        }
        hashMap.put("sdkVersion", TianmuSDK.getInstance().getSdkVersion());
        hashMap.put("selfSdkVersion", com.tianmu.a.b.a.a());
        if (bool != null) {
            hashMap.put("videoAdPull", bool);
        }
        String h3 = h();
        if (!TextUtils.isEmpty(h3) && !"unknown".equals(h3)) {
            hashMap.put("romversion", h3);
        }
        long g = g();
        if (g > 0) {
            hashMap.put("comptime", Long.valueOf(g));
        }
        hashMap.put("ts", Long.valueOf(c));
        hashMap.put("sign", g0.a(c + i()));
        hashMap.put("screenwidth", Integer.valueOf(z.d()));
        hashMap.put("screenheight", Integer.valueOf(z.c()));
        hashMap.put("width", z.d() + "");
        hashMap.put("height", z.c() + "");
        hashMap.put("adtype", str);
        long n = com.tianmu.c.p.j.L().n();
        String b = c1.b(n);
        long o = com.tianmu.c.p.j.L().o();
        String a2 = c1.a(o);
        String b2 = c1.b(o);
        hashMap.put("osBootTime", Long.valueOf(n / 1000));
        if (!TextUtils.isEmpty(a2)) {
            hashMap.put("osUpdateTime", a2);
        }
        if (!TextUtils.isEmpty(b)) {
            hashMap.put("osBootTimeNanoSec", b);
        }
        if (!TextUtils.isEmpty(b2)) {
            hashMap.put("osUpdateTimeNanoSec", b2);
        }
        if (context != null) {
            hashMap.put("installApps", k0.a(context));
        }
        hashMap.put("diskSize", com.tianmu.c.p.j.L().e());
        hashMap.put("memorySize", Long.valueOf(v.a(TianmuSDK.getInstance().getContext())));
        return hashMap;
    }
}
