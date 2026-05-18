package com.opos.acs.st.utils;

import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private static volatile j f7197a;
    private final ConcurrentHashMap<Integer, c> c = new ConcurrentHashMap<>();
    private final b b = new a();

    public static class a implements b {

        /* renamed from: a, reason: collision with root package name */
        private final long[] f7198a;

        private a() {
            this.f7198a = new long[]{com.igexin.push.config.c.l, 900000, 3600000, 10800000, 36000000};
        }

        @Override // com.opos.acs.st.utils.j.b
        public long a(int i) {
            int i2 = i - 1;
            long[] jArr = this.f7198a;
            if (i2 >= jArr.length) {
                i2 = jArr.length - 1;
            } else if (i2 < 0) {
                i2 = 0;
            }
            return jArr[i2];
        }
    }

    public interface b {
        long a(int i);
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private final AtomicInteger f7199a = new AtomicInteger(0);
        private long b = System.currentTimeMillis();

        public int a() {
            return this.f7199a.get();
        }

        public void b() {
            this.f7199a.incrementAndGet();
            this.b = System.currentTimeMillis();
        }

        public long c() {
            return this.b;
        }

        public String toString() {
            return "RetryValue{mFailTimes=" + this.f7199a + ", mLastReportTime=" + this.b + '}';
        }
    }

    private j() {
    }

    public static j a() {
        if (f7197a == null) {
            synchronized (j.class) {
                try {
                    if (f7197a == null) {
                        f7197a = new j();
                    }
                } finally {
                }
            }
        }
        return f7197a;
    }

    public void b(String str, String str2) {
        com.opos.cmn.an.f.a.b("TimerRetryManager", "removeRetry,value=" + this.c.remove(Integer.valueOf(Objects.hash(str, str2))) + ",dataType=" + str + ",url" + str2);
    }

    public boolean c(String str, String str2) {
        return this.c.get(Integer.valueOf(Objects.hash(str, str2))) != null;
    }

    public boolean d(String str, String str2) {
        c cVar = this.c.get(Integer.valueOf(Objects.hash(str, str2)));
        if (cVar == null) {
            return false;
        }
        int a2 = cVar.a();
        long c2 = cVar.c();
        long a3 = this.b.a(a2);
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = currentTimeMillis - c2 < a3;
        com.opos.cmn.an.f.a.a("TimerRetryManager", "needLimitRetry=" + z + ",dataType=" + str + ",url=" + str2 + ",nextPeriod=" + a3 + ",lastReportTime=" + c2 + ",curTime=" + currentTimeMillis);
        return z;
    }

    public void a(String str, String str2) {
        int hash = Objects.hash(str, str2);
        c cVar = this.c.get(Integer.valueOf(hash));
        if (cVar == null) {
            cVar = new c();
            this.c.put(Integer.valueOf(hash), cVar);
        }
        cVar.b();
        com.opos.cmn.an.f.a.a("TimerRetryManager", "addRetry,value=" + cVar + ",size=" + this.c.size() + ",dataType=" + str + ",url" + str2);
    }

    public boolean a(String str) {
        try {
            int intValue = Integer.valueOf(str).intValue();
            return intValue == 403 || intValue == 408 || intValue == 413 || intValue == 429 || intValue == 500 || intValue == 502 || intValue == 503 || intValue == 504;
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.d("TimerRetryManager", "isRetryCode error", th);
            return false;
        }
    }
}
