package com.byazt.ksu;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.aji.NativeExpressView;
import com.byazt.aji.dw;
import com.byazt.aji.eb;
import com.byazt.aji.ix;
import com.byazt.aji.re;
import com.byazt.cbt.l;
import com.byazt.hd.ab;
import com.byazt.hd.ax;
import com.byazt.hv.EmptyView;
import com.byazt.hv.jf;
import com.byazt.hv.x;
import com.byazt.id.lg;
import com.byazt.iv.j;
import com.byazt.iv.mp;
import com.byazt.ln.dm;
import com.byazt.nf.mi;
import com.byazt.sv.st;
import com.byazt.tmb.rt;
import com.byazt.tmb.zw;
import com.byazt.uk.k;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 24, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends com.byazt.aji.ix implements ab.st {
    public com.byazt.pz.st ax;
    public eb c;
    public NativeExpressView dw;
    public com.byazt.aji.st eb;
    public boolean gi;
    public final Context ix;
    public com.byazt.cy.ix k;
    public zw l;
    public com.byazt.sv.l m;
    public WeakReference<BannerExpressBackupView> mi;
    public volatile View p;
    public com.byazt.sv.st re;
    public ab sl;
    public st st;
    public int t;
    public com.byazt.ld.ix v;
    public re x;
    public String ek = "banner_ad";
    public final Queue<Long> e = new LinkedList();
    public Double iy = null;
    public boolean f = false;
    public boolean q = false;
    public AtomicBoolean g = new AtomicBoolean(false);
    public AtomicBoolean jf = new AtomicBoolean(false);
    public AtomicBoolean i = new AtomicBoolean(false);

    public ix(Context context, zw zwVar, com.byazt.cy.ix ixVar) {
        this.gi = false;
        this.ix = context;
        this.l = zwVar;
        this.k = ixVar;
        boolean z = true;
        com.byazt.zu.st.st(zwVar, ixVar, 1, m());
        boolean tv2 = jf.ix().tv();
        if (!jf.ix().td() && !tv2) {
            z = false;
        }
        this.gi = z;
        st(context, zwVar, ixVar);
        st(this.st.getCurView(), this.l, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        ab abVar = this.sl;
        if (abVar != null) {
            abVar.removeCallbacksAndMessages(null);
        }
    }

    private void iy() {
        rt rtVar = new rt();
        rtVar.re = 2;
        jf.st().st(this.k, rtVar, 1, new com.byazt.gn.st(new x.ix() { // from class: com.byazt.ksu.ix.8
            @Override // com.byazt.hv.x.ix
            public void st(int i, String str, com.byazt.tmb.ix ixVar) {
                ix.this.ek();
            }

            @Override // com.byazt.hv.x.ix
            public void st(com.byazt.tmb.st stVar, com.byazt.tmb.ix ixVar) {
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(stVar.ix());
                if (copyOnWriteArrayList.isEmpty()) {
                    ix.this.ek();
                    return;
                }
                zw zwVar = (zw) copyOnWriteArrayList.get(0);
                ix ixVar2 = ix.this;
                ixVar2.st.st(zwVar, ixVar2.k);
                ix.this.st(zwVar);
                ix.this.st.l();
            }
        }));
    }

    public void finalize() throws Throwable {
        super.finalize();
        com.byazt.zu.st.l(m(), 3);
    }

    @Override // com.byazt.uj.ax
    public void mi() {
    }

    @Override // com.byazt.uj.ax
    public void st(JSONObject jSONObject) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax() {
        if (this.l.hb() == 4) {
            mi.st(new lg("banner_express_register_download") { // from class: com.byazt.ksu.ix.3
                @Override // java.lang.Runnable
                public void run() {
                    if (ix.this.l.hb() == 4) {
                        ix ixVar = ix.this;
                        ixVar.m = dm.st(ixVar.ix, ixVar.l, ixVar.ek);
                        ix.this.m.ix();
                        ix ixVar2 = ix.this;
                        if (ixVar2.ix instanceof Activity) {
                            ixVar2.m.st((Activity) ix.this.ix);
                        }
                        if (ix.this.x != null) {
                            ((com.byazt.sn.st) ix.this.x.st(com.byazt.sn.st.class)).st(ix.this.m);
                        }
                        if (ix.this.c != null) {
                            ((com.byazt.sn.st) ix.this.c.st(com.byazt.sn.st.class)).st(ix.this.m);
                        }
                        ix ixVar3 = ix.this;
                        ixVar3.st(ixVar3.m, ix.this.dw);
                        ix.this.m.st();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ek() {
        ab abVar;
        if (this.p == null || !this.p.isShown() || (abVar = this.sl) == null) {
            return;
        }
        abVar.removeCallbacksAndMessages(null);
        this.sl.sendEmptyMessageDelayed(112201, this.t);
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public Map<String, Object> dm() {
        zw zwVar = this.l;
        if (zwVar != null) {
            return zwVar.hn();
        }
        return null;
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public void eb() {
        super.eb();
        mi.st(new Runnable() { // from class: com.byazt.ksu.ix.1
            @Override // java.lang.Runnable
            public void run() {
                st stVar = ix.this.st;
                if (stVar != null) {
                    stVar.k();
                }
            }
        });
        ab abVar = this.sl;
        if (abVar != null) {
            abVar.removeCallbacksAndMessages(null);
            this.sl = null;
        }
        zw zwVar = this.l;
        j.ix(zwVar != null ? zwVar.dm() : 0);
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public void k() {
        com.byazt.ld.ix ixVar = this.v;
        if (ixVar != null) {
            ixVar.st(this.st);
        }
        this.st.eb();
        k.st().st(this.l).st(1);
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public int l() {
        zw zwVar = this.l;
        if (zwVar == null) {
            return -1;
        }
        return zwVar.hb();
    }

    @Override // com.byazt.uj.ax
    public com.byazt.yq.eb lg() {
        return new com.byazt.za.l();
    }

    @Override // com.byazt.uj.ax
    public String m() {
        zw zwVar = this.l;
        if (zwVar != null) {
            return zwVar.st();
        }
        return null;
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public com.byazt.uj.k re() {
        zw zwVar = this.l;
        if (zwVar == null || zwVar.vc() == null) {
            return null;
        }
        this.l.vc().ix(this.ek);
        return new com.byazt.su.st(this.l.vc());
    }

    @Override // com.byazt.aji.ix
    public zw v() {
        return this.l;
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public int ix() {
        zw zwVar = this.l;
        if (zwVar == null) {
            return -1;
        }
        return zwVar.lx();
    }

    private void ix(Activity activity, com.byazt.pz.st stVar) {
        if (this.v == null) {
            com.byazt.ld.ix ixVar = new com.byazt.ld.ix(activity, this.l.vc(), this.ek, false, com.byazt.va.ix.st());
            this.v = ixVar;
            com.byazt.on.l.st(activity, this.l, ixVar);
        }
        com.byazt.ld.ix ixVar2 = this.v;
        if (ixVar2 != null) {
            ixVar2.st(this.st);
        }
        this.v.st(stVar);
        st stVar2 = this.st;
        if (stVar2 == null || stVar2.getCurView() == null) {
            return;
        }
        this.st.getCurView().setDislike(this.v);
    }

    public void st(Context context, zw zwVar, com.byazt.cy.ix ixVar) {
        if (context == null) {
            return;
        }
        this.st = new st(context, zwVar, ixVar);
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public View st() {
        k.st().st(this.l).st(1);
        return this.st;
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public void st(com.byazt.ob.ix ixVar) {
        com.byazt.aji.st st = com.byazt.aji.st.st(this, ixVar);
        this.eb = st;
        this.st.setExpressInteractionListener(st);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(zw zwVar) {
        Queue<Long> queue = this.e;
        if (queue == null || queue.size() <= 0 || zwVar == null) {
            return;
        }
        try {
            long longValue = this.e.poll().longValue();
            if (longValue > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append(SystemClock.elapsedRealtime() - longValue);
                String sb2 = sb.toString();
                com.byazt.zc.eb ebVar = new com.byazt.zc.eb(this.l, this.ek);
                ebVar.st(1.0f);
                com.byazt.zc.k.st(sb2, zwVar, this.ek, 15, ebVar.ix());
            }
        } catch (Exception e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public void st(com.byazt.ob.st stVar) {
        com.byazt.aji.st st = com.byazt.aji.st.st((com.byazt.uj.ax) this, stVar);
        this.eb = st;
        this.st.setExpressInteractionListener(st);
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public void st(com.byazt.pll.l lVar) {
        com.byazt.sv.st st = st.C0276st.st(lVar);
        this.re = st;
        ix.st stVar = this.dm;
        if (stVar != null) {
            stVar.st(st);
        }
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public void st(Activity activity, final com.byazt.pz.st stVar) {
        if (stVar == null || activity == null) {
            return;
        }
        com.byazt.pz.st stVar2 = new com.byazt.pz.st(null) { // from class: com.byazt.ksu.ix.2
            @Override // com.byazt.pz.st
            public void ix() {
                stVar.ix();
            }

            @Override // com.byazt.pz.st
            public void st(int i, String str, boolean z) {
                com.byazt.zu.st.l(ix.this.m(), 1);
                stVar.st(i, str, z);
            }

            @Override // com.byazt.pz.st
            public void st() {
                stVar.st();
            }
        };
        this.ax = stVar2;
        ix(activity, stVar2);
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.dm
    public void ix(Double d) {
        this.iy = d;
    }

    @Override // com.byazt.uj.ax
    public void st(String str) {
        com.byazt.zc.k.ix(this.l, str);
    }

    @Override // com.byazt.aji.ix
    public void st(Dialog dialog) {
        if (dialog == null) {
            ax.l("dialog is null, please check");
            return;
        }
        st stVar = this.st;
        if (stVar == null || stVar.getCurView() == null) {
            return;
        }
        this.st.getCurView().setOuterDislike(dialog);
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public com.byazt.uj.mi st(Activity activity) {
        if (this.v == null) {
            ix(activity, (com.byazt.pz.st) null);
        }
        return this.v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(zw zwVar) {
        if (this.st.getNextView() == null || !this.st.ix()) {
            return;
        }
        st(this.st.getNextView(), zwVar.vc());
        this.i.set(false);
        st(this.st.getNextView(), zwVar, true);
    }

    private void st(NativeExpressView nativeExpressView, com.byazt.su.ix ixVar) {
        if (ixVar == null) {
            return;
        }
        if (this.ax != null) {
            this.v.st(ixVar);
            if (nativeExpressView != null) {
                nativeExpressView.setDislike(this.v);
            }
        }
        if (this.lg != null) {
            st(ixVar);
            if (nativeExpressView != null) {
                nativeExpressView.setOuterDislike(this.lg);
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void st(final NativeExpressView nativeExpressView, final zw zwVar, boolean z) {
        if (nativeExpressView == null || zwVar == null) {
            return;
        }
        this.dw = nativeExpressView;
        zw zwVar2 = this.l;
        if (zwVar2 != null) {
            j.ix(zwVar2.dm());
        }
        this.l = zwVar;
        nativeExpressView.setBackupListener(new com.byazt.ty.l() { // from class: com.byazt.ksu.ix.4
            @Override // com.byazt.ty.l
            public boolean st(ViewGroup viewGroup, int i) {
                try {
                    ((NativeExpressView) viewGroup).f();
                    BannerExpressBackupView bannerExpressBackupView = new BannerExpressBackupView(viewGroup.getContext());
                    ix ixVar = ix.this;
                    bannerExpressBackupView.st(ixVar.l, (NativeExpressView) viewGroup, ixVar.m);
                    bannerExpressBackupView.setDislikeInner(ix.this.v);
                    bannerExpressBackupView.setDislikeOuter(ix.this.lg);
                    ix ixVar2 = ix.this;
                    if (ixVar2.l != null) {
                        ixVar2.st(zwVar.vc());
                    }
                    ix.this.mi = new WeakReference<>(bannerExpressBackupView);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
        com.byazt.zc.k.st(zwVar);
        EmptyView st = st(nativeExpressView);
        if (st == null) {
            EmptyView emptyView = new EmptyView(this.ix, nativeExpressView, zwVar.pf());
            emptyView.setAdType(1);
            emptyView.st(this.l, this.ek);
            nativeExpressView.addView(emptyView);
            st = emptyView;
        }
        this.p = st;
        st.setCallback(new EmptyView.st() { // from class: com.byazt.ksu.ix.5
            @Override // com.byazt.hv.EmptyView.st
            public void ix() {
                if (ix.this.m != null) {
                    ix.this.m.l();
                }
                ix.this.ix(zwVar);
                ix.this.g.set(false);
                ix.this.jf.set(false);
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st(boolean z2) {
                String unused = ix.this.ek;
                if (ix.this.m != null) {
                    if (z2) {
                        ix.this.m.ix();
                    } else {
                        com.byazt.sv.l unused2 = ix.this.m;
                    }
                }
                if (z2) {
                    ix.this.ek();
                } else {
                    ix.this.e();
                }
                ix.this.st(z2, zwVar);
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st() {
                ix.this.ax();
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st(View view, Map<String, Object> map) {
                if (ix.this.e != null) {
                    ix.this.e.offer(Long.valueOf(SystemClock.elapsedRealtime()));
                }
                Map st2 = ix.this.st(nativeExpressView, zwVar);
                if (map != null && map.containsKey("show_send_type")) {
                    st2.put("show_send_type", map.get("show_send_type"));
                }
                st2.put("is_repeat", Boolean.valueOf(ix.this.i.get()));
                ix.this.g.set(true);
                if (!ix.this.jf.get()) {
                    ix.this.jf.set(true);
                    com.byazt.zc.k.st(zwVar, ix.this.ek, (Map<String, Object>) st2, ix.this.iy);
                    com.byazt.bq.st.st().k();
                    zw zwVar3 = zwVar;
                    j.st(zwVar3 != null ? zwVar3.dm() : 0);
                }
                boolean af = jf.ix().af();
                ix ixVar = ix.this;
                if (ixVar.eb != null && (!ixVar.i.getAndSet(true) || af)) {
                    ix.this.eb.ix(view, zwVar.hb());
                    if (zwVar.l() && zwVar.ps() != null) {
                        com.byazt.bv.st.st().st(ix.this.ix, zwVar.ps().ix());
                    }
                }
                ix.this.ek();
                st stVar = ix.this.st;
                if (stVar == null || stVar.getCurView() == null) {
                    return;
                }
                ix.this.st.getCurView().iy();
                ix.this.st.getCurView().ek();
            }
        });
        re reVar = new re(this.ix, zwVar, this.ek, 2);
        this.x = reVar;
        final com.byazt.cbt.l lVar = (com.byazt.cbt.l) reVar.st(com.byazt.cbt.l.class);
        final EmptyView emptyView2 = st;
        lVar.st(new l.st() { // from class: com.byazt.ksu.ix.6
            @Override // com.byazt.cbt.l.st
            public boolean st() {
                lVar.st(emptyView2);
                lVar.st(ix.this.st(nativeExpressView, zwVar));
                lVar.st(ix.this.ek);
                lVar.st(ix.this.iy);
                return ix.this.g.get();
            }
        });
        this.x.st(nativeExpressView);
        ((com.byazt.sn.st) this.x.st(com.byazt.sn.st.class)).st(this);
        nativeExpressView.setClickListener(this.x);
        eb ebVar = new eb(this.ix, zwVar, this.ek, 2);
        this.c = ebVar;
        final com.byazt.cbt.l lVar2 = (com.byazt.cbt.l) ebVar.st(com.byazt.cbt.l.class);
        lVar2.st(new l.st() { // from class: com.byazt.ksu.ix.7
            @Override // com.byazt.cbt.l.st
            public boolean st() {
                lVar2.st(emptyView2);
                lVar2.st(ix.this.st(nativeExpressView, zwVar));
                lVar2.st(ix.this.ek);
                lVar2.st(ix.this.iy);
                return ix.this.g.get();
            }
        });
        this.c.st(nativeExpressView);
        ((com.byazt.sn.st) this.c.st(com.byazt.sn.st.class)).st(this);
        nativeExpressView.setClickCreativeListener(this.c);
        if (!this.gi) {
            st.setNeedCheckingShow(true);
        }
        if (z) {
            ax();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> st(NativeExpressView nativeExpressView, zw zwVar) {
        HashMap hashMap = new HashMap();
        dw.st(hashMap, this.l, nativeExpressView);
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.sv.l lVar, NativeExpressView nativeExpressView) {
        String str;
        if (lVar == null || nativeExpressView == null) {
            return;
        }
        zw zwVar = this.l;
        if (zwVar != null) {
            str = zwVar.yj();
        } else {
            str = "";
        }
        ix.st stVar = new ix.st(this.re, str);
        this.dm = stVar;
        lVar.st(stVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(boolean z, zw zwVar) {
        Queue<Long> queue = this.e;
        if (queue == null) {
            return;
        }
        try {
            if (z) {
                queue.offer(Long.valueOf(SystemClock.elapsedRealtime()));
                return;
            }
            if (queue.size() > 0) {
                long longValue = this.e.poll().longValue();
                StringBuilder sb = new StringBuilder();
                sb.append(SystemClock.elapsedRealtime() - longValue);
                String sb2 = sb.toString();
                com.byazt.zc.eb ebVar = new com.byazt.zc.eb(this.l, this.ek);
                ebVar.st(1.0f);
                com.byazt.zc.k.st(sb2, zwVar, this.ek, 13, ebVar.ix());
            }
        } catch (Exception e) {
            ax.st(e);
        }
    }

    private EmptyView st(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            try {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof EmptyView) {
                    return (EmptyView) childAt;
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r4 > 120000) goto L6;
     */
    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(int r4) {
        /*
            r3 = this;
            if (r4 > 0) goto L3
            return
        L3:
            java.lang.String r0 = "slide_banner_ad"
            r3.ek = r0
            com.byazt.ksu.st r0 = r3.st
            com.byazt.aji.NativeExpressView r0 = r0.getCurView()
            com.byazt.tmb.zw r1 = r3.l
            r2 = 0
            r3.st(r0, r1, r2)
            com.byazt.ksu.st r0 = r3.st
            r1 = 1000(0x3e8, float:1.401E-42)
            r0.setDuration(r1)
            r0 = 30000(0x7530, float:4.2039E-41)
            if (r4 >= r0) goto L20
        L1e:
            r4 = r0
            goto L26
        L20:
            r0 = 120000(0x1d4c0, float:1.68156E-40)
            if (r4 <= r0) goto L26
            goto L1e
        L26:
            r3.t = r4
            com.byazt.hd.ab r4 = new com.byazt.hd.ab
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r4.<init>(r0, r3)
            r3.sl = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ksu.ix.st(int):void");
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        if (message.what == 112201 && this.p != null && this.p.isShown()) {
            iy();
        }
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.dm
    public void st(Double d) {
        if (this.f) {
            return;
        }
        mp.st(this.l, d);
        this.f = true;
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.dm
    public void st(Double d, String str, String str2) {
        if (this.q) {
            return;
        }
        mp.st(this.l, d, str, str2);
        this.q = true;
    }
}
