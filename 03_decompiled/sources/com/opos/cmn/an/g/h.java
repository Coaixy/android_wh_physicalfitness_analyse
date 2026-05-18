package com.opos.cmn.an.g;

import android.content.Context;
import com.opos.cmn.an.g.e;
import com.zjwh.android_wh_physicalfitness.utils.log.Constant;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private static e f7259a;
    private static final byte[] b = new byte[0];
    private static AtomicLong c = new AtomicLong(0);

    public static long a() {
        return c.getAndIncrement();
    }

    private static void b() {
        if (f7259a == null) {
            synchronized (b) {
                try {
                    if (f7259a == null) {
                        f7259a = new e.a().a(new com.opos.cmn.an.g.a.c.a()).a(new com.opos.cmn.an.g.a.b.a()).a(new com.opos.cmn.an.g.a.d.a()).a(new com.opos.cmn.an.g.a.e.a()).a();
                    }
                } finally {
                }
            }
        }
    }

    public static g a(Context context, long j, f fVar) {
        b bVar;
        Context applicationContext;
        b();
        if (context != null && fVar != null) {
            try {
                int i = fVar.f7255a;
                if (i == 0) {
                    bVar = f7259a.f7253a;
                    applicationContext = context.getApplicationContext();
                } else {
                    if (i == 1) {
                        return f7259a.b.a(context.getApplicationContext(), j, fVar);
                    }
                    if (i == 2) {
                        return f7259a.c.a(context.getApplicationContext(), j, fVar);
                    }
                    if (i == 3) {
                        return f7259a.d.a(context.getApplicationContext(), j, fVar);
                    }
                    bVar = f7259a.f7253a;
                    applicationContext = context.getApplicationContext();
                }
                return bVar.a(applicationContext, j, fVar);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("NetTool", Constant.DEFAULT_MESSAGE, e);
            }
        }
        return null;
    }

    public static void a(long j) {
        try {
            f7259a.f7253a.a(j);
            f7259a.b.a(j);
            f7259a.c.a(j);
            f7259a.d.a(j);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("NetTool", "shutDown", e);
        }
    }
}
