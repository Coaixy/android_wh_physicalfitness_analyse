package com.byazt.t;

import com.byazt.t.dm;
import com.byazt.t.re;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

@com.byazt.od.st(st = {0, 1, 71, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements mi {
    public static final AtomicLong sl = new AtomicLong();
    public volatile String dm;
    public com.byazt.i.st eb;
    public final com.byazt.f.l ix;
    public volatile dm lg;
    public volatile String mi;
    public volatile List<re.ix> re;
    public volatile com.byazt.v.st st;
    public final AtomicInteger l = new AtomicInteger();
    public final AtomicLong k = new AtomicLong();
    public volatile boolean m = false;
    public final long v = sl.incrementAndGet();
    public final AtomicInteger t = new AtomicInteger(0);
    public int ax = -1;

    public st(com.byazt.v.st stVar, com.byazt.f.l lVar) {
        this.st = stVar;
        this.ix = lVar;
    }

    public int eb() {
        return this.st instanceof com.byazt.v.ix ? 1 : 0;
    }

    public boolean ix() {
        return this.t.get() == 1;
    }

    public void k() throws com.byazt.l.st {
        if (ix()) {
            throw new com.byazt.l.st();
        }
    }

    public void l() {
        this.t.compareAndSet(0, 2);
    }

    public boolean re() {
        return eb() == 1;
    }

    public void st() {
        this.t.compareAndSet(0, 1);
    }

    public com.byazt.y.st st(dm.st stVar, int i, int i2, String str) throws IOException {
        com.byazt.y.ix ix = com.byazt.y.l.st().ix();
        com.byazt.y.eb ebVar = new com.byazt.y.eb();
        HashMap hashMap = new HashMap();
        ebVar.ix = stVar.st;
        ebVar.st = 0;
        if ("HEAD".equalsIgnoreCase(str)) {
            ebVar.st = 4;
        }
        List<re.ix> list = this.re;
        if (list != null && !list.isEmpty()) {
            for (re.ix ixVar : list) {
                if (!"Range".equalsIgnoreCase(ixVar.st) && !"Connection".equalsIgnoreCase(ixVar.st) && !"Proxy-Connection".equalsIgnoreCase(ixVar.st) && !"Host".equalsIgnoreCase(ixVar.st)) {
                    hashMap.put(ixVar.st, ixVar.ix);
                }
            }
        }
        String st = com.byazt.s.st.st(i, i2);
        if (st != null) {
            hashMap.put("Range", st);
        }
        if (k.dm) {
            hashMap.put("Cache-Control", "no-cache");
        }
        ebVar.eb = hashMap;
        if (this.m) {
            this.m = false;
            return null;
        }
        return ix.st(ebVar);
    }

    public void st(int i, int i2) {
        if (i <= 0 || i2 < 0) {
            return;
        }
        int i3 = k.lg;
        int eb = eb();
        if (i3 == 1 || (i3 == 2 && eb == 1)) {
            int i4 = (int) ((i2 / i) * 100.0f);
            if (i4 > 100) {
                i4 = 100;
            }
            synchronized (this) {
                try {
                    if (i4 <= this.ax) {
                        return;
                    }
                    this.ax = i4;
                    com.byazt.s.st.st(new Runnable() { // from class: com.byazt.t.st.1
                        @Override // java.lang.Runnable
                        public void run() {
                            st stVar = st.this;
                            if (stVar.eb != null) {
                                dm dmVar = stVar.lg;
                                int unused = st.this.ax;
                            }
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
