package com.tianmu.e.w;

import android.annotation.TargetApi;
import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private static final double f11114a = 1.0d / Math.pow(10.0d, 6.0d);

    public static double a(long j) {
        return (a() - j) * f11114a;
    }

    @TargetApi(17)
    public static long a() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
