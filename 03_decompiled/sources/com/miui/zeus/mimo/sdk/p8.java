package com.miui.zeus.mimo.sdk;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class p8 {

    /* renamed from: a, reason: collision with root package name */
    public static Context f6839a;
    public static Handler b = new Handler(Looper.getMainLooper());
    public static Handler c;
    public static boolean d;
    public static String e;

    public static Context a() {
        return f6839a;
    }

    public static Handler b() {
        if (f6839a == null) {
            throw new IllegalStateException(ijiami_1011.s.s.s.d(new byte[]{38, 8, 90, 80, 0, 84, 41, 10, 94, 84, 82, Ascii.DC4, 65, Ascii.ETB, 93, 93, Ascii.DC4, 84, 5, 69, 80, 85, Ascii.ETB, 15, 15, 13, 65, Ascii.DC2, 3, 93, 7, 10, SignedBytes.MAX_POWER_OF_TWO, 85, Ascii.ETB, 19, Ascii.DC2, 13, 91, 85}, "ad52a8"));
        }
        if (c == null) {
            synchronized (p8.class) {
                try {
                    if (c == null) {
                        HandlerThread handlerThread = new HandlerThread(ijiami_1011.s.s.s.d(new byte[]{74, 0, 16, 74, 26, 86, 6, 72, 70, 81, 68, 13, Ascii.GS}, "0ee974") + f6839a.getPackageName());
                        if (!handlerThread.isAlive()) {
                            handlerThread.start();
                        }
                        c = new Handler(handlerThread.getLooper());
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public static void a(Context context) {
        if (f6839a == null) {
            int i = w8.f6983a;
            if (context != null && context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            f6839a = context;
        }
        if (TextUtils.isEmpty(e)) {
            e = UUID.randomUUID().toString();
        }
    }
}
