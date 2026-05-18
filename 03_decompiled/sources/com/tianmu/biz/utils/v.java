package com.tianmu.biz.utils;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    private static long f10398a;

    @TargetApi(16)
    public static long a(Context context) {
        long j = f10398a;
        if (j > 0) {
            return j;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        long j2 = memoryInfo.totalMem;
        f10398a = j2;
        return j2;
    }
}
