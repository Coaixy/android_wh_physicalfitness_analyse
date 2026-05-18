package com.opos.mobad.service;

import android.os.Handler;
import android.os.Looper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static Handler f8669a = new Handler(Looper.getMainLooper());

    public static final Handler a() {
        return f8669a;
    }

    public static final void b(Runnable runnable) {
        f8669a.removeCallbacks(runnable);
    }

    public static final void c(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f8669a.post(runnable);
        }
    }

    public static void a(Runnable runnable) {
        f8669a.post(runnable);
    }

    public static final void a(Runnable runnable, long j) {
        f8669a.postDelayed(runnable, j);
    }
}
