package com.byazt.wb;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.aji.NativeExpressVideoView;
import com.byazt.aji.NativeExpressView;
import com.byazt.aji.SplashExpressBackupView;
import com.byazt.aji.dw;
import com.byazt.aji.eb;
import com.byazt.aji.re;
import com.byazt.bs.ix;
import com.byazt.fq.TsView;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.r.l;
import com.byazt.tmb.a;
import com.byazt.tmb.aa;
import com.byazt.tmb.ez;
import com.byazt.tmb.gi;
import com.byazt.tmb.m;
import com.byazt.tmb.t;
import com.byazt.tmb.tf;
import com.byazt.tmb.uj;
import com.byazt.tmb.x;
import com.byazt.tmb.zw;
import com.byazt.wb.SlideInterceptView;
import com.byazt.wb.st;
import com.byazt.wy.st;
import com.byazt.xo.lg;
import com.byazt.xo.mi;
import com.byazt.zk.k;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 256, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends st implements l.k, l.InterfaceC0262l, st.ix, st.InterfaceC0307st {

    /* renamed from: a, reason: collision with root package name */
    public SlideInterceptView f3813a;
    public volatile eb an;
    public com.byazt.qe.eb b;
    public String gu;
    public volatile re ja;
    public WeakReference<ViewGroup> jz;
    public int rt;
    public Context tp;
    public NativeExpressView uh;
    public com.byazt.cy.ix zw;
    public final AtomicBoolean oj = new AtomicBoolean(false);
    public final SlideInterceptView.st nh = new SlideInterceptView.st() { // from class: com.byazt.wb.ix.1
        @Override // com.byazt.wb.SlideInterceptView.st
        public void st(View view, m mVar) {
            if (ix.this.eb != null) {
                ix.this.eb.st(view, mVar);
            }
            ix.this.e();
        }
    };

    public ix(Context context, com.byazt.cy.ix ixVar, String str, int i, com.byazt.xo.l lVar, k<lg, mi> kVar, com.byazt.yd.st stVar) {
        if (lVar != null) {
            this.ix = lVar.ix();
            st(lVar.ix(), lVar.mi());
        }
        this.tp = context;
        this.zw = ixVar;
        this.gu = str;
        this.rt = i;
        this.mi = this;
        st(lVar, kVar, stVar);
        ix(kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        NativeExpressView nativeExpressView = this.uh;
        if (nativeExpressView == null) {
            return;
        }
        nativeExpressView.ix(this.sl, 0);
        this.uh.setDynamicSkipListener(new com.byazt.bs.l() { // from class: com.byazt.wb.ix.7
            @Override // com.byazt.bs.l
            public void st() {
                ix.this.v();
            }
        });
        ((st) this).st.ix();
        com.byazt.bs.ix ixVar = new com.byazt.bs.ix();
        this.j = ixVar;
        ixVar.st(this.sl);
        this.j.st(new ix.st() { // from class: com.byazt.wb.ix.8
            @Override // com.byazt.bs.ix.st
            public void st() {
                ix.this.ax();
            }

            @Override // com.byazt.bs.ix.st
            public void st(int i) {
                if (ix.this.uh != null) {
                    ix.this.uh.ix(ix.this.sl, i);
                }
            }
        });
        if (this.ut.get()) {
            this.j.ix();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dw() {
        this.b = new com.byazt.qe.eb(this.ix, new com.byazt.qe.st() { // from class: com.byazt.wb.ix.9
            @Override // com.byazt.aji.v
            public void eb() {
            }

            @Override // com.byazt.aji.v
            public int ix() {
                return 0;
            }

            @Override // com.byazt.aji.v
            public void k() {
            }

            @Override // com.byazt.aji.v
            public int l() {
                return 0;
            }

            @Override // com.byazt.aji.v
            public void setPauseFromExpressView(boolean z) {
            }

            @Override // com.byazt.aji.v
            public long st() {
                return 0L;
            }

            @Override // com.byazt.aji.v
            public void ix(int i) {
            }

            @Override // com.byazt.aji.v
            public void k(int i) {
            }

            @Override // com.byazt.aji.v
            public void l(int i) {
            }

            @Override // com.byazt.aji.v
            public void st(float f) {
            }

            @Override // com.byazt.aji.v
            public void st(int i) {
            }

            @Override // com.byazt.aji.v
            public void st(int i, String str) {
            }

            @Override // com.byazt.aji.v
            public void st(zw zwVar) {
            }

            @Override // com.byazt.qe.st
            public void st(View view) {
                ix.this.q();
                ix ixVar = ix.this;
                com.byazt.wc.st stVar = ixVar.dm;
                if (stVar != null) {
                    stVar.ix(ixVar);
                }
                zw zwVar = ix.this.ix;
                com.byazt.qe.l.ix(zwVar, (t) gi.mi(zwVar), true, (JSONObject) null);
            }

            @Override // com.byazt.qe.st
            public void st(View view, int i, com.byazt.xf.l lVar, uj ujVar) {
                if (ix.this.uh != null) {
                    ix.this.uh.st(view, i, lVar, -1);
                }
                com.byazt.qe.l.st(ix.this.ix, (t) ujVar, false, (JSONObject) null, lVar instanceof x ? ((x) lVar).st().optBoolean("isLottieInternalClick", false) : false);
                ix.this.e();
            }

            @Override // com.byazt.qe.st
            public void st(View view, int i, com.byazt.xf.l lVar, int i2) {
                if (ix.this.uh != null) {
                    ix.this.uh.st(view, i, lVar, i2);
                }
                ix.this.e();
            }

            @Override // com.byazt.qe.st
            public void st(ViewGroup viewGroup) {
                if (gi.dm(ix.this.ix).v()) {
                    TextView textView = new TextView(ix.this.tp);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                    textView.setTextSize(1, 20.0f);
                    int l = tp.l(jf.getContext(), 80.0f);
                    textView.setText("跳转至详情页或第三方应用");
                    layoutParams.bottomMargin = l;
                    int i = l / 3;
                    layoutParams.leftMargin = i;
                    layoutParams.rightMargin = i;
                    layoutParams.gravity = 81;
                    textView.setTextColor(-1);
                    int i2 = l / 6;
                    textView.setPadding(0, i2, 0, i2);
                    textView.setGravity(17);
                    textView.setLayoutParams(layoutParams);
                    textView.setClickable(true);
                    textView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.wb.ix.9.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            if (ix.this.uh != null) {
                                ix.this.uh.st(view, 2, new x.st().st(), -1);
                            }
                        }
                    });
                    textView.bringToFront();
                    viewGroup.addView(textView);
                }
            }
        });
    }

    private void i() {
        if (this.ix.br() == 2) {
            this.uh = new NativeExpressVideoView(true, this.tp, this.ix, this.zw, this.gu);
        } else {
            this.uh = new NativeExpressVideoView(false, this.tp, this.ix, this.zw, this.gu);
        }
        if (this.uh.getVideoController() instanceof com.byazt.sq.k) {
            this.wy = (com.byazt.sq.k) this.uh.getVideoController();
        }
        this.uh.setVideoAdListener(this);
        this.uh.setVideoAdInteractionListener(this);
    }

    private void jf() {
        if (this.ix.br() == 2) {
            this.uh = new NativeExpressView(true, this.tp, this.ix, this.zw, this.gu, true);
        } else {
            this.uh = new NativeExpressView(false, this.tp, this.ix, this.zw, this.gu, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        final aa u = this.ix.u();
        if (u == null || ((st) this).st == null) {
            return;
        }
        if ((this.by.get() != 1 || u.iy() == 1) && u.e() > 0.0f) {
            ((st) this).st.postDelayed(new Runnable() { // from class: com.byazt.wb.ix.5
                @Override // java.lang.Runnable
                public void run() {
                    View rootView = ((st) ix.this).st.getRootView();
                    if (rootView instanceof FrameLayout) {
                        ViewGroup viewGroup = (ViewGroup) rootView;
                        int height = ((st) ix.this).st.getHeight();
                        int lg = tp.lg(ix.this.tp);
                        if (u.e() >= 1.0f) {
                            float f = lg;
                            if (height <= u.e() * f && !ix.this.v) {
                                int c = u.g() == 1 ? lg - height : u.c() > 0.0f ? (int) (f * u.c()) : 0;
                                ix.this.f3813a = new SlideInterceptView(ix.this.tp, u, ix.this.nh);
                                if (c <= 0) {
                                    c = -1;
                                }
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, c);
                                layoutParams.gravity = 80;
                                viewGroup.addView(ix.this.f3813a, layoutParams);
                            }
                        }
                    }
                }
            }, u.jf());
        }
    }

    private void x() {
        if (this.vr > 0) {
            return;
        }
        if (this.y == 1) {
            this.vr = 1;
        } else {
            this.vr = 2;
        }
    }

    @Override // com.byazt.wy.st.InterfaceC0307st
    public boolean ab() {
        return false;
    }

    @Override // com.byazt.wb.st
    public void e() {
        try {
            SlideInterceptView slideInterceptView = this.f3813a;
            if (slideInterceptView == null) {
                return;
            }
            slideInterceptView.st();
            if (((ViewGroup) this.f3813a.getParent()) == null) {
                return;
            }
            this.f3813a.post(new Runnable() { // from class: com.byazt.wb.ix.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ViewGroup viewGroup = (ViewGroup) ix.this.f3813a.getParent();
                        if (viewGroup == null) {
                            return;
                        }
                        viewGroup.removeView(ix.this.f3813a);
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        ix(3);
    }

    public void g() {
        NativeExpressView nativeExpressView = this.uh;
        if (nativeExpressView == null) {
            return;
        }
        nativeExpressView.dm(this.rt);
        this.uh.e();
    }

    @Override // com.byazt.wy.st.InterfaceC0307st
    public com.byazt.wy.st mp() {
        NativeExpressView nativeExpressView;
        com.byazt.wy.st stVar = new com.byazt.wy.st();
        l lVar = this.wy;
        if (lVar == null && (nativeExpressView = this.uh) != null) {
            lVar = nativeExpressView.getVideoController();
        }
        if (lVar != null) {
            stVar.mi = lVar.v();
            stVar.st = lVar.g();
            stVar.dm = lVar.q();
        }
        return stVar;
    }

    @Override // com.byazt.r.l.k
    public void p_() {
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void q_() {
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void r_() {
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void s_() {
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void st(long j, long j2) {
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void t_() {
        ix(1);
        this.p = false;
        com.byazt.zc.k.ix(this.e, this.ix);
        com.byazt.wc.st stVar = this.dm;
        if (stVar != null) {
            this.v = true;
            stVar.st(this, 4);
            l(false);
        }
        ek();
    }

    @Override // com.byazt.wb.st.ix
    public void w_() {
        zw zwVar = this.ix;
        if (zwVar == null || this.q == null) {
            return;
        }
        if (a.st(zwVar) == 2) {
            if (this.oj.get()) {
                NativeExpressView nativeExpressView = this.uh;
                if (nativeExpressView != null) {
                    nativeExpressView.ek();
                    dw.st(this.q, this.ix, this.uh);
                }
                this.q.put("splash_show_type", 3);
            }
        } else if (this.z) {
            if (TextUtils.isEmpty(ez.st(this.ix))) {
                this.q.put("splash_show_type", 2);
            }
            this.q.put("splash_show_type", 1);
        } else {
            this.q.put("splash_show_type", 0);
        }
        st(this.ix);
    }

    private void ix(final k<lg, mi> kVar) {
        try {
            com.byazt.fq.eb.st(new Runnable() { // from class: com.byazt.wb.ix.2
                @Override // java.lang.Runnable
                public void run() {
                    System.currentTimeMillis();
                    ix.this.st(kVar);
                    ix.this.dw();
                    System.currentTimeMillis();
                }
            });
        } catch (Throwable th) {
            ax.k("splrender", th.getMessage());
        }
    }

    public void l(int i) {
        this.rt = i;
    }

    @Override // com.byazt.wb.st, com.byazt.fq.TsView.st
    public void m() {
        super.m();
        NativeExpressView nativeExpressView = this.uh;
        if (nativeExpressView != null) {
            nativeExpressView.sl();
        }
        this.uh = null;
        this.mi = null;
        this.re = null;
        Map<String, Object> map = this.m;
        if (map != null) {
            map.clear();
        }
        com.byazt.qe.eb ebVar = this.b;
        if (ebVar != null) {
            ebVar.ix();
        }
        e();
        l(false);
        ek();
    }

    private void l(final k<lg, mi> kVar) {
        if (kVar == null || this.ix == null) {
            return;
        }
        if (this.z) {
            this.jf = true;
            i();
        } else {
            this.jf = false;
            jf();
        }
        mi miVar = this.c;
        if (miVar != null) {
            miVar.st(this);
        }
        NativeExpressView nativeExpressView = this.uh;
        if (nativeExpressView == null) {
            this.c.ix(3);
            this.c.st("no render express");
            kVar.st(this.c);
        } else {
            nativeExpressView.setBackupListener(new com.byazt.ty.l() { // from class: com.byazt.wb.ix.3
                @Override // com.byazt.ty.l
                public boolean st(ViewGroup viewGroup, int i) {
                    try {
                        SplashExpressBackupView splashExpressBackupView = new SplashExpressBackupView(ix.this.tp);
                        ix ixVar = ix.this;
                        splashExpressBackupView.st(ixVar.qj, ixVar.ix, (NativeExpressView) viewGroup);
                        if (splashExpressBackupView.getVideoController() instanceof com.byazt.sq.k) {
                            ix.this.wy = (com.byazt.sq.k) splashExpressBackupView.getVideoController();
                        }
                        splashExpressBackupView.setVideoAdListener(ix.this);
                        ix.this.t();
                        TsView tsView = ((st) ix.this).st;
                        if (tsView == null) {
                            return true;
                        }
                        tsView.st();
                        return true;
                    } catch (Exception unused) {
                        return false;
                    }
                }
            });
            this.t = 3;
            this.uh.setExpressInteractionListener(new com.byazt.aji.st() { // from class: com.byazt.wb.ix.4
                @Override // com.byazt.aji.st
                public void st(View view, int i) {
                    ix.this.q();
                    ix ixVar = ix.this;
                    com.byazt.zc.k.ix(ixVar.e, ixVar.ix);
                    ix ixVar2 = ix.this;
                    com.byazt.wc.st stVar = ixVar2.dm;
                    if (stVar != null) {
                        stVar.ix(ixVar2);
                    }
                    ix.this.sl();
                    ix.this.e();
                }

                @Override // com.byazt.aji.st
                public void st(View view, final String str, int i) {
                    final Runnable runnable = new Runnable() { // from class: com.byazt.wb.ix.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ax.k("splash", "onRenderFail:" + str);
                                ix.this.c.ix(3);
                                ix.this.c.st("render splash express fail");
                                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                kVar.st(ix.this.c);
                            } catch (Throwable th) {
                                ax.st(th);
                            }
                        }
                    };
                    com.byazt.fq.eb.st(new Runnable() { // from class: com.byazt.wb.ix.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            com.byazt.nf.mi.st(runnable);
                        }
                    });
                }

                @Override // com.byazt.aji.st
                public void st(final View view, final float f, final float f2) {
                    com.byazt.uk.st.st("Splash_FullLink", "CSJSplashExpressRender- onRenderSuccess");
                    final Runnable runnable = new Runnable() { // from class: com.byazt.wb.ix.4.3
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                com.byazt.uk.st.st("Splash_FullLink", "CSJSplashExpressRender- runOnUiThread - onRenderSuccess");
                                if (view == null || f <= 0.0f || f2 <= 0.0f) {
                                    ix.this.c.ix(3);
                                    ix.this.c.st("render splash view error");
                                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                    kVar.st(ix.this.c);
                                    return;
                                }
                                lg lgVar = new lg(ix.this.mp.get(), ix.this);
                                boolean g = ix.this.uh.g();
                                if (ix.this.uh != null && !g) {
                                    ((st) ix.this).st.setComplianceBarVisibility(8);
                                }
                                lgVar.st(g);
                                ix.this.by.set(g ? 1 : 2);
                                ix.this.dw.set(true);
                                ix ixVar = ix.this;
                                ((st) ixVar).st.setExpressView(ixVar.uh);
                                ix.this.oj.set(true);
                                if (ix.this.gi.get()) {
                                    ix ixVar2 = ix.this;
                                    ixVar2.st((WeakReference<ViewGroup>) ixVar2.jz);
                                    ix.this.gi.set(false);
                                }
                                if (!ix.this.lg.get() && !g && tf.st(ix.this.ix)) {
                                    ix.this.c();
                                }
                                kVar.ix(lgVar);
                                ix.this.b.st(((st) ix.this).st.getEasyPlayableLayout(), ix.this.uh.getVideoContainer());
                                ix.this.p();
                            } catch (Throwable th) {
                                ax.st(th);
                                ax.k("splash", "onRenderFail:" + th.getMessage());
                            }
                        }
                    };
                    com.byazt.fq.eb.st(new Runnable() { // from class: com.byazt.wb.ix.4.4
                        @Override // java.lang.Runnable
                        public void run() {
                            com.byazt.nf.mi.st(runnable);
                        }
                    });
                }
            });
        }
    }

    public void st(com.byazt.xo.l lVar, k<lg, mi> kVar) {
        this.t = 3;
        l(kVar);
        g();
    }

    @Override // com.byazt.wb.st, com.byazt.uj.ix
    public void st(ViewGroup viewGroup) {
        f();
        if (viewGroup == null) {
            ax.k("splash", "展示开屏的容器不能为空");
            return;
        }
        x();
        WeakReference<ViewGroup> weakReference = new WeakReference<>(viewGroup);
        this.jz = weakReference;
        if (this.dw.get() && ((st) this).st != null) {
            st(weakReference);
        } else {
            this.gi.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(WeakReference<ViewGroup> weakReference) {
        ViewGroup viewGroup;
        if (weakReference == null || (viewGroup = weakReference.get()) == null) {
            return;
        }
        if (((st) this).st.getParent() != null) {
            ((ViewGroup) ((st) this).st.getParent()).removeView(((st) this).st);
        }
        viewGroup.addView(((st) this).st);
    }

    @Override // com.byazt.wb.st, com.byazt.uj.ix
    public View l() {
        if (this.vr == -1) {
            this.vr = 0;
        }
        return ((st) this).st;
    }

    private void st(zw zwVar) {
        if (this.uh == null || zwVar == null) {
            return;
        }
        Context context = this.tp;
        String str = this.gu;
        this.ja = new re(context, zwVar, str, uh.l(str));
        this.ja.st(this.uh);
        ((com.byazt.sn.st) this.ja.st(com.byazt.sn.st.class)).st(this.l);
        ((com.byazt.cbt.st) this.ja.st(com.byazt.cbt.st.class)).st(this.m);
        this.uh.setClickListener(this.ja);
        Context context2 = this.tp;
        String str2 = this.gu;
        this.an = new eb(context2, zwVar, str2, uh.l(str2));
        ((com.byazt.sn.st) this.an.st(com.byazt.sn.st.class)).st(this);
        this.an.st(this.uh);
        ((com.byazt.sn.st) this.an.st(com.byazt.sn.st.class)).st(this.l);
        ((com.byazt.cbt.st) this.an.st(com.byazt.cbt.st.class)).st(this.m);
        this.uh.setClickCreativeListener(this.an);
        if (this.l != null) {
            this.l.st(this);
        }
    }

    @Override // com.byazt.wb.st
    public void st(com.byazt.sv.l lVar) {
        super.st(lVar);
        if (this.ja != null) {
            ((com.byazt.sn.st) this.ja.st(com.byazt.sn.st.class)).st(lVar);
        }
        if (this.an != null) {
            ((com.byazt.sn.st) this.an.st(com.byazt.sn.st.class)).st(lVar);
        }
        if (this.l != null) {
            this.l.st(this);
        }
    }

    @Override // com.byazt.r.l.k
    public void st(int i, int i2) {
        this.p = false;
    }
}
