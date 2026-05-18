package com.umeng.commonsdk.internal;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {
    private static b b;

    /* renamed from: a, reason: collision with root package name */
    private Context f11361a;
    private c c;

    private b(Context context) {
        this.f11361a = context;
        this.c = new c(context);
    }

    public static synchronized b a(Context context) {
        b bVar;
        synchronized (b.class) {
            try {
                if (b == null) {
                    b = new b(context.getApplicationContext());
                }
                bVar = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public c a() {
        return this.c;
    }
}
