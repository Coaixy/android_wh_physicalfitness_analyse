package com.byazt.ra;

import android.os.Handler;
import com.byazt.ra.st;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 101, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public long dm;
    public final Runnable eb;
    public final List<com.byazt.bru.k> ix;
    public final Runnable k;
    public final Handler l;
    public long lg;
    public long m;
    public final AtomicBoolean mi;
    public final AtomicBoolean re;
    public final List<com.byazt.bru.k> st;
    public long v;

    @com.byazt.od.st(st = {0, 1, 101, 230})
    /* renamed from: com.byazt.ra.st$st, reason: collision with other inner class name */
    public static class C0264st {
        public static final st st = new st();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        st(true);
    }

    private void l(com.byazt.bru.k kVar) {
        long iy = com.byazt.cm.ix.ix().iy();
        HashMap hashMap = new HashMap();
        hashMap.put("config_use_type", Integer.valueOf(com.byazt.cm.ix.ix().dm()));
        hashMap.put("config_wait_duration", Long.valueOf(iy));
        if (iy == 0) {
            kVar.st(false, hashMap);
            return;
        }
        if (k(kVar)) {
            hashMap.put("is_wait_success", 2);
            kVar.st(false, hashMap);
            return;
        }
        if (!this.st.contains(kVar)) {
            if (this.lg == Long.MIN_VALUE) {
                this.lg = System.currentTimeMillis();
            }
            this.st.add(kVar);
        }
        if (this.re.compareAndSet(false, true)) {
            com.byazt.cm.ix.ix().iy();
            this.l.postDelayed(this.k, com.byazt.cm.ix.ix().iy());
        }
    }

    public static st st() {
        return C0264st.st;
    }

    public void ix(com.byazt.bru.k kVar) {
        long e = com.byazt.cm.ix.ix().e();
        HashMap hashMap = new HashMap();
        hashMap.put("config_use_type", Integer.valueOf(com.byazt.cm.ix.ix().dm()));
        hashMap.put("config_wait_duration", Long.valueOf(e));
        if (e == 0) {
            kVar.st(false, hashMap);
            return;
        }
        if (k(kVar)) {
            hashMap.put("is_wait_success", 2);
            kVar.st(false, hashMap);
            return;
        }
        if (!this.ix.contains(kVar)) {
            if (this.dm == Long.MIN_VALUE) {
                this.dm = System.currentTimeMillis();
            }
            this.ix.add(kVar);
        }
        if (this.mi.compareAndSet(false, true)) {
            com.byazt.cm.ix.ix().e();
            this.l.postDelayed(this.eb, com.byazt.cm.ix.ix().e());
        }
    }

    private st() {
        this.st = new CopyOnWriteArrayList();
        this.ix = new CopyOnWriteArrayList();
        this.l = com.byazt.hd.lg.l();
        this.k = new Runnable() { // from class: st1
            @Override // java.lang.Runnable
            public final void run() {
                st.this.k();
            }
        };
        this.eb = new Runnable() { // from class: tt1
            @Override // java.lang.Runnable
            public final void run() {
                st.this.ix();
            }
        };
        this.re = new AtomicBoolean(false);
        this.mi = new AtomicBoolean(false);
        this.dm = Long.MIN_VALUE;
        this.lg = Long.MIN_VALUE;
        this.m = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
    }

    private boolean k(com.byazt.bru.k kVar) {
        com.byazt.np.ix st = st(kVar.ix(), kVar.st(), 100);
        if (st == null || System.currentTimeMillis() - st.st() >= com.byazt.cm.ix.ix().ek()) {
            return !com.byazt.dg.st.st().st(kVar.ix(), kVar.st(), com.byazt.fcy.k.st(kVar.ix()));
        }
        com.byazt.cm.ix.ix().ek();
        return true;
    }

    public void st(com.byazt.bru.k kVar) {
        if (kVar == null) {
            return;
        }
        if (kVar.st() == 3) {
            ix(kVar);
        } else {
            l(kVar);
        }
    }

    public void st(boolean z) {
        synchronized (this.st) {
            try {
                if (this.st.isEmpty()) {
                    this.re.set(false);
                    return;
                }
                ArrayList<com.byazt.bru.k> arrayList = new ArrayList(this.st);
                this.st.clear();
                long iy = com.byazt.cm.ix.ix().iy();
                HashMap hashMap = new HashMap();
                hashMap.put("config_use_type", Integer.valueOf(com.byazt.cm.ix.ix().dm()));
                hashMap.put("config_wait_duration", Long.valueOf(iy));
                for (com.byazt.bru.k kVar : arrayList) {
                    if (z) {
                        com.byazt.np.ix st = st(kVar.ix(), kVar.st(), 100);
                        hashMap.put("is_wait_success", 0);
                        kVar.st(st == null, hashMap);
                    } else {
                        if (this.v == Long.MIN_VALUE) {
                            this.v = System.currentTimeMillis() - this.lg;
                        }
                        hashMap.put("real_wait_duration", Long.valueOf(this.v));
                        hashMap.put("is_wait_success", 1);
                        kVar.st(false, hashMap);
                    }
                }
                this.l.removeCallbacks(this.k);
                this.re.set(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void ix() {
        synchronized (this.ix) {
            try {
                if (this.ix.isEmpty()) {
                    this.mi.set(false);
                    return;
                }
                ArrayList arrayList = new ArrayList(this.ix);
                this.ix.clear();
                long e = com.byazt.cm.ix.ix().e();
                HashMap hashMap = new HashMap();
                hashMap.put("config_use_type", Integer.valueOf(com.byazt.cm.ix.ix().dm()));
                hashMap.put("config_wait_duration", Long.valueOf(e));
                hashMap.put("is_wait_success", 1);
                if (this.m == Long.MIN_VALUE) {
                    this.m = System.currentTimeMillis() - this.dm;
                }
                hashMap.put("real_wait_duration", Long.valueOf(this.m));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((com.byazt.bru.k) it.next()).st(false, hashMap);
                }
                this.l.removeCallbacks(this.eb);
                this.mi.set(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l() {
        ix();
        st(false);
    }

    private com.byazt.np.ix st(String str, int i, int i2) {
        com.byazt.np.ix st = com.byazt.cm.ix.ix().st(str, i, i2);
        return (st == null && i == 8) ? com.byazt.cm.ix.ix().st(str, 10, i2) : st;
    }
}
