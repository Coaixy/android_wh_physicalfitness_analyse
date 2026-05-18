package com.igexin.push.c;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
class f extends com.igexin.push.f.b.f {
    private static f c;
    private boolean e;
    private static final String b = b.f6027a + f.class.getName();

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f6034a = new AtomicBoolean(false);

    private f() {
        super(10L, (byte) 0);
        this.p = true;
    }

    private void b(long j) {
        a(j, TimeUnit.MILLISECONDS);
    }

    public static synchronized f g() {
        f fVar;
        synchronized (f.class) {
            try {
                if (c == null) {
                    c = new f();
                }
                fVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    @Override // com.igexin.c.a.d.a.e
    public final int c() {
        return 20150607;
    }

    @Override // com.igexin.push.f.b.f
    public final void h() {
        long j = b.c;
        a(j, TimeUnit.MILLISECONDS);
        if (this.e) {
            String str = b;
            com.igexin.c.a.c.a.a(str, "detect task already stop");
            com.igexin.c.a.c.a.a(str + "|detect task already stop", new Object[0]);
            return;
        }
        StringBuilder sb = new StringBuilder();
        String str2 = b;
        sb.append(str2);
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(j / 1000);
        sb.append("s passed, do task method, start redect ~~~~");
        com.igexin.c.a.c.a.a(sb.toString(), new Object[0]);
        boolean e = com.igexin.push.g.c.e();
        com.igexin.push.core.e.n = e;
        if (e) {
            c.a().c();
            return;
        }
        com.igexin.c.a.c.a.a(str2 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + (j / 1000) + "s passed, network is unavailable, stop ###", new Object[0]);
    }

    public final void i() {
        this.p = false;
        this.e = true;
        l();
    }
}
