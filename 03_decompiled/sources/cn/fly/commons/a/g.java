package cn.fly.commons.a;

import cn.fly.commons.ae;
import cn.fly.tools.FlyLog;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class g extends c {
    private static volatile cn.fly.commons.l b;
    private static final String c = cn.fly.commons.o.a("014Oeh9f ecdhCdci_didd8f?dhEg9dkej");

    public g() {
        super(cn.fly.commons.o.a("002Lffdi"), 0L, cn.fly.commons.o.a("005 ffdiejJdj"), 30L, 0L);
    }

    private void m() {
        try {
            HashMap hashMap = (HashMap) ae.b().c(c, null);
            if (hashMap == null || hashMap.isEmpty()) {
                return;
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                long longValue = ((Long) entry.getKey()).longValue();
                Long l = (Long) entry.getValue();
                long longValue2 = l.longValue() - longValue;
                if (longValue2 > 0) {
                    HashMap<String, Object> hashMap2 = new HashMap<>();
                    hashMap2.put(cn.fly.commons.o.a("005Udg)eiUdi2g"), l);
                    hashMap2.put(cn.fly.commons.o.a("008!djdgQei?didfFfDfi"), Long.valueOf(longValue2));
                    a("BKIOMT", hashMap2);
                }
            }
            ae.b().b(c);
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
        }
    }

    private void n() {
        if (b == null) {
            synchronized (g.class) {
                try {
                    if (b == null) {
                        b = new cn.fly.commons.l() { // from class: cn.fly.commons.a.g.1
                            private volatile long b = 0;

                            @Override // cn.fly.commons.l
                            public void a(boolean z, boolean z2, long j) {
                                if (z2) {
                                    this.b = System.currentTimeMillis();
                                    g.this.a(new Long[]{0L, Long.valueOf(this.b), Long.valueOf(this.b)});
                                    d.a().b(g.this, 0L, 1);
                                }
                                if (!z) {
                                    if (j > 0) {
                                        g.this.a(new Long[]{2L, Long.valueOf(this.b), Long.valueOf(System.currentTimeMillis())});
                                        d.a().b(g.this, 0L, 1);
                                        return;
                                    }
                                    return;
                                }
                                if (z2) {
                                    return;
                                }
                                this.b = System.currentTimeMillis();
                                g.this.a(new Long[]{1L, Long.valueOf(this.b), Long.valueOf(this.b)});
                                d.a().b(g.this, 0L, 0);
                            }
                        };
                        cn.fly.commons.m.a().a(b);
                    }
                } finally {
                }
            }
        }
    }

    @Override // cn.fly.commons.a.c
    public void a() {
        if (i()) {
            return;
        }
        Long[] lArr = (Long[]) this.f1142a;
        long longValue = lArr[0].longValue();
        long longValue2 = lArr[1].longValue();
        long longValue3 = (longValue != 3 || lArr.length >= 3) ? lArr[2].longValue() : System.currentTimeMillis();
        if (longValue == 0) {
            m();
            a(longValue2, longValue3);
            a(longValue2);
        } else if (longValue != 1 && longValue != 3) {
            if (longValue == 2) {
                a(longValue2, longValue3);
            }
        } else {
            if (longValue == 1) {
                m();
            }
            a(longValue2, longValue3);
            a(longValue2);
        }
    }

    @Override // cn.fly.commons.a.c
    public void d() {
        n();
    }

    private void a(long j) {
        if (cn.fly.commons.m.a().b()) {
            return;
        }
        a(new Long[]{3L, Long.valueOf(j)});
        d.a().b(this, b(), 0);
    }

    private void a(long j, long j2) {
        try {
            ae b2 = ae.b();
            String str = c;
            HashMap hashMap = (HashMap) b2.c(str, null);
            if (hashMap == null) {
                hashMap = new HashMap();
            }
            hashMap.put(Long.valueOf(j), Long.valueOf(j2));
            ae.b().b(str, hashMap);
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
        }
    }
}
