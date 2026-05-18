package com.byazt.yd;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.hv.x;
import com.byazt.iv.g;
import com.byazt.iv.uh;
import com.byazt.mr.e;
import com.byazt.nf.m;
import com.byazt.tmb.ds;
import com.byazt.tmb.ez;
import com.byazt.tmb.mp;
import com.byazt.tmb.n;
import com.byazt.tmb.rt;
import com.byazt.tmb.zw;
import com.byazt.xo.lg;
import com.byazt.xo.mi;
import com.byazt.xo.re;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 744, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st {
    public eb re;
    public long st = 0;
    public long ix = 0;
    public AtomicBoolean l = new AtomicBoolean(false);
    public AtomicBoolean k = new AtomicBoolean(false);
    public AtomicBoolean eb = new AtomicBoolean(false);

    /* renamed from: com.byazt.yd.st$st, reason: collision with other inner class name */
    public interface InterfaceC0316st {
        void st();

        void st(re reVar);
    }

    public static st st() {
        return (com.byazt.eb.eb.st().v() & 16) == 16 ? new l() : new k();
    }

    public abstract void ix();

    public void ix(com.byazt.cy.ix ixVar, rt rtVar) {
        if (jf.ix().ix(uh.ix(ixVar)) && ixVar != null && TextUtils.isEmpty(ixVar.jf())) {
            com.byazt.uk.st.st("lqmt", "preLoadSplashAd... ");
            rt rtVar2 = rtVar == null ? new rt() : rtVar.st();
            rtVar2.mi = System.currentTimeMillis();
            rtVar2.t = dm.iy().sp();
            st(ixVar, rtVar2);
        }
    }

    public abstract void l();

    public abstract void st(ds dsVar, com.byazt.cy.ix ixVar, boolean z);

    public abstract void st(mi miVar, String str, InterfaceC0316st interfaceC0316st, eb ebVar);

    public abstract void st(com.byazt.zk.k<lg, mi> kVar, zw zwVar, com.byazt.cy.ix ixVar, boolean z);

    public abstract void st(String str, zw zwVar);

    public abstract void st(String str, String str2, boolean z, boolean z2, Object obj);

    public void st(re reVar, com.byazt.cy.ix ixVar, boolean z, int i) {
        if (st(i) && com.byazt.be.eb.st(reVar.ix()) && !this.l.get()) {
            this.l.set(true);
            com.byazt.uk.st.st("Splash_FullLink", "cacheRealTimeAdWhenTimeout start");
            st(new ds(reVar.k(), reVar.ix(), null), ixVar, false);
            if (z) {
                st(reVar.k(), reVar.ix(), ixVar);
            }
            com.byazt.uk.st.st("Splash_FullLink", "cacheRealTimeAdWhenTimeout end");
        }
    }

    public static boolean st(int i) {
        int v = com.byazt.eb.eb.st().v();
        return i == 2 ? (v & 2) == 2 : (i == 3 || i == 1) && (v & 32) == 32;
    }

    public void st(final com.byazt.cy.ix ixVar, rt rtVar) {
        if (this.l.get()) {
            com.byazt.uk.st.st("lqmt", "已经存储了一个实时广告");
            return;
        }
        if (this.k.getAndSet(true)) {
            com.byazt.uk.st.st("lqmt", "已在预加载开屏广告....不再发出");
            return;
        }
        if (jf.ix().m(ixVar.k()) && rtVar != null) {
            rtVar.re = 2;
        }
        jf.st().st(ixVar, rtVar, 4, new x.ix() { // from class: com.byazt.yd.st.1
            @Override // com.byazt.hv.x.ix
            public void st(int i, String str, com.byazt.tmb.ix ixVar2) {
                st.this.k.set(false);
                ixVar2.st(i);
                com.byazt.tmb.ix.st(ixVar2);
            }

            @Override // com.byazt.hv.x.ix
            public void st(com.byazt.tmb.st stVar, com.byazt.tmb.ix ixVar2) {
                if (com.byazt.fq.dm.ix(stVar)) {
                    zw zwVar = stVar.ix().get(0);
                    if (zwVar.zc()) {
                        AtomicBoolean atomicBoolean = st.this.l;
                        if ((atomicBoolean == null || !atomicBoolean.get()) && com.byazt.be.eb.st(zwVar)) {
                            st.this.st(new ds(stVar, zwVar, null), ixVar, false);
                            st.this.st(stVar, zwVar, ixVar);
                            return;
                        }
                        return;
                    }
                    ixVar2.st(-4);
                    com.byazt.tmb.ix.st(ixVar2);
                    return;
                }
                st.this.k.set(false);
            }
        });
    }

    public void st(final com.byazt.tmb.st stVar, final zw zwVar, com.byazt.cy.ix ixVar) {
        if (zwVar.r() == null || zwVar.r().size() <= 0) {
            return;
        }
        mp mpVar = zwVar.r().get(0);
        String st = mpVar.st();
        int ix = mpVar.ix();
        int l = mpVar.l();
        this.st = System.currentTimeMillis();
        this.ix = SystemClock.elapsedRealtime();
        n l2 = com.byazt.xn.eb.st().l().l();
        if (l2 != null) {
            l2.st(false);
        }
        final boolean z = ez.ek(zwVar) != null;
        g.st(new com.byazt.yi.ix(st, mpVar.mi()), ix, l, new g.st() { // from class: com.byazt.yd.st.2
            @Override // com.byazt.iv.g.st
            public void st(com.byazt.tp.ix ixVar2, e eVar) {
                com.byazt.fq.dm.st(stVar);
                if (!z) {
                    com.byazt.zc.k.st(zwVar, "splash_ad", System.currentTimeMillis() - st.this.st);
                }
                st stVar2 = st.this;
                stVar2.st = 0L;
                if (z) {
                    com.byazt.fq.dm.st(stVar2.ix, false, true, zwVar, 0L, "preLoadImageSuccess");
                }
                st.this.k.set(false);
            }

            @Override // com.byazt.iv.g.st
            public void st() {
                com.byazt.fq.dm.st(stVar);
                if (z) {
                    com.byazt.fq.dm.st(st.this.ix, false, false, zwVar, -7L, "preLoadImageFailed");
                }
                st.this.k.set(false);
            }
        }, m.eb(), 4, null, false);
    }
}
