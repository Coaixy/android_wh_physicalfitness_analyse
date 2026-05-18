package com.xiaomi.push;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class dh {

    /* renamed from: a, reason: collision with root package name */
    private static volatile dh f12140a;

    /* renamed from: a, reason: collision with other field name */
    private dg f298a;

    /* renamed from: a, reason: collision with other method in class */
    public dg m352a() {
        return this.f298a;
    }

    public static dh a() {
        if (f12140a == null) {
            synchronized (dh.class) {
                try {
                    if (f12140a == null) {
                        f12140a = new dh();
                    }
                } finally {
                }
            }
        }
        return f12140a;
    }

    public void a(dg dgVar) {
        this.f298a = dgVar;
    }
}
