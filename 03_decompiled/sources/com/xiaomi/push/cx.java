package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class cx {

    /* renamed from: a, reason: collision with root package name */
    private static int f12122a = 0;

    /* renamed from: a, reason: collision with other field name */
    private static boolean f262a = true;

    private static int a(Context context) {
        if (f12122a <= 0) {
            f12122a = j.b(context);
        }
        return f12122a;
    }

    private static void b(Context context, long j, int i) {
        cu.a("reset");
        m341a(context).edit().clear().putLong(com.umeng.analytics.pro.f.p, j).putInt("current_screen_state", i).putLong("current_screen_state_start_time", j).putInt("xmsf_vc", a(context)).putInt("android_vc", Build.VERSION.SDK_INT).apply();
    }

    public static void c(final Context context, final long j, final boolean z) {
        af.a(context).a(new Runnable() { // from class: com.xiaomi.push.cx.3
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    cx.k(context, j, z);
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("PowerStatsSP onPing exception: " + e.getMessage());
                }
            }
        });
    }

    public static void d(final Context context, final long j, final boolean z) {
        af.a(context).a(new Runnable() { // from class: com.xiaomi.push.cx.4
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    cx.l(context, j, z);
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("PowerStatsSP onPong exception: " + e.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void i(Context context, long j, boolean z) {
        int i;
        SharedPreferences.Editor putInt;
        synchronized (cx.class) {
            try {
                cu.a("recordSendMsg start");
                int a2 = a(z);
                SharedPreferences m341a = m341a(context);
                long j2 = m341a.getLong(com.umeng.analytics.pro.f.p, 0L);
                if (j2 <= 0) {
                    a(context, m341a, j, a2);
                }
                if (a2 == 1) {
                    i = m341a.getInt("on_up_count", 0) + 1;
                    putInt = m341a.edit().putInt("on_up_count", i);
                } else {
                    i = m341a.getInt("off_up_count", 0) + 1;
                    putInt = m341a.edit().putInt("off_up_count", i);
                }
                putInt.apply();
                a(context, j2, j, i, a2);
                cu.a("recordSendMsg complete");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void j(Context context, long j, boolean z) {
        int i;
        SharedPreferences.Editor putInt;
        synchronized (cx.class) {
            try {
                cu.a("recordReceiveMsg start");
                int a2 = a(z);
                SharedPreferences m341a = m341a(context);
                long j2 = m341a.getLong(com.umeng.analytics.pro.f.p, 0L);
                if (j2 <= 0) {
                    a(context, m341a, j, a2);
                }
                if (a2 == 1) {
                    i = m341a.getInt("on_down_count", 0) + 1;
                    putInt = m341a.edit().putInt("on_down_count", i);
                } else {
                    i = m341a.getInt("off_down_count", 0) + 1;
                    putInt = m341a.edit().putInt("off_down_count", i);
                }
                putInt.apply();
                a(context, j2, j, i, a2);
                cu.a("recordReceiveMsg complete");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void k(Context context, long j, boolean z) {
        int i;
        SharedPreferences.Editor putInt;
        synchronized (cx.class) {
            try {
                cu.a("recordPing start");
                int a2 = a(z);
                SharedPreferences m341a = m341a(context);
                long j2 = m341a.getLong(com.umeng.analytics.pro.f.p, 0L);
                if (j2 <= 0) {
                    a(context, m341a, j, a2);
                }
                if (a2 == 1) {
                    i = m341a.getInt("on_ping_count", 0) + 1;
                    putInt = m341a.edit().putInt("on_ping_count", i);
                } else {
                    i = m341a.getInt("off_ping_count", 0) + 1;
                    putInt = m341a.edit().putInt("off_ping_count", i);
                }
                putInt.apply();
                a(context, j2, j, i, a2);
                cu.a("recordPing complete");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void l(Context context, long j, boolean z) {
        int i;
        SharedPreferences.Editor putInt;
        synchronized (cx.class) {
            try {
                cu.a("recordPong start");
                int a2 = a(z);
                SharedPreferences m341a = m341a(context);
                long j2 = m341a.getLong(com.umeng.analytics.pro.f.p, 0L);
                if (j2 <= 0) {
                    a(context, m341a, j, a2);
                }
                if (a2 == 1) {
                    i = m341a.getInt("on_pong_count", 0) + 1;
                    putInt = m341a.edit().putInt("on_pong_count", i);
                } else {
                    i = m341a.getInt("off_pong_count", 0) + 1;
                    putInt = m341a.edit().putInt("off_pong_count", i);
                }
                putInt.apply();
                a(context, j2, j, i, a2);
                cu.a("recordPong complete");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static int a(boolean z) {
        return z ? 1 : 0;
    }

    public static void b(final Context context, final long j, final boolean z) {
        af.a(context).a(new Runnable() { // from class: com.xiaomi.push.cx.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    cx.j(context, j, z);
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("PowerStatsSP onReceiveMsg exception: " + e.getMessage());
                }
            }
        });
    }

    /* renamed from: a, reason: collision with other method in class */
    private static SharedPreferences m341a(Context context) {
        return context.getSharedPreferences("sp_power_stats", 0);
    }

    /* renamed from: a, reason: collision with other method in class */
    private static cv m342a(Context context) {
        SharedPreferences m341a = m341a(context);
        cv cvVar = new cv();
        cvVar.a(m341a.getInt("off_up_count", 0));
        cvVar.b(m341a.getInt("off_down_count", 0));
        cvVar.c(m341a.getInt("off_ping_count", 0));
        cvVar.d(m341a.getInt("off_pong_count", 0));
        cvVar.a(m341a.getLong("off_duration", 0L));
        cvVar.e(m341a.getInt("on_up_count", 0));
        cvVar.f(m341a.getInt("on_down_count", 0));
        cvVar.g(m341a.getInt("on_ping_count", 0));
        cvVar.h(m341a.getInt("on_pong_count", 0));
        cvVar.b(m341a.getLong("on_duration", 0L));
        cvVar.c(m341a.getLong(com.umeng.analytics.pro.f.p, 0L));
        cvVar.d(m341a.getLong(com.umeng.analytics.pro.f.q, 0L));
        cvVar.i(m341a.getInt("xmsf_vc", 0));
        cvVar.j(m341a.getInt("android_vc", 0));
        return cvVar;
    }

    private static void a(Context context, long j, int i) {
        cu.a("upload");
        new cw().a(context, m342a(context));
        b(context, j, i);
    }

    private static void a(Context context, long j, long j2, int i, int i2) {
        if (j > 0) {
            if (m343a(context) || i >= 1073741823 || j2 - j >= 86400000) {
                m341a(context).edit().putLong(com.umeng.analytics.pro.f.q, j2).apply();
                a(context, j2, i2);
            }
        }
    }

    public static void a(final Context context, final long j, final boolean z) {
        af.a(context).a(new Runnable() { // from class: com.xiaomi.push.cx.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    cx.i(context, j, z);
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("PowerStatsSP onSendMsg exception: " + e.getMessage());
                }
            }
        });
    }

    private static void a(Context context, SharedPreferences sharedPreferences, long j, int i) {
        cu.a("recordInit");
        sharedPreferences.edit().putLong(com.umeng.analytics.pro.f.p, j).putInt("current_screen_state", i).putLong("current_screen_state_start_time", j).putInt("xmsf_vc", a(context)).putInt("android_vc", Build.VERSION.SDK_INT).apply();
    }

    /* renamed from: a, reason: collision with other method in class */
    private static boolean m343a(Context context) {
        boolean z = false;
        if (f262a) {
            f262a = false;
            SharedPreferences m341a = m341a(context);
            int i = m341a.getInt("xmsf_vc", 0);
            int i2 = m341a.getInt("android_vc", 0);
            if (i != 0 && i2 != 0 && (i != a(context) || i2 != Build.VERSION.SDK_INT)) {
                z = true;
            }
        }
        cu.a("isVcChanged = ".concat(String.valueOf(z)));
        return z;
    }
}
