package com.netease.NetSecKit.a;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {
    private static volatile c b;
    private static volatile com.netease.NetSecKit.a.b.a d;

    /* renamed from: a, reason: collision with root package name */
    private b f7089a;
    private Context c;

    private c(Context context) {
        this.f7089a = b.a(context);
        this.c = context;
        a().a(context);
    }

    private a a(int i) {
        return this.f7089a.a(i);
    }

    public com.netease.NetSecKit.a.a.b b() {
        return (com.netease.NetSecKit.a.a.b) a(5);
    }

    public static com.netease.NetSecKit.a.b.a a() {
        if (d == null) {
            d = new com.netease.NetSecKit.a.b.b();
        }
        return d;
    }

    public static c a(Context context) {
        if (b != null) {
            return b;
        }
        if (context == null) {
            return null;
        }
        try {
            synchronized (c.class) {
                try {
                    if (b == null) {
                        b = new c(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return b;
        } catch (Throwable unused) {
            return null;
        }
    }
}
