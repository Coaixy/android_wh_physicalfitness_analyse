package com.byazt.fq;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.hd.ab;
import com.byazt.hd.ax;
import com.byazt.hv.AdSdkInitializerHolder;
import com.byazt.hv.jf;
import com.byazt.hv.q;
import com.byazt.hv.wy;
import com.byazt.id.v;
import com.byazt.iv.uh;
import com.byazt.tmb.a;
import com.byazt.tmb.ds;
import com.byazt.tmb.n;
import com.byazt.tmb.rt;
import com.byazt.tmb.zw;
import com.byazt.wg.l;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, 268, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re extends com.byazt.lq.l implements ab.st {
    public static boolean l = true;
    public long ax;
    public n c;
    public Context dm;
    public n dw;
    public long e;
    public com.byazt.cy.ix eb;
    public long ek;
    public long f;
    public com.byazt.xo.re g;
    public com.byazt.xo.k gi;
    public com.byazt.zk.eb gu;
    public com.byazt.uj.ix i;
    public long iy;
    public com.byazt.xo.dm jf;
    public final ab lg;
    public int m;
    public com.byazt.xo.lg p;
    public com.byazt.xo.re q;
    public com.byazt.xo.k qj;
    public rt re;
    public com.byazt.xo.mi rt;
    public com.byazt.yd.st sl;
    public st t;
    public int v;
    public com.byazt.xo.lg x;
    public int k = 2;
    public com.byazt.ym.st mi = null;
    public final AtomicBoolean z = new AtomicBoolean(false);
    public final AtomicBoolean ab = new AtomicBoolean(false);
    public final AtomicBoolean wy = new AtomicBoolean(false);
    public final AtomicBoolean mp = new AtomicBoolean(false);
    public final AtomicBoolean y = new AtomicBoolean(false);
    public final AtomicBoolean vr = new AtomicBoolean(false);
    public final AtomicInteger ut = new AtomicInteger(0);
    public final AtomicBoolean by = new AtomicBoolean(false);
    public final AtomicBoolean j = new AtomicBoolean(false);
    public final AtomicBoolean yq = new AtomicBoolean(false);
    public final AtomicBoolean uh = new AtomicBoolean(false);
    public final AtomicInteger tp = new AtomicInteger(0);
    public boolean zw = false;
    public final ix oj = new ix();

    @com.byazt.od.st(st = {0, 1, 268, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public class st {
        public final AtomicBoolean ix = new AtomicBoolean(false);

        public st() {
        }

        private void k(final com.byazt.xo.mi miVar) {
            if (miVar == null) {
                return;
            }
            com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.fq.re.st.1
                @Override // java.lang.Runnable
                public void run() {
                    if (re.this.mi != null) {
                        re.this.mi.st(miVar.lg(), new com.byazt.th.l(miVar.k(), miVar.eb()));
                        com.byazt.uk.st.st("Splash_FullLink", "onSplashRenderFail回调 true " + miVar.k());
                    }
                }
            });
            re.this.re();
        }

        public void ix(final com.byazt.xo.mi miVar) {
            if (miVar == null) {
                return;
            }
            re.this.sl();
            if (this.ix.get()) {
                return;
            }
            this.ix.set(true);
            re.this.st(false);
            com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.fq.re.st.3
                @Override // java.lang.Runnable
                public void run() {
                    if (re.this.mi != null) {
                        if (re.this.ut.get() > 0) {
                            re.this.mi.st(null, new com.byazt.th.l(1, "load splash material fail"));
                            return;
                        }
                        com.byazt.th.l lVar = new com.byazt.th.l(miVar.k(), miVar.eb());
                        re.this.st((String) null, false, lVar);
                        re.this.mi.st(lVar);
                    }
                }
            });
            re.this.re();
            com.byazt.uk.st.k("Splash_FullLink", "onSplashLoadFail 素材加载加载失败 code: " + miVar.k());
            mi.st(miVar.dm(), re.this.ix(miVar.dm()), re.this.eb, miVar);
        }

        public void l(com.byazt.xo.mi miVar) {
            re.this.sl();
            if (this.ix.get()) {
                return;
            }
            this.ix.set(true);
            mi.st(miVar.dm(), re.this.ix(miVar.dm()), re.this.eb, miVar);
            k(miVar);
            ax.k("SplashLoadManager", "渲染失败 code " + miVar.k() + " msg " + miVar.eb());
        }

        public void st(final com.byazt.xo.mi miVar) {
            if (miVar == null) {
                return;
            }
            re.this.sl();
            if (!this.ix.get() && re.this.ut.get() <= 0) {
                this.ix.set(true);
                re.this.st(false);
                com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.fq.re.st.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (re.this.mi != null) {
                            if (miVar.k() == 22) {
                                miVar.ix(1);
                            }
                            com.byazt.th.l lVar = new com.byazt.th.l(miVar.k(), miVar.eb());
                            re.this.st((String) null, false, lVar);
                            re.this.mi.st(lVar);
                            com.byazt.uk.st.st("Splash_FullLink", "onSplashLoadFail 回调");
                        }
                    }
                });
                st(false, true, (Object) null);
                re.this.re();
                com.byazt.uk.st.st("Splash_FullLink", "onLoadSplashAdFail回调 广告获取失败");
                mi.st(miVar.dm(), re.this.ix(miVar.dm()), re.this.eb, miVar);
            }
        }

        public boolean l() {
            return this.ix.get();
        }

        public void ix() {
            if (this.ix.get()) {
                return;
            }
            com.byazt.uk.st.st("Splash_FullLink", "触发 buffer_time超时 开始给加载成功回调以及开始渲染");
            re.this.v();
        }

        public void st(com.byazt.xo.dm dmVar) {
            if (this.ix.get()) {
                return;
            }
            if (re.this.ut.get() == 0) {
                re.this.st(true);
            }
            if (dmVar != null) {
                n nVar = dmVar.v() ? re.this.dw : re.this.c;
                if (nVar != null) {
                    nVar.re(dmVar.st());
                    nVar.f(dmVar.ax());
                    nVar.jf(System.currentTimeMillis() - nVar.x());
                }
                st(re.this.mi, nVar, dmVar.ix(), dmVar.sl(), dmVar.v(), dmVar.ek());
            }
        }

        private void st(com.byazt.ym.st stVar, n nVar, zw zwVar, com.byazt.uj.ix ixVar, boolean z, boolean z2) {
            if (stVar == null || nVar == null || re.this.ut.get() > 0) {
                return;
            }
            if (re.this.st(zwVar)) {
                re reVar = re.this;
                mi.st(z ? reVar.dw : reVar.c, 2);
                re.this.sl();
            }
            re.this.yq.set(z);
            re.this.ut.set(1);
            long currentTimeMillis = System.currentTimeMillis();
            st(ixVar, 1);
            re.this.st(ixVar.ix(), true, (com.byazt.th.l) null);
            stVar.st(ixVar);
            re.this.ut.set(2);
            com.byazt.uk.st.st("Splash_FullLink", "onSplashLoadSuccess() 媒体处理完成");
            st(z, false, (Object) ixVar);
            nVar.iy(System.currentTimeMillis() - currentTimeMillis);
            if (z2) {
                mi.st(re.this.dm, nVar, zwVar, z, currentTimeMillis);
            }
        }

        public void st(final com.byazt.xo.lg lgVar) {
            re.this.sl();
            if (this.ix.get()) {
                return;
            }
            this.ix.set(true);
            boolean z = lgVar != null && lgVar.l();
            re.this.st(lgVar);
            re reVar = re.this;
            reVar.st(z, z ? reVar.dw : reVar.c);
            com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.fq.re.st.4
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.xo.lg lgVar2;
                    if (re.this.mi == null || (lgVar2 = lgVar) == null) {
                        return;
                    }
                    st.this.st(lgVar2.st(), 2);
                    re.this.mi.ix(lgVar.st());
                }
            });
        }

        public void st() {
            com.byazt.uk.st.st("Splash_FullLink", "onTimeOut start");
            re.this.z.set(true);
            if (this.ix.get()) {
                return;
            }
            this.ix.set(true);
            if (re.this.ut.get() == 0) {
                re.this.st(false);
            }
            if (re.this.gu != null) {
                re.this.gu.st();
            }
            com.byazt.uk.st.st("Splash_FullLink", "开屏超时");
            if (re.this.mi != null) {
                if (re.this.ut.get() > 0) {
                    re.this.mi.st(null, new com.byazt.th.l(3, "load success but render fail"));
                } else {
                    com.byazt.th.l lVar = new com.byazt.th.l(23, "load splash time out");
                    re.this.st((String) null, false, lVar);
                    re.this.mi.st(lVar);
                }
                re.this.re();
            }
            boolean z = re.this.zw;
            re reVar = re.this;
            mi.st(z, reVar.ix(reVar.zw), re.this.eb, new com.byazt.xo.mi(23, "load splash time out", re.this.zw));
            boolean z2 = re.this.zw;
            re reVar2 = re.this;
            mi.st(z2, reVar2.ix(reVar2.zw), re.this.eb);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void st(com.byazt.uj.ix ixVar, int i) {
            if (ixVar instanceof com.byazt.wb.st) {
                ((com.byazt.wb.st) ixVar).st(i);
            }
        }

        private void st(boolean z, boolean z2, Object obj) {
            zw ix = re.this.ix(true);
            if (re.this.sl == null || ix == null) {
                return;
            }
            String kr2 = ix.kr();
            re.this.sl.st(re.this.eb.k(), kr2, z, z2, obj);
        }
    }

    private re(Context context) {
        if (context != null) {
            this.dm = context.getApplicationContext();
        } else {
            this.dm = jf.getContext();
        }
        this.lg = new ab(Looper.getMainLooper(), this);
        this.t = new st();
        com.byazt.hv.dm.iy().m(false);
        ax();
    }

    private void ax() {
        this.c = new n();
        n nVar = new n();
        this.dw = nVar;
        mi.st(this.c, nVar);
        this.gi = new com.byazt.xo.k();
        this.qj = new com.byazt.xo.k();
    }

    private boolean e() {
        return (com.byazt.eb.eb.st().v() & 4) == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ek() {
        return this.k == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        com.byazt.uk.st.st("Splash_FullLink", "startCallBackWhenBufferTimeout ");
        this.t.st(this.jf);
        this.j.set(true);
        if (!this.mp.get() || this.by.get()) {
            return;
        }
        this.by.set(true);
        com.byazt.uk.st.st("Splash_FullLink", "素材加载和渲染并发 buffer_time超时 缓存素材加载成功，渲染成功开始给 onRenderSplashSuccess回调");
        this.t.st(this.x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sl() {
        ab abVar = this.lg;
        if (abVar != null) {
            abVar.removeMessages(4);
        }
        ab abVar2 = this.lg;
        if (abVar2 != null) {
            abVar2.removeMessages(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        if (com.byazt.zk.eb.st(this.eb, this.re)) {
            return;
        }
        this.sl.st(new ds(this.q.k(), this.q.ix(), null), this.eb, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        if (this.t == null) {
            return;
        }
        if (ix(ix(true), true)) {
            AtomicBoolean atomicBoolean = this.ab;
            if (atomicBoolean == null || !atomicBoolean.get()) {
                return;
            }
            sl();
            com.byazt.uk.st.st("Splash_FullLink", "buffer_time超时-并发 缓存素材加载成功，开始给加载成功回调");
            com.byazt.xo.dm dmVar = this.jf;
            if (dmVar != null) {
                dmVar.st(this.i);
            }
            eb.ix(new Runnable() { // from class: com.byazt.fq.re.11
                @Override // java.lang.Runnable
                public void run() {
                    final long currentTimeMillis = System.currentTimeMillis();
                    com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.fq.re.11.1
                        @Override // java.lang.Runnable
                        public void run() {
                            mi.k(re.this.dw, currentTimeMillis);
                            re.this.m();
                        }
                    });
                }
            });
            return;
        }
        AtomicBoolean atomicBoolean2 = this.ab;
        if (atomicBoolean2 == null || !atomicBoolean2.get()) {
            return;
        }
        com.byazt.uk.st.st("Splash_FullLink", "buffer_time超时-串行 缓存素材加载成功，开始给加载成功回调以及开始渲染");
        sl();
        com.byazt.zk.st ix = ix(this.g, this.jf, this.t);
        com.byazt.xo.dm dmVar2 = this.jf;
        if (dmVar2 != null) {
            dmVar2.st(ix.st());
        }
        eb.ix(new Runnable() { // from class: com.byazt.fq.re.12
            @Override // java.lang.Runnable
            public void run() {
                final long currentTimeMillis = System.currentTimeMillis();
                com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.fq.re.12.1
                    @Override // java.lang.Runnable
                    public void run() {
                        mi.k(re.this.dw, currentTimeMillis);
                        re.this.t.st(re.this.jf);
                    }
                });
            }
        });
        st(this.g, ix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dm() {
        int optInt;
        com.byazt.xo.re reVar = this.g;
        if (reVar != null && reVar.ix() != null && this.g.ix().xr() != null && (optInt = this.g.ix().xr().optInt("real_drop_cache_type", 0)) == 1) {
            com.byazt.uk.st.st("SplashLoadManager", "loadCacheWhenRealAdDrop - 缓存兜底返回配置 realDropCacheType： " + optInt);
            lg();
            return;
        }
        if (this.oj.st()) {
            com.byazt.uk.st.st("SplashLoadManager", "loadCacheWhenRealAdDrop - 计分模式下允许兜底缓存： ");
            lg();
        } else {
            st stVar = this.t;
            if (stVar != null) {
                stVar.st(this.rt);
            }
        }
    }

    private void lg() {
        ab abVar = this.lg;
        if (abVar != null) {
            abVar.removeMessages(4);
        }
        st stVar = this.t;
        if (stVar != null) {
            stVar.ix();
        }
    }

    private void mi() {
        com.byazt.yd.st stVar = this.sl;
        if (stVar != null) {
            stVar.ix(this.eb, this.re);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        int i;
        if (com.byazt.yd.st.st(this.k) && ((i = this.k) == 1 || i == 3)) {
            return;
        }
        mi();
    }

    private void eb() {
        this.z.set(false);
        this.ab.set(false);
        this.wy.set(false);
        this.mp.set(false);
        this.by.set(false);
        this.j.set(false);
        this.y.set(false);
        this.vr.set(false);
        this.yq.set(false);
        this.uh.set(false);
    }

    private void k() {
        this.ix = UUID.randomUUID().toString();
        com.byazt.yl.st stVar = (com.byazt.yl.st) com.byazt.wg.k.st(0);
        this.st = stVar;
        stVar.l(this.ix);
        this.st.st(this.ix, new com.byazt.fe.st());
    }

    private void mi(boolean z) {
        if (this.lg != null) {
            if (ek()) {
                if (z) {
                    return;
                } else {
                    this.lg.removeMessages(4);
                }
            }
            this.lg.removeMessages(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l(boolean z) {
        com.byazt.xo.re reVar;
        return (z || this.sl == null || (reVar = this.q) == null || reVar.k() == null || this.q.ix() == null || !com.byazt.be.eb.st(this.q.ix())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re(boolean z) {
        if (z) {
            this.qj.l(System.currentTimeMillis() - this.f);
        } else {
            this.gi.l(System.currentTimeMillis() - this.iy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public zw ix(boolean z) {
        if (z) {
            com.byazt.xo.re reVar = this.g;
            if (reVar == null) {
                return null;
            }
            return reVar.ix();
        }
        com.byazt.xo.re reVar2 = this.q;
        if (reVar2 == null) {
            return null;
        }
        return reVar2.ix();
    }

    private void ix(com.byazt.xo.dm dmVar, long j) {
        if (dmVar.v()) {
            if (this.vr.get()) {
                return;
            }
            this.qj.ix(j - this.e);
            this.dw.l(dmVar.re());
            this.dw.ix(dmVar.eb());
            return;
        }
        if (this.y.get()) {
            return;
        }
        this.gi.ix(j - this.ek);
        this.c.l(dmVar.re());
        this.c.ix(dmVar.eb());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k(boolean z) {
        return z && ek();
    }

    private int l(zw zwVar) {
        return Math.max(com.byazt.eb.eb.st().ax(), (this.v - ((int) (System.currentTimeMillis() - this.ax))) - (zwVar != null ? a.eb(zwVar) : 100));
    }

    private void eb(boolean z) {
        if (z) {
            this.f = System.currentTimeMillis();
        } else {
            this.iy = System.currentTimeMillis();
        }
    }

    public static boolean l() {
        return (com.byazt.eb.eb.st().sl() & 256) == 256;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(com.byazt.xo.re reVar, st stVar) {
        if (reVar == null || stVar == null) {
            return;
        }
        zw ix = reVar.ix();
        boolean eb = reVar.eb();
        com.byazt.zk.st st2 = st(reVar, new com.byazt.xo.dm(ix, eb), stVar);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        com.byazt.xo.ix ixVar = new com.byazt.xo.ix(ix, eb);
        ixVar.st(eb);
        ixVar.st(reVar.k());
        ixVar.st(reVar.st());
        ixVar.st(reVar.l());
        com.byazt.zk.re st3 = st(reVar, stVar, st2.st(), ixVar, elapsedRealtime);
        st2.st(st3);
        mi.l(eb ? this.dw : this.c, System.currentTimeMillis());
        st3.ix();
        st(eb, 1);
        st(reVar, st2);
    }

    public static re st(Context context) {
        return new re(context);
    }

    public void st(final com.byazt.cy.ix ixVar, final com.byazt.ym.st stVar, final int i) {
        if (ixVar != null && !TextUtils.isEmpty(ixVar.jf())) {
            this.st = (com.byazt.yl.st) com.byazt.wg.k.st(0);
        } else {
            k();
        }
        this.st.st(this.ix, new l.st() { // from class: com.byazt.fq.re.1
            @Override // com.byazt.wg.l.st
            public void st(com.byazt.wg.st stVar2) {
                if (stVar2 instanceof com.byazt.lq.st) {
                    ((com.byazt.lq.st) stVar2).st = ixVar;
                }
            }
        });
        st();
        if (!com.byazt.kl.lg.st()) {
            com.byazt.th.l lVar = new com.byazt.th.l(1000, "广告请求开关已关闭,请联系穿山甲管理员");
            st((String) null, false, lVar);
            stVar.st(lVar);
            return;
        }
        int dm = jf.ix().dm(uh.ix(ixVar));
        com.byazt.id.lg lgVar = new com.byazt.id.lg("loadSplashAd b") { // from class: com.byazt.fq.re.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.byazt.hv.dm.iy().mi(1);
                    re.this.mi = stVar;
                    re.this.st(ixVar, i);
                } catch (Throwable th) {
                    com.byazt.th.l lVar2 = new com.byazt.th.l(4000, " msg = " + th.getMessage());
                    re.this.st((String) null, false, lVar2);
                    stVar.st(lVar2);
                    ax.l("SplashLoadManager", "splash component maybe not exist, pls check1", th);
                }
            }
        };
        if (!q.st) {
            ax.k("SplashLoadManager", "please exec TTAdSdk.init and TTAdSdk.start before load ad");
            com.byazt.th.l lVar2 = new com.byazt.th.l(10000, "please exec TTAdSdk.init and TTAdSdk.start before load ad");
            st((String) null, false, lVar2);
            stVar.st(lVar2);
            return;
        }
        if (AdSdkInitializerHolder.ix() && (dm == 4 || st(ixVar))) {
            lgVar.run();
        } else if (wy.st()) {
            com.byazt.id.mi.eb(lgVar);
        } else {
            v.ix.sl().execute(lgVar);
        }
        com.byazt.uz.st.l().st(3, ixVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ix(zw zwVar, boolean z) {
        if (zwVar == null) {
            return false;
        }
        if (ek() && z && e()) {
            return false;
        }
        if ((com.byazt.eb.eb.st().t() & 1) == 1) {
            return true;
        }
        return dm.ix(zwVar) && ix(zwVar) && zwVar.co() == 1;
    }

    private boolean ix(zw zwVar) {
        return zwVar != null && a.st(zwVar) == 2;
    }

    private com.byazt.zk.st ix(final com.byazt.xo.re reVar, com.byazt.xo.dm dmVar, final st stVar) {
        if (reVar == null || dmVar == null || stVar == null) {
            return null;
        }
        return new com.byazt.zk.st(new com.byazt.xo.l(this.dm, "splash_ad", reVar, dmVar, this.eb, true), new com.byazt.zk.k<com.byazt.xo.lg, com.byazt.xo.mi>() { // from class: com.byazt.fq.re.6
            @Override // com.byazt.zk.k
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public void ix(com.byazt.xo.lg lgVar) {
                re.this.re(reVar.eb());
                if (re.this.yq.get()) {
                    if (reVar.eb()) {
                        stVar.st(lgVar);
                    }
                } else {
                    if (reVar.eb()) {
                        return;
                    }
                    stVar.st(lgVar);
                }
            }

            @Override // com.byazt.zk.k
            public void st(com.byazt.xo.mi miVar) {
                stVar.l(miVar);
            }

            @Override // com.byazt.zk.k
            public void st() {
                re.this.ix(reVar);
            }
        }, this.sl);
    }

    private rt ix(com.byazt.cy.ix ixVar) {
        long currentTimeMillis = System.currentTimeMillis();
        rt rtVar = new rt();
        rtVar.mi = currentTimeMillis;
        rtVar.t = com.byazt.hv.dm.iy().sp();
        Object obj = this.mi;
        if (obj != null && (obj instanceof com.byazt.gn.ix)) {
            rtVar.dm = ((com.byazt.gn.ix) obj).ix();
        }
        return rtVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.cy.ix ixVar, int i) {
        if (ixVar == null) {
            return;
        }
        com.byazt.uk.st.st("Splash_FullLink", "加载开屏广告--begin ");
        this.ax = System.currentTimeMillis();
        this.re = ix(ixVar);
        this.eb = ixVar;
        this.m = uh.ix(ixVar);
        this.sl = com.byazt.yd.st.st();
        int st2 = this.oj.st(this.m);
        this.k = st2;
        com.byazt.uk.st.st("Splash_FullLink", "当前rit位 " + this.m);
        int re = jf.ix().re(ixVar.k());
        st(ixVar.k(), re, i);
        rt rtVar = this.re;
        long j = i;
        rtVar.lg = j;
        rtVar.m = re;
        rtVar.v = this.v;
        mi.st(ixVar, j);
        eb();
        ix();
        st(ixVar, this.re, st2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(com.byazt.xo.re reVar) {
        if (reVar == null || !reVar.eb()) {
            mi();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.cy.ix ixVar, rt rtVar, int i) {
        mi.st(this.c, this.dw, rtVar, this.k, i);
        st(ixVar, rtVar, this.t);
    }

    private void st(final com.byazt.cy.ix ixVar, rt rtVar, final st stVar) {
        if (stVar == null) {
            return;
        }
        com.byazt.yd.eb ebVar = new com.byazt.yd.eb();
        ebVar.st = this.oj.ix;
        com.byazt.zk.eb ebVar2 = new com.byazt.zk.eb(new com.byazt.xo.eb(ixVar, rtVar, ebVar), new com.byazt.zk.ix<com.byazt.xo.re, com.byazt.xo.mi>() { // from class: com.byazt.fq.re.10
            @Override // com.byazt.zk.ix
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public void ix(com.byazt.xo.re reVar) {
                com.byazt.cy.ix ixVar2;
                if (TextUtils.isEmpty(re.this.ix) && (ixVar2 = ixVar) != null && !TextUtils.isEmpty(ixVar2.jf()) && reVar != null && reVar.ix() != null && re.this.st != null) {
                    re reVar2 = re.this;
                    reVar2.ix = reVar2.st.ix(reVar.ix().kr());
                }
                if (reVar == null || reVar.ix() == null) {
                    stVar.st(new com.byazt.xo.mi(1, "no ad model", false));
                    return;
                }
                zw ix = reVar.ix();
                if (reVar.eb()) {
                    re.this.tp.set(1);
                    re.this.g = reVar;
                    if (!re.this.ek()) {
                        re.this.zw = true;
                    }
                } else {
                    re.this.q = reVar;
                    re.this.zw = false;
                }
                if (re.this.z.get() || re.this.t.l() || re.this.ut.get() > 0) {
                    re.this.st(reVar, reVar.eb(), true);
                    return;
                }
                re.this.st(reVar);
                if (re.this.ix(ix, reVar.eb())) {
                    com.byazt.uk.st.st("Splash_FullLink", "开始并发加载素材 ");
                    re.this.ix(reVar, stVar);
                } else {
                    com.byazt.uk.st.st("Splash_FullLink", "开始串行加载素材 getReqId " + reVar.ix().kr());
                    re.this.st(reVar, stVar);
                }
            }

            @Override // com.byazt.zk.ix
            public void st(com.byazt.xo.mi miVar) {
                if (re.this.k == 1 && re.this.oj.l == 2) {
                    re.this.k = 2;
                    re reVar = re.this;
                    reVar.st(ixVar, reVar.re, re.this.k);
                    return;
                }
                boolean dm = miVar.dm();
                if (dm) {
                    re.this.tp.set(-1);
                }
                if (re.this.k(dm)) {
                    if (re.this.uh.get()) {
                        stVar.st(re.this.rt);
                        return;
                    }
                    return;
                }
                re.this.rt = miVar;
                if (re.this.ek()) {
                    if (re.this.tp.get() != -1) {
                        if (re.this.tp.get() == 1) {
                            re.this.dm();
                        }
                    } else {
                        stVar.st(miVar);
                    }
                    re.this.uh.set(true);
                    return;
                }
                stVar.st(miVar);
            }
        }, this.sl, this.oj);
        this.gu = ebVar2;
        ebVar2.st(this.k);
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        if (message.what == 2) {
            st stVar = this.t;
            if (stVar != null) {
                stVar.st();
            }
            ab abVar = this.lg;
            if (abVar != null) {
                abVar.removeMessages(2);
            }
        }
        if (message.what == 4) {
            lg();
        }
    }

    private boolean st(zw zwVar, boolean z) {
        return (zwVar == null || z || zwVar.uj() != 3) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean st(zw zwVar) {
        return (zwVar != null ? zwVar.uj() : 0) == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final boolean z, final n nVar) {
        com.byazt.nf.mi.st(new com.byazt.id.lg("preloadSplash") { // from class: com.byazt.fq.re.13
            @Override // java.lang.Runnable
            public void run() {
                if (re.this.l(z)) {
                    re.this.t();
                } else {
                    re.this.re();
                }
                n nVar2 = nVar;
                boolean z2 = false;
                boolean z3 = nVar2 != null && nVar2.vr();
                n nVar3 = nVar;
                if (nVar3 != null && nVar3.mp()) {
                    z2 = true;
                }
                boolean z4 = z;
                mi.st(z4, re.this.ix(z4), re.this.eb, z3, z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.xo.re reVar) {
        boolean eb = reVar.eb();
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.ax;
        if (eb) {
            mi.st(this.dw);
            this.qj.st(a.st(ix(eb)));
            this.qj.ix(a.ix(ix(eb)));
            this.qj.st(j);
            this.e = currentTimeMillis;
            com.byazt.uk.st.st("Splash_FullLink", "缓存加载物料--end 耗时S1： " + j);
            return;
        }
        mi.st(this.c);
        this.gi.st(a.st(ix(eb)));
        this.gi.ix(a.ix(ix(eb)));
        this.gi.st(j);
        this.ek = currentTimeMillis;
        mi.st(this.c, reVar);
        com.byazt.xn.eb.st().l().st(this.c);
        com.byazt.uk.st.st("Splash_FullLink", "实时加载物料--end 耗时S1： " + j);
    }

    private void st(final com.byazt.xo.dm dmVar, com.byazt.xo.re reVar, final st stVar) {
        if (dmVar != null && this.ut.get() <= 0) {
            final boolean v = dmVar.v();
            com.byazt.zk.st ix = ix(reVar, dmVar, stVar);
            dmVar.st(ix.st());
            if (!k(dmVar.v())) {
                com.byazt.uk.st.st("Splash_FullLink", "不需要等待实时广告 isCacheAd " + v);
                if (l()) {
                    eb.ix(new Runnable() { // from class: com.byazt.fq.re.14
                        @Override // java.lang.Runnable
                        public void run() {
                            st stVar2 = stVar;
                            if (stVar2 != null) {
                                stVar2.st(dmVar);
                            }
                        }
                    });
                    st(reVar, ix);
                    return;
                } else {
                    eb.ix(new Runnable() { // from class: com.byazt.fq.re.15
                        @Override // java.lang.Runnable
                        public void run() {
                            final long currentTimeMillis = System.currentTimeMillis();
                            com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.fq.re.15.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass15 anonymousClass15 = AnonymousClass15.this;
                                    boolean z = v;
                                    re reVar2 = re.this;
                                    mi.k(z ? reVar2.dw : reVar2.c, currentTimeMillis);
                                    AnonymousClass15 anonymousClass152 = AnonymousClass15.this;
                                    stVar.st(dmVar);
                                }
                            });
                        }
                    });
                    st(reVar, ix);
                    return;
                }
            }
            com.byazt.uk.st.st("Splash_FullLink", "缓存素材加载成功，等待实时广告 isCacheAd " + v);
            this.jf = dmVar;
            this.i = ix.st();
            this.ab.set(true);
            if (this.uh.get()) {
                dm();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final com.byazt.xo.re reVar, final st stVar) {
        if (reVar == null || stVar == null) {
            return;
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        mi.l(reVar.eb() ? this.dw : this.c, System.currentTimeMillis());
        com.byazt.xo.ix ixVar = new com.byazt.xo.ix(reVar.ix(), reVar.eb());
        ixVar.st(reVar.k());
        ixVar.st(reVar.eb());
        ixVar.st(reVar.st());
        ixVar.st(reVar.l());
        new com.byazt.zk.re(ixVar, new com.byazt.zk.l<com.byazt.xo.dm, com.byazt.xo.mi>() { // from class: com.byazt.fq.re.16
            public com.byazt.xo.dm eb;

            @Override // com.byazt.zk.l
            public void ix(com.byazt.xo.dm dmVar) {
                com.byazt.xo.dm dmVar2 = this.eb;
                if (dmVar2 != null) {
                    dmVar2.eb(true);
                }
                re.this.st(dmVar, reVar, stVar, (com.byazt.uj.ix) null, elapsedRealtime, true);
            }

            @Override // com.byazt.zk.l
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public void l(com.byazt.xo.dm dmVar) {
                this.eb = dmVar;
                re.this.st(dmVar, reVar, stVar, (com.byazt.uj.ix) null, true);
            }

            @Override // com.byazt.zk.l
            public void st(com.byazt.xo.mi miVar) {
                re.this.st(reVar, miVar, stVar, elapsedRealtime);
            }
        }).ix();
        st(reVar.eb(), 0);
    }

    private void st(final com.byazt.zk.st stVar, final boolean z, final int i) {
        eb(z);
        final long currentTimeMillis = System.currentTimeMillis();
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.fq.re.2
            @Override // java.lang.Runnable
            public void run() {
                mi.k(z ? re.this.dw : re.this.c, currentTimeMillis);
                if (stVar == null) {
                    return;
                }
                System.currentTimeMillis();
                stVar.st(i);
                stVar.ix();
            }
        });
    }

    private void st(com.byazt.xo.dm dmVar, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        boolean v = dmVar.v();
        if (v) {
            mi.st(this.dw, dmVar);
            mi.st(this.dw, dmVar, j, ix(v));
            mi.st(ix(v), this.dw, dmVar);
            st(v, dmVar, currentTimeMillis - this.e);
            com.byazt.xo.dm dmVar2 = this.jf;
            if (dmVar2 != null) {
                dmVar2.eb(true);
            }
        } else {
            mi.st(this.c, dmVar);
            mi.st(this.c, dmVar, j, ix(v));
            mi.st(ix(v), this.c, dmVar);
            st(v, dmVar, currentTimeMillis - this.ek);
        }
        ix(dmVar, currentTimeMillis);
        if (this.ut.get() <= 0 || this.z.get()) {
            return;
        }
        if (this.yq.get()) {
            if (v) {
                mi.st(this.dm, this.dw, dmVar.ix(), true, currentTimeMillis);
            }
        } else {
            if (v) {
                return;
            }
            mi.st(this.dm, this.c, dmVar.ix(), false, currentTimeMillis);
        }
    }

    private void st(boolean z, com.byazt.xo.dm dmVar, long j) {
        String str = z ? "缓存广告" : "实时广告";
        if (dmVar.eb()) {
            if (dmVar.m()) {
                com.byazt.uk.st.st("Splash_FullLink", str + "： 加载缓存视频素材--end, 耗时S2： " + j);
                return;
            }
            com.byazt.uk.st.st("Splash_FullLink", str + "： 加载网络视频素材--end, 耗时S2： " + j);
            return;
        }
        if (dmVar.re()) {
            com.byazt.uk.st.st("Splash_FullLink", str + "： 加载缓存图片素材--end, 耗时S2： " + j);
            return;
        }
        com.byazt.uk.st.st("Splash_FullLink", str + "： 加载网络图片素材--end, 耗时S2：" + j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final com.byazt.xo.dm dmVar, com.byazt.xo.re reVar, final st stVar, com.byazt.uj.ix ixVar) {
        if (dmVar != null && this.ut.get() <= 0) {
            final boolean v = dmVar.v();
            if (!k(v)) {
                com.byazt.uk.st.st("Splash_FullLink", "实时素材加载成功，不需要等待实时广告, 此时渲染结果: " + this.wy.get());
                dmVar.st(ixVar);
                if (l()) {
                    stVar.st(dmVar);
                    if (this.wy.get()) {
                        stVar.st(this.p);
                        return;
                    }
                    return;
                }
                final long currentTimeMillis = System.currentTimeMillis();
                com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.fq.re.3
                    @Override // java.lang.Runnable
                    public void run() {
                        mi.k(v ? re.this.dw : re.this.c, currentTimeMillis);
                        stVar.st(dmVar);
                        if (re.this.wy.get()) {
                            stVar.st(re.this.p);
                        }
                    }
                });
                return;
            }
            com.byazt.uk.st.st("Splash_FullLink", "缓存广告: 素材加载成功，需要等待实时广告");
            this.jf = dmVar;
            this.i = ixVar;
            this.ab.set(true);
            if (this.uh.get()) {
                dm();
            }
        }
    }

    private com.byazt.zk.re st(final com.byazt.xo.re reVar, final st stVar, final com.byazt.uj.ix ixVar, com.byazt.xo.ix ixVar2, final long j) {
        return new com.byazt.zk.re(ixVar2, new com.byazt.zk.l<com.byazt.xo.dm, com.byazt.xo.mi>() { // from class: com.byazt.fq.re.4
            public com.byazt.xo.dm re;

            @Override // com.byazt.zk.l
            public void ix(com.byazt.xo.dm dmVar) {
                com.byazt.xo.dm dmVar2 = this.re;
                if (dmVar2 != null) {
                    dmVar2.eb(true);
                }
                re.this.st(dmVar, reVar, stVar, ixVar, j, false);
            }

            @Override // com.byazt.zk.l
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public void l(com.byazt.xo.dm dmVar) {
                this.re = dmVar;
                re.this.st(dmVar, reVar, stVar, ixVar, false);
            }

            @Override // com.byazt.zk.l
            public void st(com.byazt.xo.mi miVar) {
                re.this.st(reVar, miVar, stVar, j);
            }
        });
    }

    private com.byazt.zk.st st(final com.byazt.xo.re reVar, com.byazt.xo.dm dmVar, final st stVar) {
        return new com.byazt.zk.st(new com.byazt.xo.l(this.dm, "splash_ad", reVar, dmVar, this.eb, false), new com.byazt.zk.k<com.byazt.xo.lg, com.byazt.xo.mi>() { // from class: com.byazt.fq.re.5
            @Override // com.byazt.zk.k
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public void ix(com.byazt.xo.lg lgVar) {
                re.this.re(reVar.eb());
                if (re.this.k(lgVar.l())) {
                    com.byazt.uk.st.st("Splash_FullLink", "缓存渲染成功 需要等待实时广告: ");
                    if (re.this.j.get() && !re.this.by.get()) {
                        com.byazt.uk.st.st("Splash_FullLink", "已经超时走缓存广告");
                        re.this.by.set(true);
                        stVar.st(lgVar);
                    }
                    re.this.mp.set(true);
                    re.this.x = lgVar;
                    return;
                }
                com.byazt.uk.st.st("Splash_FullLink", "createCSJSplashRenderParallel- 实时广告onSuccess");
                re.this.wy.set(true);
                re.this.p = lgVar;
                if (re.this.ut.get() == 2) {
                    if (!re.this.ek()) {
                        stVar.st(lgVar);
                    } else {
                        if (re.this.yq.get()) {
                            return;
                        }
                        stVar.st(lgVar);
                    }
                }
            }

            @Override // com.byazt.zk.k
            public void st(com.byazt.xo.mi miVar) {
                if (!re.this.k(miVar.dm())) {
                    re.this.wy.set(false);
                    stVar.l(miVar);
                } else {
                    re.this.mp.set(false);
                }
            }

            @Override // com.byazt.zk.k
            public void st() {
                re.this.ix(reVar);
            }
        }, this.sl);
    }

    private void st(com.byazt.xo.re reVar, com.byazt.zk.st stVar) {
        if (stVar == null || this.z.get()) {
            return;
        }
        int l2 = l(ix(reVar.eb()));
        com.byazt.uk.st.st("Splash_FullLink", "开始渲染 isCache " + reVar.eb() + ", 渲染超时设置：" + l2);
        st(stVar, reVar.eb(), l2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.xo.lg lgVar) {
        if (lgVar == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        boolean l2 = lgVar.l();
        if (l2) {
            mi.st(ix(l2), this.qj, lgVar);
            this.qj.k(currentTimeMillis - this.ax);
            this.qj.k(this.k);
            this.qj.st(l2);
            mi.st(ix(l2), this.qj);
            mi.ix(ix(l2), this.qj);
        } else {
            mi.st(ix(l2), this.gi, lgVar);
            this.gi.k(currentTimeMillis - this.ax);
            this.gi.k(this.k);
            this.gi.st(l2);
            mi.st(ix(l2), this.gi);
            mi.ix(ix(l2), this.gi);
            com.byazt.uk.st.st("Splash_FullLink", "开屏广告渲染--end, 耗时S3： " + (currentTimeMillis - this.iy));
        }
        StringBuilder sb = new StringBuilder("渲染成功回调 开屏广告类型： ");
        sb.append(l2 ? "缓存" : "实时");
        com.byazt.uk.st.st("Splash_FullLink", sb.toString());
        com.byazt.uk.st.st("Splash_FullLink", "加载开屏广告--end，总耗时： " + (currentTimeMillis - this.ax));
        com.byazt.uk.st.st("Splash_FullLink", "加载开屏广告--end，getReqId： " + ix(l2).kr());
    }

    private void st(String str, int i, int i2) {
        int ax = jf.ix().ax(str);
        if (ax == 1) {
            this.v = i > 0 ? Math.min(i, i2) : Math.max(i2, 500);
        } else if (ax != 2) {
            this.v = i > 0 ? Math.max(i, i2) : Math.max(i2, 500);
        } else {
            this.v = i > 0 ? i : Math.max(i2, 500);
        }
        int currentTimeMillis = (int) (this.v - (System.currentTimeMillis() - this.re.dm));
        if (currentTimeMillis <= 0) {
            currentTimeMillis = this.v;
        }
        this.v = currentTimeMillis;
        com.byazt.uk.st.st("Splash_FullLink", "splashTimeOutControlType = " + ax + "; devTimeOut = " + i2 + "; cloudTimeOut = " + i + "; realTimeOut = " + this.v);
        this.lg.sendEmptyMessageDelayed(2, (long) this.v);
        st(this.v);
    }

    private void st(int i) {
        int lg = jf.ix().lg(this.m);
        if (lg >= i || lg <= 0 || !ek() || this.lg == null) {
            return;
        }
        int i2 = i - lg;
        com.byazt.uk.st.st("Splash_FullLink", "buffer time: " + lg + "  减去buffer time后超时时间：" + i2);
        this.lg.sendEmptyMessageDelayed(4, (long) i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final com.byazt.xo.dm dmVar, final com.byazt.xo.re reVar, final st stVar, final com.byazt.uj.ix ixVar, boolean z) {
        if (this.z.get()) {
            return;
        }
        ix(dmVar, System.currentTimeMillis());
        if (dmVar.v()) {
            com.byazt.uk.st.st("Splash_FullLink", "缓存广告： 素材首包回调");
            this.vr.set(true);
        } else {
            com.byazt.uk.st.st("Splash_FullLink", "实时广告： 素材首包回调");
            this.y.set(true);
        }
        mi.st(dmVar.v() ? this.dw : this.c, 3);
        mi(dmVar.v());
        if (z) {
            st(dmVar, reVar, stVar);
        } else {
            eb.ix(new Runnable() { // from class: com.byazt.fq.re.7
                @Override // java.lang.Runnable
                public void run() {
                    re.this.st(dmVar, reVar, stVar, ixVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final com.byazt.xo.dm dmVar, final com.byazt.xo.re reVar, final st stVar, final com.byazt.uj.ix ixVar, long j, boolean z) {
        if (dmVar == null) {
            return;
        }
        st(reVar, reVar.eb(), false);
        if (this.z.get()) {
            return;
        }
        if (ixVar instanceof com.byazt.wb.st) {
            ((com.byazt.wb.st) ixVar).st(dmVar, false);
        }
        st(dmVar, j);
        if (dmVar.v() && this.vr.get()) {
            return;
        }
        if (dmVar.v() || !this.y.get()) {
            if (st(dmVar.ix(), dmVar.eb()) || st(reVar.ix())) {
                mi.st(dmVar.v() ? this.dw : this.c, 2);
                mi(dmVar.v());
            }
            if (z) {
                st(dmVar, reVar, stVar);
            } else {
                eb.ix(new Runnable() { // from class: com.byazt.fq.re.8
                    @Override // java.lang.Runnable
                    public void run() {
                        re.this.st(dmVar, reVar, stVar, ixVar);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.xo.re reVar, com.byazt.xo.mi miVar, st stVar, long j) {
        if (miVar == null) {
            return;
        }
        boolean dm = miVar.dm();
        if (!k(dm)) {
            com.byazt.uk.st.st("Splash_FullLink", "实时cac广告: 素材加载失败，直接给回调");
            stVar.ix(miVar);
        } else {
            com.byazt.uk.st.st("Splash_FullLink", "缓存广告: 素材加载失败");
            this.ab.set(false);
            if (this.uh.get()) {
                stVar.ix(miVar);
            }
        }
        st(reVar, dm, false);
        int i = miVar.re() ? -14 : -7;
        if (!miVar.re()) {
            dm.st(j, false, false, ix(miVar.dm()), i, miVar.eb());
        }
        com.byazt.uk.st.st("Splash_FullLink", (dm ? "缓存广告" : "实时广告") + "加载素材失败 " + miVar.k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.xo.re reVar, boolean z, boolean z2) {
        if (z) {
            return;
        }
        try {
            if (this.ut.get() > 0 && !this.yq.get()) {
                com.byazt.uk.st.st("lqmt", "该实时广告已回调媒体");
            } else {
                if (com.byazt.zk.eb.st(this.eb, this.re)) {
                    return;
                }
                if (this.ut.get() > 0 || this.t.l()) {
                    this.sl.st(reVar, this.eb, z2, this.k);
                }
            }
        } catch (Exception unused) {
        }
    }

    private void st(boolean z, int i) {
        (z ? this.qj : this.gi).eb(i);
    }

    public static boolean st(com.byazt.cy.ix ixVar) {
        return com.byazt.zk.eb.st(ixVar, new rt()) && (com.byazt.eb.eb.st().sl() & 4) == 4;
    }
}
