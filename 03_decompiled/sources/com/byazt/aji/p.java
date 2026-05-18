package com.byazt.aji;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.byazt.aji.ix;
import com.byazt.cbt.l;
import com.byazt.hv.EmptyView;
import com.byazt.hv.vr;
import com.byazt.iv.j;
import com.byazt.iv.mp;
import com.byazt.iv.uh;
import com.byazt.sv.st;
import com.byazt.tmb.uj;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 180})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class p extends ix {
    public boolean c;
    public final com.byazt.zc.eb dw;
    public WeakReference<t> eb;
    public re f;
    public int gi;
    public final com.byazt.qe.eb i;
    public final Context ix;
    public final FrameLayout jf;
    public zw l;
    public com.byazt.ld.ix m;
    public com.byazt.sv.st mi;
    public eb q;
    public st re;
    public NativeExpressView st;
    public com.byazt.sv.l v;
    public EmptyView x;
    public String k = "embeded_ad";
    public Double sl = null;
    public boolean t = false;
    public boolean ax = false;
    public AtomicBoolean ek = new AtomicBoolean(false);
    public AtomicBoolean e = new AtomicBoolean(false);
    public AtomicBoolean iy = new AtomicBoolean(false);
    public volatile boolean g = false;
    public final ViewGroup p = new FrameLayout(com.byazt.hv.jf.getContext());
    public final st qj = new st() { // from class: com.byazt.aji.p.1
        @Override // com.byazt.aji.st
        public void ix(View view, int i) {
            boolean af = com.byazt.hv.jf.ix().af();
            if (p.this.re != null && (!p.this.iy.getAndSet(true) || af)) {
                p.this.re.ix(p.this.p, i);
                com.byazt.tmb.iy ps = p.this.l.ps();
                if (p.this.l.l() && ps != null) {
                    com.byazt.bv.st.st().st(p.this.ix, ps.ix());
                }
            }
            if (p.this.i == null || p.this.i.st() == null) {
                return;
            }
            p.this.i.st().k();
        }

        @Override // com.byazt.aji.st
        public void st(View view, int i) {
            if (p.this.re != null) {
                p.this.re.st(p.this.p, i);
            }
        }

        @Override // com.byazt.aji.st
        public void st(View view, String str, int i) {
            if (p.this.re != null) {
                p.this.re.st(p.this.p, str, i);
            }
        }

        @Override // com.byazt.aji.st
        public void st(View view, float f, float f2) {
            p pVar = p.this;
            if (pVar.st != null && pVar.i != null) {
                p pVar2 = p.this;
                pVar2.st.setEasyPlayableSender(pVar2.i.st());
                p.this.i.st(p.this.st.getEasyPlayableLayout(), p.this.st.getVideoContainer());
            }
            p.this.p.removeAllViews();
            p.this.p.addView(view);
            p.this.p.addView(p.this.jf, new FrameLayout.LayoutParams((int) f, (int) f2));
            if (p.this.re != null) {
                p.this.re.st(p.this.p, f, f2);
            }
        }
    };

    public p(Context context, final zw zwVar, com.byazt.cy.ix ixVar, int i) {
        this.c = false;
        this.gi = 5;
        this.gi = i;
        this.ix = context;
        this.l = zwVar;
        this.c = com.byazt.hv.jf.ix().td() || com.byazt.hv.jf.ix().tv();
        com.byazt.zu.st.st(zwVar, ixVar, i, m());
        st(context, zwVar, ixVar);
        this.jf = new FrameLayout(context);
        this.dw = new com.byazt.zc.eb(this.l, this.k);
        this.i = new com.byazt.qe.eb(zwVar, new com.byazt.qe.st() { // from class: com.byazt.aji.p.2
            @Override // com.byazt.aji.v
            public void eb() {
                NativeExpressView nativeExpressView = p.this.st;
                if (nativeExpressView != null) {
                    nativeExpressView.eb();
                }
            }

            @Override // com.byazt.aji.v
            public int ix() {
                NativeExpressView nativeExpressView = p.this.st;
                if (nativeExpressView != null) {
                    return nativeExpressView.ix();
                }
                return 0;
            }

            @Override // com.byazt.aji.v
            public void k(int i2) {
            }

            @Override // com.byazt.aji.v
            public int l() {
                NativeExpressView nativeExpressView = p.this.st;
                if (nativeExpressView != null) {
                    return nativeExpressView.l();
                }
                return 0;
            }

            @Override // com.byazt.aji.v
            public void setPauseFromExpressView(boolean z) {
                NativeExpressView nativeExpressView = p.this.st;
                if (nativeExpressView != null) {
                    nativeExpressView.setPauseFromExpressView(z);
                }
            }

            @Override // com.byazt.qe.st
            public void st(ViewGroup viewGroup) {
            }

            @Override // com.byazt.aji.v
            public void k() {
                NativeExpressView nativeExpressView = p.this.st;
                if (nativeExpressView != null) {
                    nativeExpressView.k();
                }
            }

            @Override // com.byazt.aji.v
            public void st(zw zwVar2) {
            }

            @Override // com.byazt.aji.v
            public void ix(int i2) {
                NativeExpressView nativeExpressView = p.this.st;
                if (nativeExpressView != null) {
                    nativeExpressView.ix(i2);
                }
            }

            @Override // com.byazt.aji.v
            public void l(int i2) {
                NativeExpressView nativeExpressView = p.this.st;
                if (nativeExpressView != null) {
                    nativeExpressView.l(i2);
                }
            }

            @Override // com.byazt.aji.v
            public void st(int i2) {
                NativeExpressView nativeExpressView = p.this.st;
                if (nativeExpressView != null) {
                    nativeExpressView.st(i2);
                }
            }

            @Override // com.byazt.aji.v
            public long st() {
                NativeExpressView nativeExpressView = p.this.st;
                if (nativeExpressView != null) {
                    return nativeExpressView.st();
                }
                return 0L;
            }

            @Override // com.byazt.aji.v
            public void st(int i2, String str) {
                NativeExpressView nativeExpressView = p.this.st;
                if (nativeExpressView != null) {
                    nativeExpressView.st(i2, str);
                }
            }

            @Override // com.byazt.aji.v
            public void st(float f) {
                NativeExpressView nativeExpressView = p.this.st;
                if (nativeExpressView != null) {
                    nativeExpressView.st(f);
                }
            }

            @Override // com.byazt.qe.st
            public void st(View view) {
                p.this.qj.st(view, zwVar.hb());
                zw zwVar2 = zwVar;
                com.byazt.qe.l.ix(zwVar2, (com.byazt.tmb.t) com.byazt.tmb.gi.mi(zwVar2), true, (JSONObject) null);
            }

            @Override // com.byazt.qe.st
            public void st(View view, int i2, com.byazt.xf.l lVar, uj ujVar) {
                NativeExpressView nativeExpressView = p.this.st;
                if (nativeExpressView != null) {
                    nativeExpressView.st(view, i2, lVar, -1);
                }
                com.byazt.qe.l.st(zwVar, (com.byazt.tmb.t) ujVar, false, (JSONObject) null, lVar instanceof com.byazt.tmb.x ? ((com.byazt.tmb.x) lVar).st().optBoolean("isLottieInternalClick", false) : false);
            }

            @Override // com.byazt.qe.st
            public void st(View view, int i2, com.byazt.xf.l lVar, int i3) {
                NativeExpressView nativeExpressView = p.this.st;
                if (nativeExpressView != null) {
                    nativeExpressView.st(view, i2, lVar, i3);
                }
            }
        });
    }

    public void finalize() throws Throwable {
        super.finalize();
        com.byazt.zu.st.l(m(), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax() {
        if (!this.g) {
            this.g = true;
            if (this.l.hb() == 4) {
                com.byazt.nf.mi.st(new com.byazt.id.lg("native_register_download") { // from class: com.byazt.aji.p.4
                    @Override // java.lang.Runnable
                    public void run() {
                        p pVar = p.this;
                        pVar.v = com.byazt.ln.dm.st(pVar.ix, pVar.l, pVar.k);
                        if (p.this.f != null) {
                            ((com.byazt.sn.st) p.this.f.st(com.byazt.sn.st.class)).st(p.this.v);
                        }
                        if (p.this.q != null) {
                            ((com.byazt.sn.st) p.this.q.st(com.byazt.sn.st.class)).st(p.this.v);
                        }
                        p pVar2 = p.this;
                        if (pVar2.ix instanceof Activity) {
                            pVar2.v.st((Activity) p.this.ix);
                        }
                        p pVar3 = p.this;
                        pVar3.st(pVar3.v, p.this.st);
                        p.this.v.st();
                        p.this.v.st(p.this.dm);
                    }
                });
                return;
            }
            return;
        }
        if (this.v != null) {
            re reVar = this.f;
            if (reVar != null) {
                ((com.byazt.sn.st) reVar.st(com.byazt.sn.st.class)).st(this.v);
            }
            eb ebVar = this.q;
            if (ebVar != null) {
                ((com.byazt.sn.st) ebVar.st(com.byazt.sn.st.class)).st(this.v);
            }
            try {
                st(this.v, this.st);
                this.v.st();
                this.v.st(this.dm);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> ek() {
        HashMap hashMap = new HashMap();
        dw.st(hashMap, this.l, this.st);
        return hashMap;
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
        com.byazt.zu.st.l(m(), 2);
        NativeExpressView nativeExpressView = this.st;
        if (nativeExpressView != null) {
            nativeExpressView.sl();
        }
        this.dw.st(vr.ix(this.st), 16);
        com.byazt.sv.l lVar = this.v;
        if (lVar != null) {
            lVar.l();
        }
        com.byazt.qe.eb ebVar = this.i;
        if (ebVar != null) {
            ebVar.ix();
        }
        zw zwVar = this.l;
        j.ix(zwVar != null ? zwVar.dm() : 0);
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public int ix() {
        zw zwVar = this.l;
        if (zwVar == null) {
            return -1;
        }
        return zwVar.lx();
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public void k() {
        com.byazt.ld.ix ixVar = this.m;
        if (ixVar != null) {
            ixVar.st(this.st);
        }
        this.st.e();
        com.byazt.uk.k.st().st(this.l);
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

    @Override // com.byazt.uj.ax
    public void mi() {
        NativeExpressView nativeExpressView = this.st;
        if (nativeExpressView != null) {
            nativeExpressView.jf();
        }
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public com.byazt.uj.k re() {
        zw zwVar = this.l;
        if (zwVar == null || zwVar.vc() == null) {
            return null;
        }
        this.l.vc().ix(this.k);
        return new com.byazt.su.st(this.l.vc());
    }

    @Override // com.byazt.aji.ix
    public zw v() {
        return this.l;
    }

    private void ix(Activity activity, com.byazt.pz.st stVar) {
        if (this.m == null) {
            com.byazt.ld.ix ixVar = new com.byazt.ld.ix(activity, this.l.vc(), this.k, false, com.byazt.va.ix.st());
            this.m = ixVar;
            com.byazt.on.l.st(activity, this.l, ixVar);
        }
        com.byazt.ld.ix ixVar2 = this.m;
        if (ixVar2 != null) {
            ixVar2.st(this.st);
        }
        this.m.st(stVar);
        NativeExpressView nativeExpressView = this.st;
        if (nativeExpressView != null) {
            nativeExpressView.setDislike(this.m);
        }
    }

    public void st(Context context, zw zwVar, com.byazt.cy.ix ixVar) {
        NativeExpressView nativeExpressView = new NativeExpressView(context, zwVar, ixVar, this.k);
        this.st = nativeExpressView;
        this.p.addView(nativeExpressView);
        st(this.st, this.l);
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public View st() {
        com.byazt.uk.k.st().st(this.l);
        return this.p;
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public void st(com.byazt.ob.ix ixVar) {
        this.re = st.st(this, ixVar);
        this.st.setExpressInteractionListener(this.qj);
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public void st(com.byazt.ob.st stVar) {
        this.re = st.st((com.byazt.uj.ax) this, stVar);
        this.st.setExpressInteractionListener(this.qj);
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.dm
    public void ix(Double d) {
        this.sl = d;
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public void st(com.byazt.pll.l lVar) {
        com.byazt.sv.st st = st.C0276st.st(lVar);
        this.mi = st;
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
        ix(activity, new com.byazt.pz.st(null) { // from class: com.byazt.aji.p.3
            @Override // com.byazt.pz.st
            public void ix() {
                stVar.ix();
            }

            @Override // com.byazt.pz.st
            public void st(int i, String str, boolean z) {
                com.byazt.zu.st.l(p.this.m(), 1);
                stVar.st(i, str, z);
            }

            @Override // com.byazt.pz.st
            public void st() {
                stVar.st();
            }
        });
    }

    @Override // com.byazt.uj.ax
    public void st(String str) {
        com.byazt.zc.k.ix(this.l, str);
    }

    @Override // com.byazt.aji.ix
    public void st(Dialog dialog) {
        if (dialog == null) {
            com.byazt.hd.ax.l("dialog is null, please check");
            return;
        }
        NativeExpressView nativeExpressView = this.st;
        if (nativeExpressView != null) {
            nativeExpressView.setOuterDislike(dialog);
        }
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public com.byazt.uj.mi st(Activity activity) {
        if (this.m == null) {
            ix(activity, null);
        }
        return this.m;
    }

    @Override // com.byazt.uj.ax
    public void st(JSONObject jSONObject) {
        NativeExpressView nativeExpressView = this.st;
        if (nativeExpressView != null) {
            nativeExpressView.st(jSONObject);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void st(final NativeExpressView nativeExpressView, final zw zwVar) {
        this.l = zwVar;
        nativeExpressView.setBackupListener(new com.byazt.ty.l() { // from class: com.byazt.aji.p.5
            @Override // com.byazt.ty.l
            public boolean st(ViewGroup viewGroup, int i) {
                try {
                    ((NativeExpressView) viewGroup).f();
                    t tVar = new t(viewGroup.getContext());
                    com.byazt.hi.st.st(Integer.valueOf(zwVar.hashCode()), p.this);
                    p pVar = p.this;
                    tVar.st(pVar.l, (NativeExpressView) viewGroup, pVar.v);
                    tVar.setDislikeInner(p.this.m);
                    tVar.setDislikeOuter(p.this.lg);
                    p pVar2 = p.this;
                    zw zwVar2 = pVar2.l;
                    if (zwVar2 != null) {
                        pVar2.st(zwVar2.vc());
                    }
                    p.this.eb = new WeakReference<>(tVar);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
        com.byazt.zc.k.st(zwVar);
        EmptyView st = st(nativeExpressView);
        this.x = st;
        if (st == null) {
            EmptyView emptyView = new EmptyView(this.ix, nativeExpressView, zwVar != null ? zwVar.pf() : 1000);
            this.x = emptyView;
            emptyView.setAdType(this.gi);
            this.x.st(this.l, this.k);
            nativeExpressView.addView(this.x);
        }
        this.x.setCallback(new EmptyView.st() { // from class: com.byazt.aji.p.6
            @Override // com.byazt.hv.EmptyView.st
            public void ix() {
                WeakReference<Activity> st2;
                Activity activity;
                if (p.this.v != null) {
                    p.this.v.l();
                }
                p.this.dw.st(vr.ix(nativeExpressView), 15);
                p.this.ek.set(false);
                p.this.e.set(false);
                if (!uh.l(p.this.l) || (st2 = com.byazt.hv.dm.iy().k().st()) == null || (activity = st2.get()) == null) {
                    return;
                }
                com.byazt.yg.l.st().ix(activity.getWindow(), p.this.l, true);
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st(boolean z) {
                Activity activity;
                WeakReference<Activity> st2;
                Activity activity2;
                if (p.this.v != null) {
                    if (z) {
                        p.this.v.ix();
                    } else {
                        com.byazt.sv.l unused = p.this.v;
                    }
                }
                p.this.dw.st(vr.ix(nativeExpressView), z ? 12 : 13);
                if (uh.l(p.this.l)) {
                    if (!z) {
                        WeakReference<Activity> st3 = com.byazt.hv.dm.iy().k().st();
                        if (st3 == null || (activity = st3.get()) == null) {
                            return;
                        }
                        com.byazt.yg.l.st().ix((Context) activity, p.this.l, true);
                        return;
                    }
                    if (!uh.l(p.this.l) || (st2 = com.byazt.hv.dm.iy().k().st()) == null || (activity2 = st2.get()) == null) {
                        return;
                    }
                    com.byazt.yg.l st4 = com.byazt.yg.l.st();
                    Window window = activity2.getWindow();
                    zw zwVar2 = p.this.l;
                    st4.st(window, zwVar2, uh.c(zwVar2));
                }
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st() {
                WeakReference<Activity> st2;
                Activity activity;
                p.this.ax();
                p.this.dw.st(vr.ix(nativeExpressView), 14);
                if (!uh.l(p.this.l) || (st2 = com.byazt.hv.dm.iy().k().st()) == null || (activity = st2.get()) == null) {
                    return;
                }
                com.byazt.yg.l st3 = com.byazt.yg.l.st();
                Window window = activity.getWindow();
                zw zwVar2 = p.this.l;
                st3.st(window, zwVar2, uh.c(zwVar2));
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st(View view, Map<String, Object> map) {
                p.this.ax();
                p.this.dw.st(vr.ix(view), 11);
                Map ek = p.this.ek();
                ek.put("is_repeat", Boolean.valueOf(p.this.iy.get()));
                if (map != null && map.containsKey("show_send_type")) {
                    ek.put("show_send_type", map.get("show_send_type"));
                }
                ek.put("is_repeat", Boolean.valueOf(p.this.iy.get()));
                p.this.ek.set(true);
                if (!p.this.e.get()) {
                    p.this.e.set(true);
                    zw zwVar2 = zwVar;
                    p pVar = p.this;
                    com.byazt.zc.k.st(zwVar2, pVar.k, (Map<String, Object>) ek, pVar.sl);
                    com.byazt.bq.st.st().k();
                    zw zwVar3 = zwVar;
                    j.st(zwVar3 != null ? zwVar3.dm() : 0);
                }
                p.this.qj.ix(view, zwVar.hb());
                NativeExpressView nativeExpressView2 = p.this.st;
                if (nativeExpressView2 != null) {
                    nativeExpressView2.iy();
                    p.this.st.ek();
                }
            }
        });
        Context context = this.ix;
        String str = this.k;
        re reVar = new re(context, zwVar, str, uh.l(str));
        this.f = reVar;
        st((com.byazt.cbt.l) reVar.st(com.byazt.cbt.l.class));
        this.f.st(nativeExpressView);
        ((com.byazt.sn.st) this.f.st(com.byazt.sn.st.class)).st(this);
        this.st.setClickListener(this.f);
        Context context2 = this.ix;
        String str2 = this.k;
        eb ebVar = new eb(context2, zwVar, str2, uh.l(str2));
        this.q = ebVar;
        st((com.byazt.cbt.l) ebVar.st(com.byazt.cbt.l.class));
        this.q.st(nativeExpressView);
        ((com.byazt.sn.st) this.q.st(com.byazt.sn.st.class)).st(this);
        this.st.setClickCreativeListener(this.q);
        if (this.c) {
            return;
        }
        this.x.setNeedCheckingShow(true);
    }

    public void st(final com.byazt.cbt.l lVar) {
        lVar.st(new l.st() { // from class: com.byazt.aji.p.7
            @Override // com.byazt.cbt.l.st
            public boolean st() {
                lVar.st(p.this.x);
                lVar.st(p.this.ek());
                lVar.st(p.this.k);
                lVar.st(p.this.sl);
                return p.this.ek.get();
            }
        });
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
        ix.st stVar = new ix.st(this.mi, str);
        this.dm = stVar;
        lVar.st(stVar);
    }

    private EmptyView st(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.dm
    public void st(Double d) {
        if (this.t) {
            return;
        }
        mp.st(this.l, d);
        this.t = true;
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.dm
    public void st(Double d, String str, String str2) {
        if (this.ax) {
            return;
        }
        mp.st(this.l, d, str, str2);
        this.ax = true;
    }
}
