package com.amap.api.col.p0003nsl;

import android.app.Activity;
import android.os.Build;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class iq {

    /* renamed from: a, reason: collision with root package name */
    private static final String f2774a = Build.BRAND + ":" + Build.MODEL + "_2";
    private static volatile ip b;

    public static ip a() {
        if (b == null) {
            synchronized (iq.class) {
                try {
                    if (b == null) {
                        b = b();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    private static ip b() {
        return ip.NORMAL;
    }

    public static void a(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        activity.getWindow().addFlags(1024);
    }
}
