package com.xiaomi.onetrack.a.a;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11861a = s.d(new byte[]{118, 80, 123, 10, 88, 15, Ascii.NAK, 10, SignedBytes.MAX_POWER_OF_TWO, 116, 85, 35, 79, 81, 85, 16, 66, 9, 19}, "746e6f");
    private static String b = s.d(new byte[]{95, 89, 85, 68, 70, 82, 2, 14, 109, 81, 83, 57, 93, 88, 94, 89, SignedBytes.MAX_POWER_OF_TWO, 92, 19, 58, 86, 82}, "070043");
    private static Handler c;

    private static void a() {
        if (c == null) {
            synchronized (a.class) {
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
        a();
        c.post(runnable);
    }

    public static void a(Runnable runnable, long j) {
        try {
            a();
            c.postDelayed(runnable, j);
        } catch (Throwable th) {
            p.b(f11861a, th.getMessage());
        }
    }
}
