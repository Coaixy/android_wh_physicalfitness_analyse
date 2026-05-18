package com.opos.exoplayer.core.i;

import android.annotation.TargetApi;
import android.os.Trace;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class x {
    public static void a() {
        if (y.f7847a >= 18) {
            b();
        }
    }

    @TargetApi(18)
    private static void b() {
        Trace.endSection();
    }

    public static void a(String str) {
        if (y.f7847a >= 18) {
            b(str);
        }
    }

    @TargetApi(18)
    private static void b(String str) {
        Trace.beginSection(str);
    }
}
