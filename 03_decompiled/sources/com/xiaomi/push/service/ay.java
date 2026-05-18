package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ay implements aa {

    /* renamed from: a, reason: collision with root package name */
    private static volatile ay f12374a;

    /* renamed from: a, reason: collision with other field name */
    private long f992a;

    /* renamed from: a, reason: collision with other field name */
    Context f993a;

    /* renamed from: a, reason: collision with other field name */
    private SharedPreferences f994a;

    /* renamed from: a, reason: collision with other field name */
    private volatile boolean f996a = false;

    /* renamed from: a, reason: collision with other field name */
    private ConcurrentHashMap<String, a> f995a = new ConcurrentHashMap<>();

    public static abstract class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        long f12376a;

        /* renamed from: a, reason: collision with other field name */
        String f997a;

        public a(String str, long j) {
            this.f997a = str;
            this.f12376a = j;
        }

        public abstract void a(ay ayVar);

        @Override // java.lang.Runnable
        public void run() {
            if (ay.f12374a != null) {
                Context context = ay.f12374a.f993a;
                if (com.xiaomi.push.av.c(context)) {
                    if (System.currentTimeMillis() - ay.f12374a.f994a.getLong(":ts-" + this.f997a, 0L) > this.f12376a || com.xiaomi.push.ac.a(context)) {
                        com.xiaomi.push.p.a(ay.f12374a.f994a.edit().putLong(":ts-" + this.f997a, System.currentTimeMillis()));
                        a(ay.f12374a);
                    }
                }
            }
        }
    }

    private ay(Context context) {
        this.f993a = context.getApplicationContext();
        this.f994a = context.getSharedPreferences("sync", 0);
    }

    public static ay a(Context context) {
        if (f12374a == null) {
            synchronized (ay.class) {
                try {
                    if (f12374a == null) {
                        f12374a = new ay(context);
                    }
                } finally {
                }
            }
        }
        return f12374a;
    }

    public final String a(String str, String str2) {
        return this.f994a.getString(str + ":" + str2, "");
    }

    @Override // com.xiaomi.push.service.aa
    /* renamed from: a, reason: collision with other method in class */
    public final void mo796a() {
        if (this.f996a) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f992a < 3600000) {
            return;
        }
        this.f992a = currentTimeMillis;
        this.f996a = true;
        com.xiaomi.push.af.a(this.f993a).a(new Runnable() { // from class: com.xiaomi.push.service.ay.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Iterator it = ay.this.f995a.values().iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).run();
                    }
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("Sync job exception :" + e.getMessage());
                }
                ay.this.f996a = false;
            }
        }, (int) (Math.random() * 10.0d));
    }

    public final void a(a aVar) {
        if (this.f995a.putIfAbsent(aVar.f997a, aVar) == null) {
            com.xiaomi.push.af.a(this.f993a).a(aVar, ((int) (Math.random() * 30.0d)) + 10);
        }
    }

    public final void a(String str, String str2, String str3) {
        com.xiaomi.push.p.a(f12374a.f994a.edit().putString(str + ":" + str2, str3));
    }
}
