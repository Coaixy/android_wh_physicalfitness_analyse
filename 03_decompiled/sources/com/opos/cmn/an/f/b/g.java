package com.opos.cmn.an.f.b;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static volatile boolean f7244a = false;

    public static synchronized void a(Context context, boolean z) {
        synchronized (g.class) {
            f7244a = z;
        }
    }

    public static synchronized boolean a(Context context) {
        boolean z;
        synchronized (g.class) {
            z = f7244a;
        }
        return z;
    }
}
