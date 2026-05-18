package com.byazt.aji;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.r.l;
import com.byazt.sq.NativeVideoTsView;
import com.byazt.swv.st;
import com.byazt.tmb.ez;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashSet;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 1250})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class NativeExpressVideoView extends NativeExpressView implements l.k, l.InterfaceC0262l, v {
    public long c;
    public com.byazt.ty.k dw;
    public boolean eb;
    public HashSet<String> gi;
    public boolean ix;
    public int k;
    public boolean l;
    public com.byazt.wy.st p;
    public int st;
    public long x;

    public NativeExpressVideoView(Context context, zw zwVar, com.byazt.cy.ix ixVar, String str) {
        super(context, zwVar, ixVar, str, true);
        this.st = 1;
        this.ix = false;
        this.l = true;
        this.eb = true;
        this.g = this.lg.er() == 1;
        t();
    }

    private void i() {
        ExpressVideoView expressVideoView;
        try {
            this.p = new com.byazt.wy.st();
            ExpressVideoView st = st(this.re, this.lg, this.mi);
            this.v = st;
            st.setNativeExpressVideoView(this);
            this.v.setAdCreativeClickListener(new NativeVideoTsView.st() { // from class: com.byazt.aji.NativeExpressVideoView.1
                @Override // com.byazt.sq.NativeVideoTsView.st
                public void st(View view, int i) {
                    st expressInteractionListener = NativeExpressVideoView.this.getExpressInteractionListener();
                    if (expressInteractionListener == null) {
                        return;
                    }
                    expressInteractionListener.st(view, i);
                }
            });
            boolean z = false;
            this.v.setShouldCheckNetChange(false);
            this.v.setControllerStatusCallBack(new NativeVideoTsView.k() { // from class: com.byazt.aji.NativeExpressVideoView.2
                @Override // com.byazt.sq.NativeVideoTsView.k
                public void st(boolean z2, long j, long j2, long j3, boolean z3, boolean z4) {
                    NativeExpressVideoView.this.p.st = z2;
                    NativeExpressVideoView.this.p.eb = j;
                    NativeExpressVideoView.this.p.re = j2;
                    NativeExpressVideoView.this.p.mi = j3;
                    NativeExpressVideoView.this.p.k = z3;
                    NativeExpressVideoView.this.p.dm = z4;
                }
            });
            this.v.setVideoAdLoadListener(this);
            this.v.setVideoAdInteractionListener(this);
            if ("embeded_ad".equals(this.mi)) {
                this.v.setIsAutoPlay(this.ix ? this.dm.eb() : this.l);
            } else if ("splash_ad".equals(this.mi)) {
                this.v.setIsAutoPlay(true);
            } else {
                this.v.setIsAutoPlay(this.l);
            }
            if (!"splash_ad".equals(this.mi)) {
                expressVideoView = this.v;
                if (this.lg.er() == 1) {
                }
                expressVideoView.setIsQuiet(z);
                this.v.l();
            }
            expressVideoView = this.v;
            z = true;
            expressVideoView.setIsQuiet(z);
            this.v.l();
        } catch (Exception e) {
            this.v = null;
            com.byazt.hd.ax.k("NativeExpressVideoView", "（dev ignore）ExpressVideoView-->print:" + e.toString());
        }
    }

    private void p() {
        ExpressVideoView expressVideoView;
        com.byazt.ty.k kVar = this.dw;
        if (((kVar instanceof com.byazt.lz.st) || (kVar instanceof com.byazt.qw.eb)) && (expressVideoView = this.v) != null) {
            expressVideoView.ix(true);
            if (this.v.A_()) {
                this.v.setPauseIcon(true);
                this.v.setVideoPlayStatus(2);
            } else {
                this.v.setVideoPlayStatus(3);
                this.v.setPauseIcon(false);
            }
            this.v.performClick();
            this.v.re();
        }
    }

    private void setShowAdInteractionView(boolean z) {
        ExpressVideoView expressVideoView = this.v;
        if (expressVideoView != null) {
            expressVideoView.setShowAdInteractionView(z);
        }
    }

    public void ax() {
        this.v.v();
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void dm() {
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void eb(int i) {
    }

    @Override // com.byazt.aji.NativeExpressView
    public com.byazt.r.l getVideoController() {
        ExpressVideoView expressVideoView = this.v;
        if (expressVideoView != null) {
            return expressVideoView.getVideoController();
        }
        return null;
    }

    public com.byazt.wy.st getVideoModel() {
        return this.p;
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void k(int i) {
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void l(int i) {
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void lg() {
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void m() {
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void mi() {
        super.mi();
    }

    @Override // com.byazt.aji.NativeExpressView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ExpressVideoView expressVideoView;
        int i;
        super.onAttachedToWindow();
        com.byazt.ty.k kVar = this.dw;
        if ((!(kVar instanceof com.byazt.lz.st) && !(kVar instanceof com.byazt.qw.eb)) || (expressVideoView = this.v) == null || (i = this.st) == 2 || i == 5) {
            return;
        }
        expressVideoView.setNeedNativeVideoPlayBtnVisible(true);
        this.v.z_();
        this.v.y_();
    }

    @Override // com.byazt.aji.NativeExpressView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        ExpressVideoView expressVideoView;
        ImageView imageView;
        super.onWindowFocusChanged(z);
        com.byazt.ty.k kVar = this.dw;
        if (((kVar instanceof com.byazt.lz.st) || (kVar instanceof com.byazt.qw.eb)) && (expressVideoView = this.v) != null && z && (imageView = expressVideoView.ix) != null && imageView.getVisibility() == 0) {
            this.v.ix.setVisibility(8);
        }
    }

    @Override // com.byazt.r.l.k
    public void p_() {
        l.k kVar = this.sl;
        if (kVar != null) {
            kVar.p_();
        }
        com.byazt.ty.k kVar2 = this.dw;
        if (kVar2 != null) {
            if (kVar2 instanceof com.byazt.lz.st) {
                ((com.byazt.lz.st) kVar2).eb();
            }
            com.byazt.ty.k kVar3 = this.dw;
            if (kVar3 instanceof com.byazt.qw.eb) {
                ((com.byazt.qw.eb) kVar3).t();
            }
        }
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void q_() {
        this.eb = false;
        l.InterfaceC0262l interfaceC0262l = this.t;
        if (interfaceC0262l != null) {
            interfaceC0262l.q_();
        }
        this.st = 2;
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void r_() {
        this.eb = false;
        l.InterfaceC0262l interfaceC0262l = this.t;
        if (interfaceC0262l != null) {
            interfaceC0262l.r_();
        }
        this.ek = true;
        this.st = 3;
    }

    public void re(int i) {
        int re = com.byazt.hv.jf.ix().re(i);
        if (3 == re) {
            this.ix = false;
            this.l = false;
        } else if (1 == re) {
            this.ix = false;
            this.l = com.byazt.hd.e.k(this.re);
        } else if (2 == re) {
            if (com.byazt.hd.e.eb(this.re) || com.byazt.hd.e.k(this.re) || com.byazt.hd.e.re(this.re)) {
                this.ix = false;
                this.l = true;
            }
        } else if (5 == re) {
            if (com.byazt.hd.e.k(this.re) || com.byazt.hd.e.re(this.re)) {
                this.ix = false;
                this.l = true;
            }
        } else if (4 == re) {
            this.ix = true;
        }
        if (!this.l) {
            this.st = 3;
        }
        com.byazt.hd.ax.st("NativeVideoAdView", "mIsAutoPlay=" + this.l + ",status=" + re);
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void s_() {
        this.eb = false;
        l.InterfaceC0262l interfaceC0262l = this.t;
        if (interfaceC0262l != null) {
            interfaceC0262l.s_();
        }
        this.ek = false;
        this.st = 2;
    }

    public void setCanInterruptVideoPlay(boolean z) {
        ExpressVideoView expressVideoView = this.v;
        if (expressVideoView != null) {
            expressVideoView.setCanInterruptVideoPlay(z);
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void setPauseFromExpressView(boolean z) {
    }

    @Override // com.byazt.aji.NativeExpressView
    public void sl() {
        super.sl();
        ExpressVideoView expressVideoView = this.v;
        if (expressVideoView != null) {
            expressVideoView.g();
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void st(float f) {
    }

    public void t() {
        this.ax = new FrameLayout(this.re);
        this.k = uh.sl(this.lg);
        this.gi = new HashSet<>();
        re(this.k);
        i();
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void t_() {
        this.eb = false;
        com.byazt.ty.k kVar = this.dw;
        if (kVar != null) {
            if (kVar instanceof com.byazt.lz.st) {
                ((com.byazt.lz.st) kVar).k();
            }
            com.byazt.ty.k kVar2 = this.dw;
            if (kVar2 instanceof com.byazt.qw.eb) {
                ((com.byazt.qw.eb) kVar2).sl();
            }
        }
        l.InterfaceC0262l interfaceC0262l = this.t;
        if (interfaceC0262l != null) {
            interfaceC0262l.t_();
        }
        this.st = 5;
        com.byazt.wy.st stVar = this.p;
        if (stVar != null) {
            stVar.st = true;
        }
    }

    @Override // com.byazt.aji.NativeExpressView
    public void ix(com.byazt.ty.k<? extends View> kVar, com.byazt.ty.ax axVar) {
        ExpressVideoView expressVideoView;
        this.dw = kVar;
        if ((kVar instanceof ek) && ((ek) kVar).D_() != null) {
            ((ek) this.dw).D_().st((v) this);
        }
        if (axVar != null && axVar.l()) {
            if ((axVar.ix() == 2 || axVar.ix() == 7) && (expressVideoView = this.v) != null) {
                expressVideoView.st(this.re, 25, ez.ix(this.lg));
            }
            st(axVar);
        }
        com.byazt.ty.k kVar2 = this.dw;
        if (kVar2 != null && (kVar2 instanceof com.byazt.lz.st)) {
            ((com.byazt.lz.st) kVar2).st(this.lg.er() == 1);
        }
        super.ix(kVar, axVar);
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void st(float f, float f2, float f3, float f4, int i) {
    }

    public ExpressVideoView st(Context context, zw zwVar, String str) {
        return new ExpressVideoView(context, zwVar, str, false);
    }

    private void st(final com.byazt.ty.ax axVar) {
        if (axVar == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ix(axVar);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.byazt.aji.NativeExpressVideoView.3
                @Override // java.lang.Runnable
                public void run() {
                    NativeExpressVideoView.this.ix(axVar);
                }
            });
        }
    }

    public NativeExpressVideoView(boolean z, Context context, zw zwVar, com.byazt.cy.ix ixVar, String str) {
        super(z, context, zwVar, ixVar, str, true);
        this.st = 1;
        this.ix = false;
        this.l = true;
        this.eb = true;
        this.g = this.lg.er() == 1;
        t();
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void st(boolean z) {
        super.st(z);
        this.g = z;
        this.v.ix(z, true);
        ExpressVideoView expressVideoView = this.v;
        if (expressVideoView != null && expressVideoView.getNativeVideoController() != null) {
            this.v.getNativeVideoController().ix(z);
        }
        com.byazt.ty.k kVar = this.dw;
        if (kVar == null || !(kVar instanceof com.byazt.lz.st)) {
            return;
        }
        ((com.byazt.lz.st) kVar).st(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(com.byazt.ty.ax axVar) {
        if (axVar == null) {
            return;
        }
        double re = axVar.re();
        double mi = axVar.mi();
        double dm = axVar.dm();
        double lg = axVar.lg();
        int l = tp.l(this.re, (float) re);
        int l2 = tp.l(this.re, (float) mi);
        int l3 = tp.l(this.re, (float) dm);
        int l4 = tp.l(this.re, (float) lg);
        float l5 = axVar.sl() > 0.0f ? tp.l(this.re, axVar.sl()) : 0.0f;
        float l6 = axVar.t() > 0.0f ? tp.l(this.re, axVar.t()) : 0.0f;
        float l7 = axVar.ax() > 0.0f ? tp.l(this.re, axVar.ax()) : 0.0f;
        float l8 = axVar.ek() > 0.0f ? tp.l(this.re, axVar.ek()) : 0.0f;
        if (l6 < l5) {
            l5 = l6;
        }
        if (l7 >= l5) {
            l7 = l5;
        }
        if (l8 >= l7) {
            l8 = l7;
        }
        if (axVar.ix() != 2) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.ax.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(l3, l4);
            }
            layoutParams.width = l3;
            layoutParams.height = l4;
            layoutParams.topMargin = l2;
            layoutParams.leftMargin = l;
            this.ax.setLayoutParams(layoutParams);
        }
        tp.ix(this.ax, l8);
        this.ax.removeAllViews();
        ExpressVideoView expressVideoView = this.v;
        if (expressVideoView != null) {
            this.ax.addView(expressVideoView);
            this.v.st(0L, true, false);
            re(this.k);
            if (!com.byazt.hd.e.k(this.re) && !this.l && this.eb) {
                this.v.z_();
            }
            setShowAdInteractionView(false);
        }
        ViewGroup viewGroup = (ViewGroup) this.ax.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.ax);
        }
        if (axVar instanceof com.byazt.qw.l) {
            FrameLayout e = ((com.byazt.qw.l) axVar).e();
            if (e != null) {
                ExpressVideoView expressVideoView2 = this.v;
                if (expressVideoView2 != null) {
                    expressVideoView2.setClickable(false);
                }
                e.addView(this.ax, new FrameLayout.LayoutParams(-1, -1));
                return;
            }
            return;
        }
        if (axVar.ix() == 2) {
            View st = axVar.st();
            if (st instanceof ViewGroup) {
                ExpressVideoView expressVideoView3 = this.v;
                if (expressVideoView3 != null) {
                    expressVideoView3.setClickable(false);
                }
                ((ViewGroup) st).addView(this.ax);
                return;
            }
            return;
        }
        this.jf.addView(this.ax);
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void re() {
        super.re();
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void st(int i) {
        ExpressVideoView expressVideoView = this.v;
        if (expressVideoView == null) {
            com.byazt.hd.ax.k("NativeExpressVideoView", "onChangeVideoState,ExpressVideoView is null !!!!!!!!!!!!");
            return;
        }
        if (i == 1) {
            expressVideoView.st(0L, true, false);
            return;
        }
        if (i == 2 || i == 3) {
            expressVideoView.setVideoPlayStatus(i);
            this.v.setCanInterruptVideoPlay(true);
            this.v.performClick();
        } else if (i == 4) {
            expressVideoView.getNativeVideoController().m();
        } else {
            if (i != 5) {
                return;
            }
            expressVideoView.st(0L, true, false);
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.ty.dm
    public void st(View view, int i, com.byazt.xf.l lVar, int i2) {
        if (i == -1 || lVar == null) {
            return;
        }
        if (i == 4) {
            p();
        } else if (i != 5) {
            super.st(view, i, lVar, i2);
        } else {
            st(!this.g);
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public long st() {
        return this.x;
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void st(long j, long j2) {
        this.eb = false;
        l.InterfaceC0262l interfaceC0262l = this.t;
        if (interfaceC0262l != null) {
            interfaceC0262l.st(j, j2);
        }
        if (st(j)) {
            this.st = 2;
        }
        this.x = j;
        this.c = j2;
        if (!this.gi.isEmpty()) {
            com.byazt.r.l videoController = this.v.getVideoController();
            if (videoController instanceof com.byazt.sq.k) {
                ((com.byazt.sq.k) videoController).l(50);
            }
        }
        com.byazt.wy.st stVar = this.p;
        if (stVar != null) {
            stVar.mi = j;
        }
        com.byazt.ty.k kVar = this.dw;
        if (kVar instanceof com.byazt.qw.eb) {
            ((com.byazt.qw.eb) kVar).st(j, j2);
        }
    }

    @Override // com.byazt.r.l.k
    public void st(int i, int i2) {
        l.k kVar = this.sl;
        if (kVar != null) {
            kVar.st(i, i2);
        }
        this.x = this.c;
        this.st = 4;
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void st(final int i, final String str) {
        super.st(i, str);
        com.byazt.r.l videoController = this.v.getVideoController();
        if (videoController instanceof com.byazt.sq.k) {
            com.byazt.sq.k kVar = (com.byazt.sq.k) videoController;
            kVar.l(50);
            kVar.st(new st.InterfaceC0278st() { // from class: com.byazt.aji.NativeExpressVideoView.4
                @Override // com.byazt.swv.st.InterfaceC0278st
                public void st(long j, long j2) {
                    int abs = (int) Math.abs(i - j);
                    int i2 = i;
                    if (i2 < 0 || abs > 50 || i2 > j2 || abs >= 50 || NativeExpressVideoView.this.gi.contains(str)) {
                        return;
                    }
                    if (i > j) {
                        NativeExpressVideoView.this.postDelayed(new Runnable() { // from class: com.byazt.aji.NativeExpressVideoView.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                NativeExpressVideoView.this.v.setVideoPlayStatus(2);
                                NativeExpressVideoView.this.v.setCanInterruptVideoPlay(true);
                                NativeExpressVideoView.this.v.performClick();
                                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                NativeExpressVideoView.this.ix(i, str);
                            }
                        }, abs);
                    } else {
                        NativeExpressVideoView.this.v.setVideoPlayStatus(2);
                        NativeExpressVideoView.this.v.setCanInterruptVideoPlay(true);
                        NativeExpressVideoView.this.v.performClick();
                        NativeExpressVideoView.this.ix(i, str);
                    }
                    NativeExpressVideoView.this.gi.add(str);
                }
            });
        }
    }

    private boolean st(long j) {
        int i = this.st;
        if (i != 5 && i != 3 && j > this.x) {
            return true;
        }
        ExpressVideoView expressVideoView = this.v;
        return expressVideoView != null && expressVideoView.A_();
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.ty.dm
    public void ix(View view, int i, com.byazt.xf.l lVar, int i2) {
        if (i == -1 || lVar == null) {
            return;
        }
        if (i != 4) {
            if (i != 5) {
                super.ix(view, i, lVar, i2);
                return;
            }
        } else if (this.mi == "draw_ad") {
            ExpressVideoView expressVideoView = this.v;
            if (expressVideoView != null) {
                expressVideoView.performClick();
                return;
            }
            return;
        }
        st(!this.g);
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public int ix() {
        ExpressVideoView expressVideoView;
        if (this.st == 3 && (expressVideoView = this.v) != null) {
            expressVideoView.l();
        }
        ExpressVideoView expressVideoView2 = this.v;
        if (expressVideoView2 == null || !expressVideoView2.getNativeVideoController().i()) {
            return this.st;
        }
        return 1;
    }
}
