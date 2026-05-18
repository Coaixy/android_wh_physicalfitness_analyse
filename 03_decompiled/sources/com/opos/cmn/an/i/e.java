package com.opos.cmn.an.i;

import com.opos.cmn.an.i.d;
import java.util.concurrent.ExecutorService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f7270a = new byte[0];
    private static d b;

    private static void a() {
        if (b == null) {
            synchronized (f7270a) {
                try {
                    if (b == null) {
                        b = new d.a().a(a.a()).b(a.b()).c(a.d()).d(a.c()).e(a.e()).a(a.f()).a();
                        com.opos.cmn.an.f.a.b("ThreadPoolTool", "initIfNeed ThreadPoolParams=" + b.toString());
                    }
                } finally {
                }
            }
        }
    }

    public static void a(Runnable runnable) {
        a();
        ExecutorService executorService = b.b;
        if (executorService != null) {
            try {
                executorService.execute(runnable);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("ThreadPoolTool", "executeIOTask", e);
            }
        }
    }
}
