package com.xiaomi.onetrack.c;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11932a = ijiami_1011.s.s.s.d(new byte[]{112, 71, 9, 89, 6, 2, 0, Ascii.SYN, 70, 117, 79, 3, 81, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC2, 87, 16}, "25f8ba");
    private static String b = ijiami_1011.s.s.s.d(new byte[]{13, 8, 84, 16, 69, 82, 2, 14, 109, 82, 69, 9, 3, 2, 82, 5, 68, 71}, "bf1d73");
    private static Handler c;

    public static void a() {
        if (c == null) {
            synchronized (a.class) {
                try {
                    if (c == null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(ijiami_1011.s.s.s.d(new byte[]{90, 10, 95, Ascii.NAK, 45, 95, 47, 0, 87, 84, 82, 2, 19, 94, Ascii.SYN}, "3d6ad9"));
                        sb.append(Thread.currentThread().getId());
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
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{118, 17, 9, 83, 85, 6, 0, Ascii.SYN, 70, 117, 79, 3, 87, Ascii.SYN, Ascii.DC2, 93, 67, 69, 91, 69}, "4cf21e"));
        sb.append(Thread.currentThread().getId());
        a();
        c.post(runnable);
    }
}
