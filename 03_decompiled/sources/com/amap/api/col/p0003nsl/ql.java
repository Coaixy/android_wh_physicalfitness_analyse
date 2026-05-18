package com.amap.api.col.p0003nsl;

import android.os.SystemClock;
import com.amap.api.col.p0003nsl.qk;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ql {
    private static volatile ql g;
    private static Object h = new Object();
    private long c;
    private rq d;
    private rq f = new rq();

    /* renamed from: a, reason: collision with root package name */
    private qk f3115a = new qk();
    private qm b = new qm();
    private qh e = new qh();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public rq f3116a;
        public List<rr> b;
        public long c;
        public long d;
        public boolean e;
        public long f;
        public byte g;
        public String h;
        public List<rk> i;
        public boolean j;
    }

    private ql() {
    }

    public static ql a() {
        if (g == null) {
            synchronized (h) {
                try {
                    if (g == null) {
                        g = new ql();
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public final qn a(a aVar) {
        qn qnVar = null;
        if (aVar == null) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        rq rqVar = this.d;
        if (rqVar == null || aVar.f3116a.a(rqVar) >= 10.0d) {
            qk.a a2 = this.f3115a.a(aVar.f3116a, aVar.j, aVar.g, aVar.h, aVar.i);
            List<rr> a3 = this.b.a(aVar.f3116a, aVar.b, aVar.e, aVar.d, currentTimeMillis);
            if (a2 != null || a3 != null) {
                ri.a(this.f, aVar.f3116a, aVar.f, currentTimeMillis);
                qnVar = new qn(0, this.e.a(this.f, a2, aVar.c, a3));
            }
            this.d = aVar.f3116a;
            this.c = elapsedRealtime;
        }
        return qnVar;
    }
}
