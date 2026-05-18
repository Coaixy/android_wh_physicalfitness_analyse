package com.igexin.push.core.a.a;

import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.igexin.push.core.d;
import com.igexin.push.core.k;
import com.igexin.push.d.c.i;
import com.igexin.push.d.c.p;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class f extends com.igexin.push.core.a.a {
    private static final String b = "RegisterResult";

    @Override // com.igexin.push.core.a.a
    public final void a() {
    }

    @Override // com.igexin.push.core.a.a
    public final void b() {
    }

    @Override // com.igexin.push.core.a.a
    public final boolean c() {
        return false;
    }

    @Override // com.igexin.push.core.a.a
    public final boolean a(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            com.igexin.c.a.c.a.a("register resp |" + pVar.b + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + com.igexin.push.core.e.z, new Object[0]);
            com.igexin.c.a.c.a.a("register resp cid = " + pVar.d + " device id = " + pVar.e, new Object[0]);
            if (pVar.b != com.igexin.push.core.e.z) {
                com.igexin.push.core.e.v = false;
                com.igexin.c.a.c.a.a(b, "change session : from [" + com.igexin.push.core.e.z + "] to [" + pVar.b + "]");
                com.igexin.c.a.c.a.a("RegisterResult change session : from [" + com.igexin.push.core.e.z + "] to [" + pVar.b + "]", new Object[0]);
                com.igexin.c.a.c.a.a(b, "change cid : from [" + com.igexin.push.core.e.A + "] to [" + pVar.d + "]");
                com.igexin.c.a.c.a.a("RegisterResult change cid : from [" + com.igexin.push.core.e.A + "] to [" + pVar.d + "]", new Object[0]);
                if (TextUtils.isEmpty(pVar.d) || TextUtils.isEmpty(pVar.e)) {
                    com.igexin.push.core.e.f.a().a(pVar.b);
                } else {
                    com.igexin.push.core.e.f a2 = com.igexin.push.core.e.f.a();
                    String str = pVar.d;
                    String str2 = pVar.e;
                    com.igexin.push.core.e.z = pVar.b;
                    if (TextUtils.isEmpty(com.igexin.push.core.e.H)) {
                        com.igexin.push.core.e.H = str2;
                    }
                    com.igexin.push.core.e.A = str;
                    a2.c();
                }
                com.igexin.push.core.e.Q = 0L;
            }
            long j = com.igexin.push.core.e.z;
            String str3 = com.igexin.push.core.e.A;
            String str4 = com.igexin.push.core.e.H;
            com.igexin.c.a.c.a.a("loginReqAfterRegister|new session:" + com.igexin.push.core.e.z + ", cid :" + com.igexin.push.core.e.A + ", devId :" + com.igexin.push.core.e.H, new Object[0]);
            k.a();
            i d = k.d();
            com.igexin.push.e.a aVar = d.a.f6125a.h;
            StringBuilder sb = new StringBuilder("S-");
            sb.append(d.b);
            aVar.a(sb.toString(), d, true);
        }
        return true;
    }
}
