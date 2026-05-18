package com.amap.api.col.p0003nsl;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class nh {

    /* renamed from: a, reason: collision with root package name */
    private static nh f3014a;
    private final Context b;
    private final String c = no.a(ms.c("RYW1hcF9kZXZpY2VfYWRpdQ"));

    private nh(Context context) {
        this.b = context.getApplicationContext();
    }

    public static nh a(Context context) {
        if (f3014a == null) {
            synchronized (nh.class) {
                try {
                    if (f3014a == null) {
                        f3014a = new nh(context);
                    }
                } finally {
                }
            }
        }
        return f3014a;
    }

    public final synchronized void a() {
        try {
            if (mj.c() == null) {
                mj.a(nl.a());
            }
        } catch (Throwable unused) {
        }
    }

    public final void a(String str) {
        ni.a(this.b).a(this.c);
        ni.a(this.b).b(str);
    }
}
