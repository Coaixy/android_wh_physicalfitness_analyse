package com.byazt.wb;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.byazt.cbt.l;
import com.byazt.fq.SplashClickBarBtn;
import com.byazt.fq.TsView;
import com.byazt.fq.lg;
import com.byazt.hd.ab;
import com.byazt.hd.ax;
import com.byazt.hd.i;
import com.byazt.hv.EmptyView;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.iv.j;
import com.byazt.iv.st;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.pll.l;
import com.byazt.sn.st;
import com.byazt.tmb.a;
import com.byazt.tmb.aa;
import com.byazt.tmb.d;
import com.byazt.tmb.m;
import com.byazt.tmb.mp;
import com.byazt.tmb.tf;
import com.byazt.tmb.zw;
import com.byazt.wg.l;
import com.byazt.xo.dm;
import com.byazt.xo.lg;
import com.byazt.xo.mi;
import com.byazt.xo.re;
import com.byazt.zc.eb;
import com.byazt.zk.k;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 256, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.uj.ix implements ab.st, TsView.st {
    public k<lg, mi> aa;
    public boolean au;
    public mi c;
    public com.byazt.fq.lg d;
    public com.byazt.wc.st dm;
    public volatile com.byazt.rv.st eb;
    public dm f;
    public float gu;
    public boolean i;
    public zw ix;
    public re iy;
    public boolean ja;
    public boolean jf;
    public SoftReference<l> k;
    public volatile com.byazt.sv.l l;
    public ix mi;
    public com.byazt.yd.st n;
    public com.byazt.cy.ix o;
    public Activity px;
    public com.byazt.tp.ix qj;
    public eb qm;
    public View.OnTouchListener re;
    public com.byazt.wc.ix sp;
    public TsView st;
    public String tp;
    public Context uh;
    public com.byazt.xo.l vz;
    public com.byazt.sq.k wy;
    public com.byazt.yl.ix yq;
    public boolean z;
    public float zw;
    public AtomicBoolean lg = new AtomicBoolean(false);
    public final Map<String, Object> m = new HashMap();
    public Double rt = null;
    public boolean oj = false;
    public boolean jz = false;
    public boolean v = false;
    public int sl = 3;
    public int t = -1;
    public final ab b = new ab(Looper.getMainLooper(), this);
    public boolean ax = false;
    public boolean ek = false;
    public long e = 0;
    public Map<String, Object> q = new HashMap();
    public AtomicBoolean g = new AtomicBoolean(false);
    public boolean p = true;
    public boolean x = false;

    /* renamed from: a, reason: collision with root package name */
    public com.byazt.fq.st f3814a = new com.byazt.fq.st();
    public boolean an = false;
    public long nh = 0;
    public long s = 5;
    public AtomicBoolean dw = new AtomicBoolean(false);
    public AtomicBoolean gi = new AtomicBoolean(false);
    public AtomicBoolean ab = new AtomicBoolean(false);
    public boolean ds = true;
    public AtomicBoolean mp = new AtomicBoolean(false);
    public int y = -1;
    public int vr = -1;
    public final AtomicBoolean ut = new AtomicBoolean(false);
    public final AtomicBoolean tf = new AtomicBoolean(false);
    public final AtomicInteger by = new AtomicInteger(0);
    public com.byazt.bs.ix j = null;
    public boolean oy = false;
    public int wg = 0;

    public interface ix {
        void w_();
    }

    @com.byazt.od.st(st = {0, 1, 256, 230})
    /* renamed from: com.byazt.wb.st$st, reason: collision with other inner class name */
    public static class C0303st implements st.ix {
        public zw st;

        public C0303st(zw zwVar) {
            this.st = zwVar;
        }

        @Override // com.byazt.iv.st.ix
        public void ix() {
            com.byazt.zc.k.ix(this.st, "splash_ad", "splash_enter_background", System.currentTimeMillis());
        }

        @Override // com.byazt.iv.st.ix
        public void st() {
            com.byazt.zc.k.ix(this.st, "splash_ad", "splash_enter_foreground", System.currentTimeMillis());
        }
    }

    private boolean c() {
        return (!d.st(this.ix) || this.ax || this.ek || this.jf) ? false : true;
    }

    private void dw() {
        this.au = false;
        com.byazt.fq.lg lgVar = new com.byazt.fq.lg();
        this.d = lgVar;
        lgVar.st(this.uh, this.ix);
        if (this.f3814a.l() || !c()) {
            return;
        }
        SoftReference<l> softReference = this.k;
        if (softReference == null) {
            this.d.st(this.tp, this.t, this.f3814a, null);
        } else {
            this.d.st(this.tp, this.t, this.f3814a, softReference.get());
        }
        this.i = true;
        this.d.st(2);
        com.byazt.fq.st stVar = this.f3814a;
        if (stVar != null) {
            stVar.st(this);
        }
    }

    private void g() {
        if (!this.z || this.st == null) {
            return;
        }
        zw zwVar = this.ix;
        if (zwVar != null && zwVar.oa() != null && this.ix.oa().ix() == 0) {
            this.st.setVideoViewVisibility(8);
        } else {
            this.st.setVideoViewVisibility(0);
            this.st.setVoiceViewListener(new View.OnClickListener() { // from class: com.byazt.wb.st.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    st.this.st.setVoiceViewImageDrawable(st.this.ds ? i.l(st.this.uh, "tt_splash_unmute") : i.l(st.this.uh, "tt_splash_mute"));
                    st.this.ds = !r2.ds;
                    st stVar = st.this;
                    com.byazt.sq.k kVar = stVar.wy;
                    if (kVar != null) {
                        kVar.ix(stVar.ds);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gi() {
        if (!this.ja) {
            this.p = false;
            return;
        }
        if (this.an) {
            return;
        }
        this.an = true;
        com.byazt.fq.st stVar = this.f3814a;
        if (stVar != null) {
            stVar.st();
            this.f3814a = null;
        }
        com.byazt.sq.k kVar = this.wy;
        if (kVar != null) {
            kVar.m();
        }
        this.dm = null;
        this.l = null;
        this.px = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        com.byazt.hv.dm.iy().k().l(new C0303st(this.ix));
    }

    private void jf() {
        EmptyView emptyView = new EmptyView(this.uh, this.st, this.ix.pf());
        emptyView.st(this.ix, this.tp);
        emptyView.setAdType(3);
        this.st.addView(emptyView);
        emptyView.setCallback(new EmptyView.st() { // from class: com.byazt.wb.st.8
            public volatile boolean ix = false;

            private void l() {
                boolean z = true;
                if (!this.ix) {
                    this.ix = true;
                    if (st.this.ix.hb() == 4) {
                        com.byazt.nf.mi.st(new com.byazt.id.lg("splash_register_download") { // from class: com.byazt.wb.st.8.1
                            @Override // java.lang.Runnable
                            public void run() {
                                st stVar = st.this;
                                stVar.re(a.st(stVar.ix) != 1);
                            }
                        });
                        return;
                    }
                    return;
                }
                if (st.this.l != null) {
                    try {
                        st.this.l.st();
                        st stVar = st.this;
                        if (a.st(stVar.ix) == 1) {
                            z = false;
                        }
                        stVar.mi(z);
                    } catch (Exception unused) {
                    }
                }
            }

            @Override // com.byazt.hv.EmptyView.st
            public void ix() {
                st.this.k(15);
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st(boolean z) {
                if (st.this.l != null) {
                    if (z) {
                        st.this.l.ix();
                    } else {
                        com.byazt.sv.l lVar = st.this.l;
                    }
                }
                st.this.k(z ? 12 : 13);
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st() {
                l();
                st.this.k(14);
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st(View view, Map<String, Object> map) {
                re reVar;
                st stVar = st.this;
                stVar.eb(stVar.g.get());
                l();
                st.this.k(11);
                st.this.e = System.currentTimeMillis();
                ix ixVar = st.this.mi;
                if (ixVar != null) {
                    ixVar.w_();
                }
                st stVar2 = st.this;
                zw zwVar = stVar2.ix;
                if (zwVar != null && (reVar = stVar2.iy) != null) {
                    zwVar.dm(reVar.eb());
                    st.this.q.put("cache_type", Integer.valueOf(jf.ix().dm(uh.sl(st.this.ix))));
                    st stVar3 = st.this;
                    stVar3.q.put("splash_show_time_type", Integer.valueOf(stVar3.vr));
                }
                if (map != null && map.containsKey("show_send_type")) {
                    st.this.q.put("show_send_type", map.get("show_send_type"));
                }
                st stVar4 = st.this;
                stVar4.q.put("is_repeat", Boolean.valueOf(stVar4.g.get()));
                st.this.ut.set(true);
                if (!st.this.tf.get()) {
                    st.this.tf.set(true);
                    st stVar5 = st.this;
                    zw zwVar2 = stVar5.ix;
                    String str = stVar5.tp;
                    st stVar6 = st.this;
                    com.byazt.zc.k.st(zwVar2, str, stVar6.q, stVar6.rt);
                    com.byazt.bq.st.st().k();
                    zw zwVar3 = st.this.ix;
                    j.st(zwVar3 != null ? zwVar3.dm() : 0);
                }
                st.this.x();
                if (!st.this.oy) {
                    st.this.p();
                }
                st stVar7 = st.this;
                stVar7.k(stVar7.lg.get());
                boolean af = jf.ix().af();
                st stVar8 = st.this;
                if (stVar8.dm != null && (!stVar8.g.getAndSet(true) || af)) {
                    st stVar9 = st.this;
                    stVar9.dm.st(stVar9);
                    zw zwVar4 = st.this.ix;
                    if (zwVar4 != null && zwVar4.l() && st.this.ix.ps() != null) {
                        com.byazt.bv.st.st().st(st.this.uh, st.this.ix.ps().ix());
                    }
                }
                st.this.i();
                st.this.ab.set(true);
                TsView tsView = st.this.st;
                if (tsView != null) {
                    tsView.setIsShowSuccess(true);
                }
                st.this.l(true);
            }
        });
        if (!this.oy) {
            emptyView.setNeedCheckingShow(true);
        }
        this.m.put("splash_show_type", Integer.valueOf(this.t));
        this.eb = new com.byazt.rv.st(this.uh, this.ix, this.tp, 4) { // from class: com.byazt.wb.st.9
            @Override // com.byazt.rv.ix, com.byazt.rv.k
            public void st(View view, m mVar) {
                if ((view instanceof SplashClickBarBtn) && st.this.v) {
                    return;
                }
                super.st(view, mVar);
            }
        };
        ((com.byazt.sn.st) this.eb.st(com.byazt.sn.st.class)).st(this);
        ((com.byazt.cbt.st) this.eb.st(com.byazt.cbt.st.class)).st(this.m);
        st((com.byazt.cbt.l) this.eb.st(com.byazt.cbt.l.class), emptyView);
        this.eb.ix(this.st.getDislikeView());
        ((com.byazt.sn.st) this.eb.st(com.byazt.sn.st.class)).st(new st.InterfaceC0272st() { // from class: com.byazt.wb.st.10
            @Override // com.byazt.sn.st.InterfaceC0272st
            public void st(View view, int i) {
                st.this.q();
                st stVar = st.this;
                com.byazt.zc.k.ix(stVar.e, stVar.ix);
                st stVar2 = st.this;
                com.byazt.wc.st stVar3 = stVar2.dm;
                if (stVar3 != null) {
                    stVar3.ix(stVar2);
                }
                st.this.sl();
                st.this.e();
            }
        });
        this.st.setSkipListener(new View.OnClickListener() { // from class: com.byazt.wb.st.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                st.this.v();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        TsView tsView = this.st;
        if (tsView != null && tsView.getChildCount() > 0) {
            for (int i = 0; i < this.st.getChildCount(); i++) {
                View childAt = this.st.getChildAt(i);
                if (childAt != null && (childAt instanceof EmptyView)) {
                    this.st.removeView(childAt);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        TsView tsView = this.st;
        if (tsView != null) {
            tsView.st(this.ix.gh(), this.eb);
            if (a.st(this.ix) == 1) {
                t();
            }
        }
    }

    public void e() {
    }

    public void f() {
        com.byazt.yl.ix ixVar = this.yq;
        if (ixVar != null) {
            ixVar.st(ix(), com.byazt.sh.ix.START);
        }
    }

    public void iy() {
        com.byazt.yl.ix ixVar = this.yq;
        if (ixVar != null) {
            ixVar.st(ix(), com.byazt.sh.ix.CREATE);
        }
    }

    @Override // com.byazt.uj.ix
    public View l() {
        return null;
    }

    public void q() {
        com.byazt.yl.ix ixVar = this.yq;
        if (ixVar != null) {
            ixVar.st(ix(), com.byazt.sh.ix.CLICK);
        }
    }

    @Override // com.byazt.uj.ix
    public void st(ViewGroup viewGroup) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mi(final boolean z) {
        final String yj = this.ix.yj();
        this.l.st(new com.byazt.sv.st() { // from class: com.byazt.wb.st.3
            @Override // com.byazt.sv.st
            public void ix(long j, long j2, String str, String str2) {
                SoftReference<l> softReference = st.this.k;
                if (softReference != null && softReference.get() != null) {
                    st.this.k.get().ix(j, j2, str, str2);
                }
                if (!z || j <= 0) {
                    return;
                }
                com.byazt.ii.st.ix(yj, j, j2);
            }

            @Override // com.byazt.sv.st
            public void l(long j, long j2, String str, String str2) {
                SoftReference<l> softReference = st.this.k;
                if (softReference != null && softReference.get() != null) {
                    st.this.k.get().l(j, j2, str, str2);
                }
                if (!z || j <= 0) {
                    return;
                }
                com.byazt.ii.st.l(yj, j, j2);
            }

            @Override // com.byazt.sv.st
            public void st() {
                SoftReference<l> softReference = st.this.k;
                if (softReference != null && softReference.get() != null) {
                    st.this.k.get().st();
                }
                if (z) {
                    com.byazt.ii.st.st(yj);
                }
            }

            @Override // com.byazt.sv.st
            public void st(long j, long j2, String str, String str2) {
                SoftReference<l> softReference = st.this.k;
                if (softReference != null && softReference.get() != null) {
                    st.this.k.get().st(j, j2, str, str2);
                }
                if (!z || j <= 0) {
                    return;
                }
                com.byazt.ii.st.st(yj, j, j2);
            }

            @Override // com.byazt.sv.st
            public void st(long j, String str, String str2) {
                SoftReference<l> softReference = st.this.k;
                if (softReference != null && softReference.get() != null) {
                    st.this.k.get().st(j, str, str2);
                }
                if (z) {
                    com.byazt.ii.st.ix(yj);
                }
            }

            @Override // com.byazt.sv.st
            public void st(String str, String str2) {
                SoftReference<l> softReference = st.this.k;
                if (softReference != null && softReference.get() != null) {
                    st.this.k.get().st(str, str2);
                }
                if (z) {
                    com.byazt.ii.st.l(yj);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re(boolean z) {
        TsView tsView;
        Context context;
        this.l = com.byazt.ln.dm.st(this.uh, this.ix, this.tp);
        mi(z);
        st(this.l);
        if (this.l != null) {
            this.l.st();
        }
        if (this.l == null || (tsView = this.st) == null || tsView.getParent() == null) {
            return;
        }
        try {
            context = ((View) this.st.getParent()).getContext();
        } catch (Exception unused) {
            context = null;
        }
        if (context instanceof Activity) {
            this.l.st((Activity) context);
        }
    }

    public void ax() {
        dw();
        com.byazt.zc.k.ix(this.e, this.ix);
        ix(1);
        com.byazt.wc.st stVar = this.dm;
        if (stVar != null && !this.v) {
            this.v = true;
            stVar.st(this, 2);
            l(false);
        }
        ek();
    }

    @Override // com.byazt.uj.ix
    public com.byazt.yq.mi dm() {
        return new com.byazt.za.eb();
    }

    @Override // com.byazt.uj.ix
    public int eb() {
        zw zwVar = this.ix;
        if (zwVar == null) {
            return -1;
        }
        return zwVar.hb();
    }

    public void ek() {
        com.byazt.hv.dm.iy().m(true);
        com.byazt.iv.st k = com.byazt.hv.dm.iy().k();
        if (k == null) {
            return;
        }
        k.l((st.ix) null);
    }

    @Override // com.byazt.fq.TsView.st
    public void lg() {
        AtomicBoolean atomicBoolean = this.ab;
        if (atomicBoolean != null && atomicBoolean.get()) {
            ax.l("开屏view重复展示");
            TsView tsView = this.st;
            if (tsView != null && tsView.getCountDownView() != null && this.st.getCountDownView().getView() != null) {
                this.st.getCountDownView().getView().setVisibility(0);
            }
            k(this.lg.get());
        }
        this.wg = 1;
    }

    public void m() {
        if (this.l != null) {
            this.l.l();
        }
        zw zwVar = this.ix;
        if (zwVar != null) {
            com.byazt.hv.i.st(zwVar.db());
        }
        zw zwVar2 = this.ix;
        j.ix(zwVar2 != null ? zwVar2.dm() : 0);
        com.byazt.bs.ix ixVar = this.j;
        if (ixVar != null) {
            ixVar.st();
        }
        com.byazt.fq.mi.st(1, this.ix, this.tp, this.wg);
    }

    public void sl() {
        this.b.postDelayed(new Runnable() { // from class: com.byazt.wb.st.13
            @Override // java.lang.Runnable
            public void run() {
                st.this.ax = true;
                if (!com.byazt.ewo.re.st) {
                    if (st.this.d != null) {
                        st.this.d.ix();
                    }
                } else {
                    com.byazt.ewo.re.st = false;
                    if (st.this.l instanceof com.byazt.pq.st) {
                        ((com.byazt.pq.st) st.this.l).dm().st(new com.byazt.qn.st() { // from class: com.byazt.wb.st.13.1
                            @Override // com.byazt.qn.st
                            public void st() {
                                if (st.this.d != null) {
                                    st.this.d.ix();
                                }
                            }
                        });
                    }
                }
            }
        }, 100L);
    }

    public void t() {
        aa u;
        zw zwVar = this.ix;
        if (zwVar == null || (u = zwVar.u()) == null || u.lg() != 5) {
            return;
        }
        final int ek = u.ek();
        final aa.st ax = u.ax();
        View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: com.byazt.wb.st.14
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int k = tp.k(st.this.uh, view.getWidth());
                int k2 = tp.k(st.this.uh, view.getHeight());
                int k3 = tp.k(st.this.uh, motionEvent.getX());
                int k4 = tp.k(st.this.uh, motionEvent.getY());
                boolean z = k3 >= ax.st() && k4 >= ax.l() && k - k3 >= ax.ix() && k2 - k4 >= ax.k();
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2) {
                            st.this.gu = motionEvent.getY();
                        }
                    } else {
                        if (!z) {
                            return false;
                        }
                        st.this.gu = motionEvent.getY();
                        int k5 = tp.k(st.this.uh, Math.abs(st.this.gu - st.this.zw));
                        if (st.this.gu - st.this.zw < 0.0f && k5 > ek && st.this.eb != null) {
                            st stVar = st.this;
                            if (stVar.st != null) {
                                stVar.eb.onClick(st.this.st);
                            }
                        }
                    }
                } else {
                    if (!z) {
                        return false;
                    }
                    st.this.zw = motionEvent.getY();
                }
                return true;
            }
        };
        this.re = onTouchListener;
        TsView tsView = this.st;
        if (tsView != null) {
            tsView.setSlideUpTouchListener(onTouchListener);
        }
    }

    public void v() {
        ix(1);
        if (!this.ek) {
            this.ek = true;
            this.v = true;
            if (!TextUtils.isEmpty(this.ix.oe())) {
                com.byazt.zc.k.st(this.e > 0 ? System.currentTimeMillis() - this.e : 0L, this.ix);
            }
            dw();
            com.byazt.zc.k.ix(this.e, this.ix);
            l(false);
            ek();
        }
        com.byazt.wc.st stVar = this.dm;
        if (stVar != null) {
            stVar.st(this, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(int i) {
        this.qm.st(1.0f, i);
    }

    public void eb(final boolean z) {
        com.byazt.yl.ix ixVar = this.yq;
        if (ixVar != null) {
            ixVar.st(ix(), com.byazt.sh.ix.SHOW, new l.st() { // from class: com.byazt.wb.st.5
                @Override // com.byazt.wg.l.st
                public void st(com.byazt.wg.st stVar) {
                    if (stVar instanceof com.byazt.lq.ix) {
                        ((com.byazt.lq.ix) stVar).mi = z;
                    }
                }
            });
        }
    }

    private void l(int i) {
        TsView tsView = this.st;
        if (tsView != null) {
            tsView.setCountDownTime(i);
        }
    }

    public void k(boolean z) {
        if (z || this.st == null) {
            return;
        }
        if (this.by.get() == 2 && tf.st(this.ix)) {
            com.byazt.bs.ix ixVar = this.j;
            if (ixVar != null) {
                ixVar.ix();
                return;
            }
            return;
        }
        com.byazt.bs.k countDownView = this.st.getCountDownView();
        if (countDownView != null) {
            countDownView.setCountdownListener(new com.byazt.bs.st() { // from class: com.byazt.wb.st.2
                @Override // com.byazt.bs.st
                public void st() {
                    st.this.ax();
                }
            });
            countDownView.st(false);
            countDownView.st();
        }
    }

    @Override // com.byazt.uj.ix
    public void mi() {
        if (!this.lg.getAndSet(true)) {
            com.byazt.fq.mi.st(2, this.ix, this.tp, 0);
        }
        TsView tsView = this.st;
        if (tsView != null) {
            tsView.setSkipIconVisibility(8);
        }
    }

    public void ix(boolean z) {
        try {
            this.z = z;
            g();
        } catch (Throwable unused) {
        }
    }

    public void l(boolean z) {
        com.byazt.yd.st stVar = this.n;
        if (stVar != null) {
            stVar.st(this.aa, this.ix, this.o, z);
        }
    }

    private void ix(ViewGroup viewGroup) {
        TsView tsView;
        if (!this.i || (tsView = this.st) == null || this.ix == null || this.d == null || this.ja) {
            return;
        }
        ViewParent parent = tsView.getParent();
        this.ja = true;
        ViewGroup st = this.d.st();
        if (st == null) {
            return;
        }
        com.byazt.sq.k kVar = this.wy;
        if (kVar != null) {
            kVar.re();
        }
        if (st.getParent() != null) {
            ((ViewGroup) st.getParent()).removeView(st);
        }
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).addView(st);
            tp.dm(this.st);
            this.st.removeAllViews();
            this.st = null;
        }
        st.setOnClickListener(null);
        st.setOnTouchListener(null);
        if (this.x) {
            com.byazt.sq.k kVar2 = this.wy;
            if (kVar2 != null) {
                kVar2.m();
            }
            this.wy = null;
        }
        this.d.st(this.wy, new lg.st() { // from class: com.byazt.wb.st.4
            @Override // com.byazt.fq.lg.st
            public Context getActivity() {
                return st.this.px;
            }

            @Override // com.byazt.fq.lg.st
            public void ix() {
                st.this.au = true;
                st.this.gi();
            }

            @Override // com.byazt.fq.lg.st
            public void st(long j) {
                st.this.b.removeMessages(1);
                if (j < 0) {
                    st.this.b.sendEmptyMessageDelayed(1, 1000L);
                } else {
                    if (j == 0) {
                        st.this.b.sendEmptyMessage(2);
                        return;
                    }
                    st.this.s = j;
                    st.this.nh = 0L;
                    st.this.b.sendEmptyMessageDelayed(1, 1000L);
                }
            }

            @Override // com.byazt.fq.lg.st
            public void st() {
                st.this.b.removeMessages(1);
            }
        });
    }

    public void st(com.byazt.xo.l lVar, k<com.byazt.xo.lg, mi> kVar, com.byazt.yd.st stVar) {
        if (lVar == null || kVar == null) {
            return;
        }
        this.vz = lVar;
        this.n = stVar;
        this.mp.set(lVar.lg());
        this.aa = kVar;
        mi miVar = new mi();
        this.c = miVar;
        miVar.ix(lVar.lg());
        this.c.st(lVar.ix());
        this.c.st(this);
        this.uh = lVar.getContext();
        this.tp = lVar.re();
        this.iy = lVar.k();
        boolean z = true;
        st(lVar.eb(), true);
        this.o = lVar.mi();
        re reVar = this.iy;
        zw ix2 = reVar == null ? null : reVar.ix();
        this.ix = ix2;
        this.qm = new eb(ix2, this.tp);
        boolean tv2 = jf.ix().tv();
        if (!jf.ix().td() && !tv2) {
            z = false;
        }
        this.oy = z;
    }

    @Override // com.byazt.uj.ix
    public Map<String, Object> re() {
        zw zwVar = this.ix;
        if (zwVar == null) {
            return null;
        }
        mp mpVar = zwVar.r().get(0);
        if (mpVar == null) {
            return this.ix.hn();
        }
        if (!mpVar.re()) {
            return this.ix.hn();
        }
        String st = mpVar.st();
        Map<String, Object> hn = this.ix.hn();
        hn.put("image_url", st);
        return hn;
    }

    @Override // com.byazt.uj.ix
    public View k() {
        com.byazt.fq.lg lgVar;
        if (this.i && (lgVar = this.d) != null) {
            return lgVar.st();
        }
        return null;
    }

    public void st(final zw zwVar, final com.byazt.cy.ix ixVar) {
        if (zwVar == null || ixVar == null) {
            return;
        }
        com.byazt.yl.ix ixVar2 = (com.byazt.yl.ix) com.byazt.wg.k.st(1);
        this.yq = ixVar2;
        ixVar2.l(ix());
        this.yq.st(ix(), new com.byazt.fe.ix());
        this.yq.st(ix(), new l.st() { // from class: com.byazt.wb.st.1
            @Override // com.byazt.wg.l.st
            public void st(com.byazt.wg.st stVar) {
                if (stVar instanceof com.byazt.lq.ix) {
                    com.byazt.lq.ix ixVar3 = (com.byazt.lq.ix) stVar;
                    ixVar3.re = zwVar;
                    com.byazt.cy.ix ixVar4 = ixVar;
                    if (ixVar4 != null) {
                        ixVar3.ix = ixVar4.g();
                        ixVar3.l = ixVar.k();
                    }
                }
            }
        });
        iy();
    }

    @Override // com.byazt.uj.dm
    public void ix(Double d) {
        this.rt = d;
    }

    public void ix(final int i) {
        com.byazt.yl.ix ixVar = this.yq;
        if (ixVar != null) {
            ixVar.st(ix(), com.byazt.sh.ix.END, new l.st() { // from class: com.byazt.wb.st.6
                @Override // com.byazt.wg.l.st
                public void st(com.byazt.wg.st stVar) {
                    if (stVar instanceof com.byazt.lq.ix) {
                        ((com.byazt.lq.ix) stVar).k = i;
                    }
                }
            });
        }
    }

    public synchronized void st(dm dmVar, boolean z) {
        if (this.f == null || !z) {
            this.f = dmVar;
            if (dmVar != null) {
                ix(dmVar.eb());
                this.qj = dmVar.k();
            }
        }
    }

    @Override // com.byazt.uj.ix
    public String ix() {
        zw zwVar = this.ix;
        if (zwVar == null) {
            return null;
        }
        return zwVar.st();
    }

    @Override // com.byazt.uj.ix
    public PluginValueSet st() {
        return com.byazt.n.st.st(super.st()).st(1, z.k).ix();
    }

    public void st(k<com.byazt.xo.lg, mi> kVar) {
        if (this.iy == null) {
            this.c.ix(3);
            this.c.st("render splash ad model is null");
            kVar.st(this.c);
            return;
        }
        if (this.f == null) {
            this.c.ix(3);
            this.c.st("render splash material is null");
            kVar.st(this.c);
            return;
        }
        if (this.ix == null) {
            return;
        }
        try {
            this.v = false;
            TsView tsView = new TsView(this.uh, this.tp, this.ix);
            this.st = tsView;
            tsView.setAttachedToWindowListener(this);
            g();
            this.st.setCountDownViewPosition(this.ix);
            if (this.ix.aa() == 0) {
                TsView tsView2 = this.st;
                if (tsView2 != null) {
                    tsView2.setAdlogoViewVisibility(8);
                }
            } else {
                TsView tsView3 = this.st;
                if (tsView3 != null) {
                    tsView3.setAdlogoViewVisibility(0);
                }
            }
            if (this.ix.kg() <= 0) {
                l(3);
            } else {
                int kg = this.ix.kg();
                this.sl = kg;
                l(kg);
            }
            st(this.ix);
            jf();
        } catch (ArrayIndexOutOfBoundsException e) {
            ax.k("sbr", e.getMessage());
        }
    }

    private void st(zw zwVar) {
        TsView tsView;
        if (zwVar == null || (tsView = this.st) == null) {
            return;
        }
        tsView.st(zwVar);
    }

    public void st(final com.byazt.cbt.l lVar, final EmptyView emptyView) {
        lVar.st(new l.st() { // from class: com.byazt.wb.st.12
            @Override // com.byazt.cbt.l.st
            public boolean st() {
                lVar.st(emptyView);
                lVar.st(st.this.q);
                lVar.st(st.this.tp);
                lVar.st(st.this.rt);
                return st.this.ut.get();
            }
        });
    }

    public void st(com.byazt.sv.l lVar) {
        if (this.eb != null) {
            ((com.byazt.sn.st) this.eb.st(com.byazt.sn.st.class)).st(this.l);
        }
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        int i = message.what;
        if (i == 1) {
            long j = this.nh + 1;
            this.nh = j;
            if (j >= this.s) {
                this.b.sendEmptyMessage(2);
                return;
            } else {
                this.b.sendEmptyMessageDelayed(1, 1000L);
                return;
            }
        }
        if (i != 2) {
            return;
        }
        if (!this.au && d.st(this.ix)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("splash_card_close_type", 0);
                com.byazt.zc.k.ix(this.ix, "splash_ad", "splash_card_close", jSONObject);
            } catch (JSONException e) {
                ax.st(e);
            }
        }
        gi();
    }

    @Override // com.byazt.fq.TsView.st
    public void st(boolean z) {
        com.byazt.bs.ix ixVar = this.j;
        if (ixVar != null) {
            ixVar.st(z);
        }
        this.wg++;
    }

    @Override // com.byazt.uj.ix
    public void st(com.byazt.pll.l lVar) {
        if (lVar == null) {
            return;
        }
        this.k = new SoftReference<>(lVar);
    }

    @Override // com.byazt.uj.ix
    public void st(com.byazt.wc.st stVar) {
        this.dm = stVar;
    }

    @Override // com.byazt.uj.ix
    public void st(com.byazt.wc.ix ixVar) {
        this.sp = ixVar;
        com.byazt.fq.st stVar = this.f3814a;
        if (stVar != null) {
            stVar.st(ixVar);
        }
    }

    @Override // com.byazt.uj.ix
    public void st(ViewGroup viewGroup, Activity activity) {
        this.px = activity;
        ix(viewGroup);
    }

    @Override // com.byazt.uj.dm
    public void st(Double d) {
        if (this.oj) {
            return;
        }
        com.byazt.iv.mp.st(this.ix, d);
        this.oj = true;
    }

    @Override // com.byazt.uj.dm
    public void st(Double d, String str, String str2) {
        if (this.jz) {
            return;
        }
        com.byazt.iv.mp.st(this.ix, d, str, str2);
        this.jz = true;
    }

    @Override // com.byazt.uj.dm
    public void st(com.byazt.pll.ix ixVar) {
        zw zwVar = this.ix;
        if (zwVar != null) {
            com.byazt.hv.i.st(zwVar.db(), ixVar, com.byazt.pll.ix.class);
        }
    }

    public void st(int i) {
        this.y = i;
    }
}
