package com.xiaomi.onetrack.c;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.common.base.Ascii;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11933a = ijiami_1011.s.s.s.d(new byte[]{112, 6, 119, 72, 86, 86, Ascii.DC4, 17, 93, 66}, "4d2035");
    private static String b = ijiami_1011.s.s.s.d(new byte[]{11, 92, 92, 71, 71, 89, 2, 14, 109, 84, 85}, "d29358");
    private static Handler c;

    private static void a() {
        if (c == null) {
            synchronized (b.class) {
                try {
                    if (c == null) {
                        HandlerThread handlerThread = new HandlerThread(b);
                        handlerThread.start();
                        c = new Handler(handlerThread.getLooper());
                    }
                } finally {
                }
            }
        }
    }

    public static void a(Runnable runnable) {
        try {
            a();
            c.post(runnable);
        } catch (Throwable th) {
            com.xiaomi.onetrack.util.p.b(f11933a, th.getMessage());
        }
    }

    public static void a(Runnable runnable, long j) {
        try {
            a();
            c.postDelayed(runnable, j);
        } catch (Throwable th) {
            com.xiaomi.onetrack.util.p.b(f11933a, th.getMessage());
        }
    }
}
