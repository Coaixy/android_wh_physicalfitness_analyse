package cn.fly.tcp;

import cn.fly.FlySDK;
import cn.fly.commons.ae;
import cn.fly.commons.q;
import cn.fly.mcl.TcpStatus;
import cn.fly.tcp.impl.h;
import cn.fly.tools.utils.i;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static final ScheduledExecutorService f1306a = Executors.newSingleThreadScheduledExecutor();
    private static AtomicBoolean b = new AtomicBoolean(false);
    private AtomicBoolean c = new AtomicBoolean(false);

    public void a() {
        if (this.c.compareAndSet(false, true)) {
            h.b().a(FlySDK.getContext(), q.a(), b.a().f());
            ae.b().a("use_config", false);
            a(0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final int i, int i2) {
        cn.fly.tcp.a.c.a().b("sched: count: " + i + ", delay: " + i2 + "s");
        if (h.b().c()) {
            return;
        }
        f1306a.schedule(new i() { // from class: cn.fly.tcp.a.1
            @Override // cn.fly.tools.utils.i
            public void a() {
                a.this.a(5000, new cn.fly.tools.utils.d<Boolean>() { // from class: cn.fly.tcp.a.1.1
                    @Override // cn.fly.tools.utils.d
                    public void a(Boolean bool) {
                        if (bool.booleanValue()) {
                            h.b().f();
                            h.b().b(TcpStatus.obtain(10));
                        } else if (h.b().a()) {
                            h.b().b(TcpStatus.obtain(22));
                        } else {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            a.this.a(i + 1, 30);
                        }
                    }
                });
            }
        }, i2, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r6, final cn.fly.tools.utils.d<java.lang.Boolean> r7) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tcp.a.a(int, cn.fly.tools.utils.d):void");
    }
}
