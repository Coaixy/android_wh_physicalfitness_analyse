package com.xiaomi.push;

import android.os.SystemClock;
import com.xiaomi.push.en;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.am;
import java.util.Hashtable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class eq {

    /* renamed from: a, reason: collision with root package name */
    private static final int f12184a = ej.PING_RTT.a();

    /* renamed from: a, reason: collision with other field name */
    private static long f432a = 0;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        static Hashtable<Integer, Long> f12185a = new Hashtable<>();
    }

    public static void a() {
        if (f432a == 0 || SystemClock.elapsedRealtime() - f432a > com.heytap.mcssdk.constant.a.n) {
            f432a = SystemClock.elapsedRealtime();
            a(0, f12184a);
        }
    }

    public static void b() {
        a(0, f12184a, null, -1);
    }

    public static void a(int i) {
        ek m467a = ep.m465a().m467a();
        m467a.a(ej.CHANNEL_STATS_COUNTER.a());
        m467a.c(i);
        ep.m465a().a(m467a);
    }

    public static void b(String str, Exception exc) {
        try {
            en.a d = en.d(exc);
            ek m467a = ep.m465a().m467a();
            m467a.a(d.f12179a.a());
            m467a.c(d.f421a);
            m467a.b(str);
            if (ep.a() != null && ep.a().f424a != null) {
                m467a.c(av.b(ep.a().f424a) ? 1 : 0);
            }
            ep.m465a().a(m467a);
        } catch (NullPointerException unused) {
        }
    }

    public static synchronized void a(int i, int i2) {
        synchronized (eq.class) {
            if (i2 >= 16777215) {
                com.xiaomi.channel.commonutils.logger.b.d("stats key should less than 16777215");
            } else {
                a.f12185a.put(Integer.valueOf((i << 24) | i2), Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    public static void a(int i, int i2, int i3, String str, int i4) {
        ek m467a = ep.m465a().m467a();
        m467a.a((byte) i);
        m467a.a(i2);
        m467a.b(i3);
        m467a.b(str);
        m467a.c(i4);
        ep.m465a().a(m467a);
    }

    public static synchronized void a(int i, int i2, String str, int i3) {
        synchronized (eq.class) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                int i4 = (i << 24) | i2;
                if (!a.f12185a.containsKey(Integer.valueOf(i4))) {
                    com.xiaomi.channel.commonutils.logger.b.d("stats key not found");
                    return;
                }
                ek m467a = ep.m465a().m467a();
                m467a.a(i2);
                m467a.b((int) (currentTimeMillis - a.f12185a.get(Integer.valueOf(i4)).longValue()));
                m467a.b(str);
                if (i3 >= 0) {
                    m467a.c(i3);
                }
                ep.m465a().a(m467a);
                a.f12185a.remove(Integer.valueOf(i2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(XMPushService xMPushService, am.b bVar) {
        new em(xMPushService, bVar).a();
    }

    public static void a(String str, int i, Exception exc) {
        ek m467a = ep.m465a().m467a();
        if (ep.a() != null && ep.a().f424a != null) {
            m467a.c(av.b(ep.a().f424a) ? 1 : 0);
        }
        if (i > 0) {
            m467a.a(ej.GSLB_REQUEST_SUCCESS.a());
            m467a.b(str);
            m467a.b(i);
            ep.m465a().a(m467a);
            return;
        }
        try {
            en.a a2 = en.a(exc);
            m467a.a(a2.f12179a.a());
            m467a.c(a2.f421a);
            m467a.b(str);
            ep.m465a().a(m467a);
        } catch (NullPointerException unused) {
        }
    }

    public static void a(String str, Exception exc) {
        try {
            en.a b = en.b(exc);
            ek m467a = ep.m465a().m467a();
            m467a.a(b.f12179a.a());
            m467a.c(b.f421a);
            m467a.b(str);
            if (ep.a() != null && ep.a().f424a != null) {
                m467a.c(av.b(ep.a().f424a) ? 1 : 0);
            }
            ep.m465a().a(m467a);
        } catch (NullPointerException unused) {
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static byte[] m471a() {
        el m468a = ep.m465a().m468a();
        if (m468a != null) {
            return hq.a(m468a);
        }
        return null;
    }
}
