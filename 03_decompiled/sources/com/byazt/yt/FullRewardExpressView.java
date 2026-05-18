package com.byazt.yt;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.aji.FullRewardExpressBackupView;
import com.byazt.aji.NativeExpressView;
import com.byazt.aji.v;
import com.byazt.hd.i;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.mj.FullSwiperItemView;
import com.byazt.swv.st;
import com.byazt.tmb.ja;
import com.byazt.tmb.s;
import com.byazt.tmb.zw;
import com.byazt.ty.ax;
import com.byazt.ty.k;
import com.byazt.ty.l;
import com.tencent.smtt.sdk.TbsMediaPlayer;
import java.util.HashSet;

@com.byazt.od.st(st = {0, 1, 66, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_BUFFERING_PERCENTAGE})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class FullRewardExpressView extends NativeExpressView implements v {
    public st c;
    public View dw;
    public ax eb;
    public st.InterfaceC0278st gi;
    public FullRewardExpressBackupView ix;
    public k k;
    public com.byazt.jx.st l;
    public ImageView p;
    public FullSwiperItemView.st qj;
    public v st;
    public HashSet<String> x;
    public com.byazt.ut.st z;

    public interface st {
        void st(int i);
    }

    public FullRewardExpressView(Context context, zw zwVar, com.byazt.cy.ix ixVar, String str, boolean z, String str2) {
        super(context, zwVar, ixVar, str, z, str2);
        this.x = new HashSet<>();
    }

    private void ax() {
        setBackupListener(new l() { // from class: com.byazt.yt.FullRewardExpressView.1
            @Override // com.byazt.ty.l
            public boolean st(ViewGroup viewGroup, int i) {
                try {
                    ((NativeExpressView) viewGroup).f();
                    FullRewardExpressView.this.ix = new FullRewardExpressBackupView(viewGroup.getContext());
                    FullRewardExpressView fullRewardExpressView = FullRewardExpressView.this;
                    fullRewardExpressView.ix.st(fullRewardExpressView.lg, (NativeExpressView) viewGroup);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
    }

    private void i() {
        com.byazt.jx.st stVar;
        if ((this.k instanceof com.byazt.lz.st) && (stVar = this.l) != null) {
            if (stVar.b()) {
                this.l.re();
                ix(true);
            } else {
                this.l.dm();
                ix(false);
            }
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void dm() {
        v vVar = this.st;
        if (vVar != null) {
            vVar.dm();
        }
    }

    public ax getRenderResult() {
        return this.eb;
    }

    @Override // com.byazt.aji.NativeExpressView
    public com.byazt.r.l getVideoController() {
        return this.l;
    }

    public FrameLayout getVideoFrameLayout() {
        return g() ? this.ix.getVideoContainer() : this.ax;
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void lg() {
        v vVar = this.st;
        if (vVar != null) {
            vVar.lg();
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void m() {
        v vVar = this.st;
        if (vVar != null) {
            vVar.m();
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void mi() {
        v vVar = this.st;
        if (vVar != null) {
            vVar.mi();
        }
    }

    @Override // com.byazt.aji.NativeExpressView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        l(z);
    }

    public void setEasyPlayableContainer(View view) {
        this.dw = view;
    }

    public void setExpressVideoListenerProxy(v vVar) {
        this.st = vVar;
    }

    public void setInteractListener(FullSwiperItemView.st stVar) {
        this.qj = stVar;
    }

    public void setOnVideoSizeChangeListener(st stVar) {
        this.c = stVar;
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void setPauseFromExpressView(boolean z) {
    }

    public void setVideoController(com.byazt.r.l lVar) {
        if (lVar instanceof com.byazt.jx.st) {
            com.byazt.jx.st stVar = (com.byazt.jx.st) lVar;
            this.l = stVar;
            stVar.l(50);
            this.l.st(this.gi);
        }
    }

    @Override // com.byazt.aji.NativeExpressView
    public void sl() {
        super.sl();
        this.x.clear();
    }

    public boolean t() {
        ax axVar = this.eb;
        if (axVar == null) {
            return true;
        }
        return axVar instanceof com.byazt.qw.l ? ((com.byazt.qw.l) axVar).e() != null : (axVar.dm() == 0.0d || this.eb.lg() == 0.0d) ? false : true;
    }

    @Override // com.byazt.aji.NativeExpressView
    public void v() {
        this.e = true;
        this.ax = new FrameLayout(this.re);
        super.v();
        ax();
        if (getJsObject() != null) {
            getJsObject().sl(this.g);
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void eb(int i) {
        v vVar = this.st;
        if (vVar != null) {
            vVar.eb(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008c  */
    @Override // com.byazt.aji.NativeExpressView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void ix(com.byazt.ty.k<? extends android.view.View> r4, com.byazt.ty.ax r5) {
        /*
            r3 = this;
            r3.k = r4
            boolean r0 = r4 instanceof com.byazt.aji.ek
            if (r0 == 0) goto L25
            r0 = r4
            com.byazt.aji.ek r0 = (com.byazt.aji.ek) r0
            com.byazt.hv.mp r1 = r0.D_()
            if (r1 == 0) goto L16
            com.byazt.hv.mp r1 = r0.D_()
            r1.st(r3)
        L16:
            com.byazt.hv.mp r1 = r0.D_()
            if (r1 == 0) goto L25
            com.byazt.hv.mp r0 = r0.D_()
            java.lang.String r1 = r3.m
            r0.l(r1)
        L25:
            boolean r0 = r4 instanceof com.byazt.qw.st
            if (r0 == 0) goto L2f
            r0 = r4
            com.byazt.qw.st r0 = (com.byazt.qw.st) r0
            r0.st(r3)
        L2f:
            if (r5 == 0) goto L96
            boolean r0 = r5.l()
            if (r0 == 0) goto L96
            r3.eb = r5
            int r0 = r5.ix()
            r1 = 2
            if (r0 != r1) goto L52
            android.view.View r0 = r5.st()
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto L52
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            android.view.ViewGroup r1 = r3.getVideoContainer()
            r0.addView(r1)
            goto L58
        L52:
            android.widget.FrameLayout r0 = r3.ax
            r1 = 1
            r3.st(r0, r1)
        L58:
            int r0 = r5.ix()
            r1 = 10
            if (r0 != r1) goto L6d
            boolean r0 = r5 instanceof com.byazt.qw.l
            if (r0 == 0) goto L6d
            r0 = r5
            com.byazt.qw.l r0 = (com.byazt.qw.l) r0
            com.byazt.ut.st r0 = r0.f()
            r3.z = r0
        L6d:
            int r0 = r5.ix()
            if (r0 != r1) goto L96
            boolean r0 = r5 instanceof com.byazt.qw.l
            if (r0 == 0) goto L96
            r0 = r5
            com.byazt.qw.l r0 = (com.byazt.qw.l) r0
            android.widget.FrameLayout r0 = r0.iy()
            if (r0 == 0) goto L96
            android.view.View r1 = r3.dw
            if (r1 == 0) goto L96
            android.view.ViewParent r1 = r1.getParent()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L91
            android.view.View r2 = r3.dw
            r1.removeView(r2)
        L91:
            android.view.View r1 = r3.dw
            r0.addView(r1)
        L96:
            super.ix(r4, r5)
            int r4 = r3.getVisibility()
            r3.mi(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.yt.FullRewardExpressView.ix(com.byazt.ty.k, com.byazt.ty.ax):void");
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void k() {
        v vVar = this.st;
        if (vVar != null) {
            vVar.k();
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public int l() {
        v vVar = this.st;
        if (vVar != null) {
            return vVar.l();
        }
        return 0;
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void re() {
        super.re();
        v vVar = this.st;
        if (vVar != null) {
            vVar.re();
        }
    }

    public void st(final ViewGroup viewGroup, final boolean z) {
        if (this.eb == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ix(viewGroup, z);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.byazt.yt.FullRewardExpressView.2
                @Override // java.lang.Runnable
                public void run() {
                    FullRewardExpressView.this.ix(viewGroup, z);
                }
            });
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void eb() {
        v vVar = this.st;
        if (vVar != null) {
            vVar.eb();
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void k(int i) {
        v vVar = this.st;
        if (vVar != null) {
            vVar.k(i);
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void l(int i) {
        v vVar = this.st;
        if (vVar != null) {
            vVar.l(i);
        }
    }

    private void l(boolean z) {
        com.byazt.jx.st stVar;
        if ((this.k instanceof com.byazt.lz.st) && z) {
            ImageView imageView = this.p;
            if (imageView != null && imageView.getVisibility() == 0 && (stVar = this.l) != null) {
                stVar.re();
            } else {
                st(this.g);
            }
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void st(boolean z) {
        super.st(z);
        this.g = z;
        v vVar = this.st;
        if (vVar != null) {
            vVar.st(z);
        }
        k kVar = this.k;
        if (kVar == null || !(kVar instanceof com.byazt.lz.st)) {
            return;
        }
        ((com.byazt.lz.st) kVar).st(z);
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void st(int i) {
        v vVar = this.st;
        if (vVar != null) {
            vVar.st(i);
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public long st() {
        v vVar = this.st;
        if (vVar != null) {
            return vVar.st();
        }
        return 0L;
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void st(float f, float f2, float f3, float f4, int i) {
        v vVar = this.st;
        if (vVar != null) {
            vVar.st(f, f2, f3, f4, i);
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void st(zw zwVar) {
        v vVar = this.st;
        if (vVar != null) {
            vVar.st(zwVar);
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void st(final int i, final String str) {
        this.gi = new st.InterfaceC0278st() { // from class: com.byazt.yt.FullRewardExpressView.3
            @Override // com.byazt.swv.st.InterfaceC0278st
            public void st(long j, long j2) {
                int abs = (int) Math.abs(i - j);
                FullRewardExpressView fullRewardExpressView = FullRewardExpressView.this;
                int i2 = fullRewardExpressView.l instanceof com.byazt.ti.k ? 200 : 50;
                int i3 = i;
                if (i3 < 0 || abs > i2 || i3 > j2 || abs >= i2 || fullRewardExpressView.x.contains(str)) {
                    return;
                }
                if (i > j) {
                    FullRewardExpressView.this.postDelayed(new Runnable() { // from class: com.byazt.yt.FullRewardExpressView.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            FullRewardExpressView.this.l.re();
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            FullRewardExpressView.this.ix(i, str);
                            if (s.iy(FullRewardExpressView.this.lg) || ja.st(FullRewardExpressView.this.lg)) {
                                FullRewardExpressView.this.st.st(2);
                            }
                            v vVar = FullRewardExpressView.this.st;
                            if (vVar != null) {
                                vVar.setPauseFromExpressView(true);
                            }
                        }
                    }, abs);
                } else {
                    FullRewardExpressView.this.l.re();
                    FullRewardExpressView.this.ix(i, str);
                    if (s.iy(FullRewardExpressView.this.lg) || ja.st(FullRewardExpressView.this.lg)) {
                        FullRewardExpressView.this.st.st(2);
                    }
                    v vVar = FullRewardExpressView.this.st;
                    if (vVar != null) {
                        vVar.setPauseFromExpressView(true);
                    }
                }
                FullRewardExpressView.this.x.add(str);
            }
        };
        com.byazt.jx.st stVar = this.l;
        if (stVar != null) {
            stVar.l(50);
            this.l.st(this.gi);
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void st(float f) {
        v vVar = this.st;
        if (vVar != null) {
            vVar.st(f);
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.ty.dm
    public void st(View view, int i, com.byazt.xf.l lVar, int i2) {
        FullSwiperItemView.st stVar = this.qj;
        if (stVar != null) {
            stVar.st();
        }
        if (i != -1 && lVar != null && i == 3) {
            lg();
            return;
        }
        if (i == 5) {
            st(!this.g);
        } else if (i == 4) {
            i();
        } else {
            super.st(view, i, lVar, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(ViewGroup viewGroup, boolean z) {
        st stVar;
        ax axVar = this.eb;
        if (axVar == null) {
            return;
        }
        double re = axVar.re();
        double mi = this.eb.mi();
        double dm = this.eb.dm();
        double lg = this.eb.lg();
        int l = tp.l(this.re, (float) re);
        int l2 = tp.l(this.re, (float) mi);
        int l3 = tp.l(this.re, (float) dm);
        int l4 = tp.l(this.re, (float) lg);
        float l5 = this.eb.sl() > 0.0f ? tp.l(this.re, this.eb.sl()) : 0.0f;
        float l6 = this.eb.t() > 0.0f ? tp.l(this.re, this.eb.t()) : 0.0f;
        float l7 = this.eb.ax() > 0.0f ? tp.l(this.re, this.eb.ax()) : 0.0f;
        float l8 = this.eb.ek() > 0.0f ? tp.l(this.re, this.eb.ek()) : 0.0f;
        if (l6 < l5) {
            l5 = l6;
        }
        if (l7 >= l5) {
            l7 = l5;
        }
        if (l8 >= l7) {
            l8 = l7;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(l3, l4);
        }
        layoutParams.width = l3;
        layoutParams.height = l4;
        layoutParams.topMargin = l2;
        layoutParams.leftMargin = l;
        viewGroup.setLayoutParams(layoutParams);
        tp.ix(viewGroup, l8);
        if (z) {
            viewGroup.removeAllViews();
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(viewGroup);
            }
            if (this.k.l() == 7 || this.k.l() == 10) {
                ax axVar2 = this.eb;
                if (axVar2 instanceof com.byazt.qw.l) {
                    FrameLayout e = ((com.byazt.qw.l) axVar2).e();
                    if (e != null) {
                        e.addView(viewGroup, new FrameLayout.LayoutParams(-1, -1));
                    }
                    stVar = this.c;
                    if (stVar != null || l4 == 0) {
                    }
                    stVar.st(l4);
                    return;
                }
            }
            this.jf.addView(viewGroup);
            stVar = this.c;
            if (stVar != null) {
            }
        }
    }

    public void st(int i, int i2, int i3, int i4) {
        com.byazt.ut.st stVar = this.z;
        if (stVar != null) {
            stVar.st(i, i2, i3, i4);
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public int ix() {
        v vVar = this.st;
        if (vVar != null) {
            return vVar.ix();
        }
        return 0;
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.aji.v
    public void ix(int i) {
        v vVar = this.st;
        if (vVar != null) {
            vVar.ix(i);
        }
    }

    @Override // com.byazt.aji.NativeExpressView, com.byazt.ty.dm
    public void ix(View view, int i, com.byazt.xf.l lVar, int i2) {
        FullSwiperItemView.st stVar = this.qj;
        if (stVar != null) {
            stVar.st();
        }
        if (i != -1 && lVar != null && i == 3) {
            lg();
        } else {
            super.ix(view, i, lVar, i2);
        }
    }

    public void ix(boolean z) {
        if (this.p == null) {
            this.p = new ImageView(getContext());
            if (dm.iy().tp() != null) {
                this.p.setImageBitmap(dm.iy().tp());
            } else {
                i.st(jf.getContext(), "tt_new_play_video", this.p);
            }
            this.p.setScaleType(ImageView.ScaleType.FIT_XY);
            int l = tp.l(getContext(), 50.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(l, l);
            layoutParams.gravity = 17;
            this.ax.addView(this.p, layoutParams);
        }
        if (z) {
            this.p.setVisibility(0);
        } else {
            this.p.setVisibility(8);
        }
    }
}
