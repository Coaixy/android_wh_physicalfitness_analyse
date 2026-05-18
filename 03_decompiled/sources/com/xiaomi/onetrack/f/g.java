package com.xiaomi.onetrack.f;

import android.content.Context;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.i;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11966a = s.d(new byte[]{44, 90, 85, 108, 70, 3, 2, 14, 115, SignedBytes.MAX_POWER_OF_TWO, 71}, "c4084b");
    private static g b;

    private g(Context context) {
        i.a(new h(this, context.getApplicationContext()));
    }

    public static void a(Context context) {
        if (b == null) {
            b = new g(context);
        }
    }
}
