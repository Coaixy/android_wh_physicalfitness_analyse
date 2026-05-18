package cn.fly.tools;

import cn.fly.commons.x;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class b implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    private static Thread.UncaughtExceptionHandler f1379a = null;
    private static volatile boolean b = false;
    private static AtomicBoolean c = new AtomicBoolean(false);

    private b() {
    }

    public static synchronized void a() {
        synchronized (b.class) {
            if (!b && x.i && c.compareAndSet(false, true)) {
                FlyLog.getInstance().d("reg UEH", new Object[0]);
                f1379a = Thread.getDefaultUncaughtExceptionHandler();
                Thread.setDefaultUncaughtExceptionHandler(new b());
            }
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            FlyLog.getInstance().d("UE handled, processing...", new Object[0]);
            FlyLog.getInstance().crash(th);
        } catch (Throwable th2) {
            try {
                FlyLog.getInstance().d(th2);
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = f1379a;
                if (uncaughtExceptionHandler == null || (uncaughtExceptionHandler instanceof b)) {
                    return;
                }
            } finally {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = f1379a;
                if (uncaughtExceptionHandler2 != null && !(uncaughtExceptionHandler2 instanceof b)) {
                    uncaughtExceptionHandler2.uncaughtException(thread, th);
                }
            }
        }
    }
}
