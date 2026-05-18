package com.autonavi.aps.amapapi.trans;

import android.content.Context;
import com.amap.api.col.p0003nsl.mf;
import com.amap.api.col.p0003nsl.mi;
import com.amap.api.col.p0003nsl.ml;
import com.amap.api.col.p0003nsl.mq;
import com.amap.api.col.p0003nsl.ms;
import com.amap.api.col.p0003nsl.ot;
import com.amap.api.col.p0003nsl.pa;
import com.amap.api.col.p0003nsl.pb;
import com.amap.api.maps.model.amap3dmodeltile.AMap3DTileBuildType;
import com.autonavi.aps.amapapi.utils.j;
import com.efs.sdk.base.Constants;
import com.google.common.net.HttpHeaders;
import com.igexin.push.g.s;
import com.obs.services.internal.utils.Mimetypes;
import com.tianmu.http.constant.HttpConstant;
import com.umeng.analytics.pro.bm;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class c {
    private static c b;

    /* renamed from: a, reason: collision with root package name */
    ot f3487a;
    private Context c;
    private int d = com.autonavi.aps.amapapi.utils.b.i;
    private boolean e = false;
    private int f = 0;

    private c(Context context) {
        this.f3487a = null;
        this.c = null;
        try {
            ml.a().a(context);
        } catch (Throwable unused) {
        }
        this.c = context;
        this.f3487a = ot.a();
    }

    public static c a(Context context) {
        if (b == null) {
            b = new c(context);
        }
        return b;
    }

    public final void a(long j, boolean z, int i) {
        try {
            this.e = z;
            this.d = Long.valueOf(j).intValue();
            this.f = i;
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "LocNetManager", "setOption");
        }
    }

    public final d a(Context context, byte[] bArr, String str, String str2, boolean z) {
        try {
            HashMap hashMap = new HashMap(16);
            d dVar = new d(context, com.autonavi.aps.amapapi.utils.b.c());
            try {
                hashMap.put("Content-Type", Mimetypes.MIMETYPE_OCTET_STREAM);
                hashMap.put("Accept-Encoding", Constants.CP_GZIP);
                hashMap.put("gzipped", "1");
                hashMap.put("Connection", HttpHeaders.KEEP_ALIVE);
                hashMap.put("User-Agent", "AMAP_Location_SDK_Android 6.4.5");
                hashMap.put("KEY", mf.f(context));
                hashMap.put("enginever", com.autonavi.aps.amapapi.utils.b.f3492a);
                String a2 = mi.a();
                String a3 = mi.a(context, a2, "key=" + mf.f(context));
                hashMap.put("ts", a2);
                hashMap.put("scode", a3);
                if (Double.valueOf(com.autonavi.aps.amapapi.utils.b.f3492a).doubleValue() >= 5.3d) {
                    hashMap.put("aps_s_src", "openapi");
                }
                hashMap.put("encr", "1");
                dVar.b(hashMap);
                String str3 = "loc";
                if (!z) {
                    str3 = "locf";
                }
                dVar.b(true);
                dVar.a(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "6.4.5", str3, 3));
                dVar.a(z);
                dVar.b(str);
                dVar.c(str2);
                dVar.c(j.a(bArr));
                dVar.setProxy(mq.a(context));
                HashMap hashMap2 = new HashMap(16);
                hashMap2.put("output", "bin");
                hashMap2.put(bm.bw, AMap3DTileBuildType.AIRPORT_TERMINAL);
                int i = this.f;
                if (i == 0) {
                    hashMap2.remove("custom");
                } else if (i == 1) {
                    hashMap2.put("custom", "language:cn");
                } else if (i != 2) {
                    hashMap2.remove("custom");
                } else {
                    hashMap2.put("custom", "language:en");
                }
                dVar.a(hashMap2);
                dVar.setConnectionTimeout(this.d);
                dVar.setSoTimeout(this.d);
                if (!this.e) {
                    return dVar;
                }
                dVar.setHttpProtocol(pa.c.HTTPS);
                return dVar;
            } catch (Throwable unused) {
                return dVar;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final pb a(d dVar) throws Throwable {
        if (this.e) {
            dVar.setHttpProtocol(pa.c.HTTPS);
        }
        return ot.a(dVar);
    }

    public final String a(Context context, double d, double d2) {
        try {
            HashMap hashMap = new HashMap(16);
            d dVar = new d(context, com.autonavi.aps.amapapi.utils.b.c());
            hashMap.clear();
            hashMap.put("Content-Type", HttpConstant.DEFAULT_CONTENT_TYPE);
            hashMap.put("Connection", HttpHeaders.KEEP_ALIVE);
            hashMap.put("User-Agent", "AMAP_Location_SDK_Android 6.4.5");
            HashMap hashMap2 = new HashMap(16);
            hashMap2.put("custom", "26260A1F00020002");
            hashMap2.put("key", mf.f(context));
            int i = this.f;
            if (i == 0) {
                hashMap2.remove("language");
            } else if (i == 1) {
                hashMap2.put("language", "zh-CN");
            } else if (i != 2) {
                hashMap2.remove("language");
            } else {
                hashMap2.put("language", "en");
            }
            hashMap2.put("curLocationType", j.m(this.c) ? "coarseLoc" : "fineLoc");
            String a2 = mi.a();
            String a3 = mi.a(context, a2, ms.b(hashMap2));
            hashMap2.put("ts", a2);
            hashMap2.put("scode", a3);
            dVar.b(("output=json&radius=1000&extensions=all&location=" + d2 + "," + d).getBytes("UTF-8"));
            dVar.b(false);
            dVar.a(true);
            dVar.a(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "6.4.5", "loc", 3));
            dVar.a(hashMap2);
            dVar.b(hashMap);
            dVar.setProxy(mq.a(context));
            dVar.setConnectionTimeout(com.autonavi.aps.amapapi.utils.b.i);
            dVar.setSoTimeout(com.autonavi.aps.amapapi.utils.b.i);
            try {
                dVar.c("http://dualstack-arestapi.amap.com/v3/geocode/regeo");
                dVar.b("http://restsdk.amap.com/v3/geocode/regeo");
                if (this.e) {
                    dVar.setHttpProtocol(pa.c.HTTPS);
                }
                return new String(ot.a(dVar).f3083a, s.b);
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "LocNetManager", "post");
                return null;
            }
        } catch (Throwable unused) {
        }
    }
}
