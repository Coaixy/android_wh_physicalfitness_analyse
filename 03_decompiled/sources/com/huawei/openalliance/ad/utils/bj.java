package com.huawei.openalliance.ad.utils;

import android.os.Handler;
import android.os.Looper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class bj {
    private static final v Code = new v(new Handler(Looper.getMainLooper()));

    public static void Code(Runnable runnable) {
        Code.Code(runnable);
    }

    public static void Code(Runnable runnable, long j) {
        Code.Code(runnable, null, j);
    }

    public static void Code(Runnable runnable, String str) {
        Code.Code(runnable, str, 0L);
    }

    public static void Code(Runnable runnable, String str, long j) {
        Code.Code(runnable, str, j);
    }

    public static void Code(String str) {
        Code.Code(str);
    }
}
