package com.opos.mobad.service.g;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.opos.cmn.f.c;
import com.opos.cmn.i.f;
import com.opos.mobad.ad.e;
import com.opos.mobad.b.a.ae;
import com.opos.mobad.b.a.al;
import com.opos.mobad.b.a.e;
import com.opos.mobad.b.a.h;
import com.opos.mobad.b.a.l;
import com.opos.mobad.b.a.m;
import com.opos.mobad.b.a.n;
import com.opos.mobad.b.a.o;
import com.opos.mobad.b.a.p;
import com.opos.mobad.b.a.q;
import com.opos.mobad.b.a.w;
import com.opos.mobad.b.a.z;
import com.opos.mobad.service.d.a;
import com.opos.mobad.service.e.d;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static ae f8709a;
    private static o b;

    public static final h a(Context context, String str, String str2, String str3) {
        int valueOf;
        int unsafeCheckOp;
        HashMap hashMap = new HashMap();
        int i = 1;
        if (Build.VERSION.SDK_INT <= 33) {
            valueOf = 1;
        } else {
            int i2 = 0;
            try {
                unsafeCheckOp = ((AppOpsManager) context.getSystemService("appops")).unsafeCheckOp("android:direction_sensors", Process.myUid(), context.getPackageName());
                com.opos.cmn.an.f.a.b("", "unsafeCheckOp:" + unsafeCheckOp);
                if (unsafeCheckOp == 3) {
                    i = 2;
                } else if (unsafeCheckOp != 0) {
                    i = 0;
                }
                i2 = i;
            } catch (Throwable th) {
                com.opos.cmn.an.f.a.a("", "getAppInfo", th);
            }
            valueOf = Integer.valueOf(i2);
        }
        hashMap.put("accelerationStatus", valueOf);
        return new h.a().a(str).b(str2).c(str3).a(hashMap).b();
    }

    public static final al b() {
        return new al.a().a(Boolean.valueOf(d.a().e())).a(d.a().f()).b(d.a().g()).b();
    }

    public static final e c() {
        d.b l = d.a().l();
        if (l == null) {
            return null;
        }
        return new e.a().a(l.b).a(Integer.valueOf(l.f8700a)).b();
    }

    public static final String d() {
        try {
            return System.getProperty("http.agent");
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("", "", (Throwable) e);
            return "";
        }
    }

    public static final ae e() {
        if (f8709a == null) {
            f8709a = new ae.a().a(Integer.valueOf(d.a().m())).a(d.a().n()).b(Integer.valueOf(d.a().o())).c(Integer.valueOf(c.a().a())).b();
        }
        return f8709a;
    }

    private static final o f() {
        if (b == null) {
            b = new o.a().a(d.a().h()).c(d.a().j()).b(d.a().i()).b();
        }
        return b;
    }

    public static final n a(Context context) {
        m.a k = new m.a().b(com.opos.mobad.service.e.b.n().f()).c("").g(com.opos.mobad.service.d.a.a().n()).h(com.opos.mobad.service.d.a.a().h()).i(com.opos.mobad.service.d.a.a().i()).j(com.opos.mobad.service.d.a.a().j()).k(com.opos.mobad.service.e.b.n().d() ? f.a(context) : "");
        a.C0965a l = com.opos.mobad.service.d.a.a().l();
        if (l != null) {
            k.a(l.f8685a).a((Integer) 1);
        } else {
            k.a("");
        }
        m b2 = k.b();
        p b3 = new p.a().a(Float.valueOf(com.opos.cmn.an.h.f.a.f(context))).a(Integer.valueOf(com.opos.cmn.an.h.f.a.c(context))).b(Integer.valueOf(com.opos.cmn.an.h.f.a.b(context))).b();
        double[] dArr = {0.0d, 0.0d};
        e.a c = com.opos.mobad.service.e.b.n().c();
        if (c != null) {
            dArr[0] = c.a();
            dArr[1] = c.b();
        }
        return new n.a().a(b2).a(f()).a(b3).a(new q.a().a(new l.a().b(String.valueOf(dArr[0])).a(String.valueOf(dArr[1])).a(Long.valueOf(System.currentTimeMillis())).b()).a(c(context)).a(a(d.a().r())).a(Integer.valueOf(com.opos.cmn.an.h.f.a.i(context))).b()).a(com.opos.cmn.an.c.c.a()).b(d()).c(com.opos.cmn.an.c.a.a(context)).d(com.opos.mobad.service.d.a.a().c()).e(com.opos.mobad.service.d.a.a().d()).a(Boolean.valueOf(com.opos.cmn.an.f.a.b(context))).b();
    }

    public static final z b(Context context) {
        d.b k = d.a().k();
        return new z.a().a(k.b).a(Integer.valueOf(k.f8700a)).b();
    }

    private static final q.b c(Context context) {
        q.b bVar;
        bVar = q.b.CONNECTION_UNKNOWN;
        String h = com.opos.cmn.an.h.c.a.h(context);
        h.hashCode();
        switch (h) {
            case "2g":
                return q.b.CELL_2G;
            case "3g":
                return q.b.CELL_3G;
            case "4g":
                return q.b.CELL_4G;
            case "5g":
                return q.b.CELL_5G;
            case "wifi":
                return q.b.WIFI;
            default:
                return bVar;
        }
    }

    private static final q.c a(String str) {
        q.c cVar = q.c.UNKNOWN_OPERATOR;
        if (TextUtils.isEmpty(str)) {
            return cVar;
        }
        str.hashCode();
        switch (str) {
            case "telecom":
                return q.c.CHINA_TELECOM;
            case "mobile":
                return q.c.CHINA_MOBILE;
            case "unicom":
                return q.c.CHINA_UNICOM;
            default:
                return cVar;
        }
    }

    public static final w a() {
        return new w.a().a(Boolean.valueOf(d.a().c())).a(d.a().d()).b(d.a().b()).a(Long.valueOf(d.a().q())).b();
    }
}
