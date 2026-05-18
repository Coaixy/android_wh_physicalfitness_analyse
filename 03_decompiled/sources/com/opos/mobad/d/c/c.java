package com.opos.mobad.d.c;

import android.os.Handler;
import android.os.Looper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static Handler f8205a = new Handler(Looper.getMainLooper());

    public static final Handler a() {
        return f8205a;
    }

    public static final void b(Runnable runnable) {
        f8205a.removeCallbacks(runnable);
    }

    public static final void c(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f8205a.post(runnable);
        }
    }

    public static void a(Runnable runnable) {
        f8205a.post(runnable);
    }

    public static final void a(Runnable runnable, long j) {
        f8205a.postDelayed(runnable, j);
    }
}
