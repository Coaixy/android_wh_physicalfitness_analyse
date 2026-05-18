package com.getui.gs.g;

import com.getui.gs.d.b;
import com.getui.gs.g.f;
import com.getui.gs.h.b;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class d {
    private static Timer b;

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicBoolean f4591a = new AtomicBoolean(false);
    private static long c = 0;

    public static void b() {
        com.getui.gs.h.a.a("session timer cancel");
        if (f4591a.getAndSet(false)) {
            b.cancel();
            com.getui.gs.h.a.a("session timer cancel success");
        }
        b = null;
    }

    public static /* synthetic */ void d() {
        f fVar;
        try {
            fVar = f.a.f4594a;
            fVar.a();
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
        }
    }

    public static /* synthetic */ void e() {
        com.getui.gs.d.b bVar;
        try {
            bVar = b.a.f4581a;
            bVar.a();
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
        }
    }

    public static void a() {
        if (f4591a.getAndSet(true)) {
            return;
        }
        Timer timer = new Timer();
        b = timer;
        timer.scheduleAtFixedRate(new TimerTask() { // from class: com.getui.gs.g.d.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                if (System.currentTimeMillis() - d.c < 4900) {
                    return;
                }
                long unused = d.c = System.currentTimeMillis();
                d.d();
                d.e();
                com.getui.gs.a.c.b();
            }
        }, 3000L, 5000L);
        com.getui.gs.h.a.a("session timer start");
    }
}
