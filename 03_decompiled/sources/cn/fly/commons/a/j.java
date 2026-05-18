package cn.fly.commons.a;

import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class j extends c {
    private static cn.fly.commons.l b;

    public j() {
        super("p", 0L, null, 0L, 0L);
        a(0);
    }

    private synchronized boolean m() {
        if (b != null) {
            return false;
        }
        b = new cn.fly.commons.l() { // from class: cn.fly.commons.a.j.1
            @Override // cn.fly.commons.l
            public void a(boolean z, boolean z2, long j) {
                if (z) {
                    j.this.a(Long.valueOf(System.currentTimeMillis()));
                    d.a().a(j.this, 0L, 0);
                }
            }
        };
        cn.fly.commons.m.a().a(b);
        return true;
    }

    @Override // cn.fly.commons.a.c
    public void a() {
        if (i()) {
            return;
        }
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(cn.fly.commons.o.a("004iNec;jf"), "PVMT");
        hashMap.put(cn.fly.commons.o.a("008RdcFdifi'didfAf"), this.f1142a);
        if (!cn.fly.commons.k.a().f1272a.get()) {
            hashMap.putAll(cn.fly.commons.k.a().c());
            cn.fly.commons.k.a().f1272a.compareAndSet(false, true);
        }
        cn.fly.commons.d.a().a(System.currentTimeMillis(), hashMap);
    }

    @Override // cn.fly.commons.a.c
    public void d() {
        m();
    }
}
