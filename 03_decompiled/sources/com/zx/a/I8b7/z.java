package com.zx.a.I8b7;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class z {

    /* renamed from: a, reason: collision with root package name */
    public static float f12738a;

    public static int a(Context context, float f) {
        if (f12738a == 0.0f) {
            f12738a = context.getResources().getDisplayMetrics().density;
        }
        return (int) ((f * f12738a) + 0.5f);
    }
}
