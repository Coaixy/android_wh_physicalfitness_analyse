package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class af {

    /* renamed from: a, reason: collision with root package name */
    private static volatile af f12034a;

    /* renamed from: a, reason: collision with other field name */
    private SharedPreferences f124a;

    /* renamed from: a, reason: collision with other field name */
    private ScheduledThreadPoolExecutor f127a = new ScheduledThreadPoolExecutor(1);

    /* renamed from: a, reason: collision with other field name */
    private Map<String, ScheduledFuture> f126a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private Object f125a = new Object();

    public static abstract class a implements Runnable {
        /* renamed from: a */
        public abstract String mo266a();
    }

    public static class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        a f12037a;

        public b(a aVar) {
            this.f12037a = aVar;
        }

        public void a() {
        }

        public void b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
            this.f12037a.run();
            b();
        }
    }

    private af(Context context) {
        this.f124a = context.getSharedPreferences("mipush_extra", 0);
    }

    public boolean b(a aVar, int i) {
        if (aVar == null || a(aVar) != null) {
            return false;
        }
        ScheduledFuture<?> schedule = this.f127a.schedule(new b(aVar) { // from class: com.xiaomi.push.af.2
            @Override // com.xiaomi.push.af.b
            public void b() {
                synchronized (af.this.f125a) {
                    af.this.f126a.remove(super.f12037a.mo266a());
                }
            }
        }, i, TimeUnit.SECONDS);
        synchronized (this.f125a) {
            this.f126a.put(aVar.mo266a(), schedule);
        }
        return true;
    }

    public static af a(Context context) {
        if (f12034a == null) {
            synchronized (af.class) {
                try {
                    if (f12034a == null) {
                        f12034a = new af(context);
                    }
                } finally {
                }
            }
        }
        return f12034a;
    }

    private static String a(String str) {
        return "last_job_time".concat(String.valueOf(str));
    }

    private ScheduledFuture a(a aVar) {
        ScheduledFuture scheduledFuture;
        synchronized (this.f125a) {
            scheduledFuture = this.f126a.get(aVar.mo266a());
        }
        return scheduledFuture;
    }

    public void a(Runnable runnable) {
        a(runnable, 0);
    }

    public void a(Runnable runnable, int i) {
        this.f127a.schedule(runnable, i, TimeUnit.SECONDS);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m213a(a aVar) {
        return b(aVar, 0);
    }

    public boolean a(a aVar, int i) {
        return a(aVar, i, 0);
    }

    public boolean a(a aVar, int i, int i2) {
        return a(aVar, i, i2, false);
    }

    public boolean a(a aVar, int i, int i2, final boolean z) {
        if (aVar == null || a(aVar) != null) {
            return false;
        }
        final String a2 = a(aVar.mo266a());
        b bVar = new b(aVar) { // from class: com.xiaomi.push.af.1
            @Override // com.xiaomi.push.af.b
            public void a() {
                super.a();
            }

            @Override // com.xiaomi.push.af.b
            public void b() {
                if (z) {
                    return;
                }
                af.this.f124a.edit().putLong(a2, System.currentTimeMillis()).commit();
            }
        };
        if (!z) {
            long abs = Math.abs(System.currentTimeMillis() - this.f124a.getLong(a2, 0L)) / 1000;
            if (abs < i - i2) {
                i2 = (int) (i - abs);
            }
        }
        try {
            ScheduledFuture<?> scheduleAtFixedRate = this.f127a.scheduleAtFixedRate(bVar, i2, i, TimeUnit.SECONDS);
            synchronized (this.f125a) {
                this.f126a.put(aVar.mo266a(), scheduleAtFixedRate);
            }
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return true;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m214a(String str) {
        synchronized (this.f125a) {
            try {
                ScheduledFuture scheduledFuture = this.f126a.get(str);
                if (scheduledFuture == null) {
                    return false;
                }
                this.f126a.remove(str);
                return scheduledFuture.cancel(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
