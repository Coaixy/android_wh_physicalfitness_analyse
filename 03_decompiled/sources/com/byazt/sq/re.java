package com.byazt.sq;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.aji.p;
import com.byazt.ax.ax;
import com.byazt.ax.ek;
import com.byazt.b.ix;
import com.byazt.hd.ab;
import com.byazt.hv.g;
import com.byazt.hv.i;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.ka.RoundImageView;
import com.byazt.ka.TTProgressBar;
import com.byazt.ln.dm;
import com.byazt.mr.e;
import com.byazt.mr.x;
import com.byazt.r.ix;
import com.byazt.sn.st;
import com.byazt.sq.NativeVideoTsView;
import com.byazt.tmb.a;
import com.byazt.tmb.ez;
import com.byazt.tmb.s;
import com.byazt.tmb.yq;
import com.byazt.tmb.zw;
import com.byazt.tz.TTViewStub;
import com.byazt.u.SSRenderTextureView;
import com.byazt.uj.t;
import com.byazt.wy.st;
import com.byazt.zf.TTLottieVideoContainer;
import com.byazt.zf.UpieVideoView;
import java.lang.ref.WeakReference;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 509, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements com.byazt.r.ix<zw>, com.byazt.u.st, ab.st, ax.st, ek.ix {

    /* renamed from: a, reason: collision with root package name */
    public RoundImageView f3808a;
    public final int aa;
    public com.byazt.sv.l ab;
    public TextView an;
    public st.InterfaceC0307st au;
    public TextView ax;
    public RelativeLayout b;
    public View by;
    public zw c;
    public final int d;
    public View dm;
    public mi ds;
    public Context dw;
    public TTViewStub e;
    public View eb;
    public TTProgressBar ek;
    public int f;
    public int g;
    public ek gi;
    public TextView gu;
    public volatile boolean i;
    public com.byazt.u.ix ix;
    public int iy;
    public TextView j;
    public TextView ja;
    public boolean jf;
    public View jz;
    public View k;
    public ImageView l;
    public ImageView lg;
    public View m;
    public TTViewStub mi;
    public com.byazt.rv.st mp;
    public AtomicBoolean n;
    public String nh;
    public final int o;
    public TTViewStub oj;
    public int p;
    public com.byazt.rv.st px;
    public int q;
    public ix qj;
    public ImageView re;
    public RelativeLayout rt;
    public int s;
    public TextView sl;
    public boolean sp;
    public View st;
    public TextView t;
    public RelativeLayout tp;
    public NativeVideoTsView.st uh;
    public boolean ut;
    public RoundImageView v;
    public com.byazt.ai.st vr;
    public com.byazt.r.l wy;
    public EnumSet<ix.st> x;
    public com.byazt.rv.st y;
    public TextView yq;
    public boolean z;
    public RoundImageView zw;

    public re(Context context, View view, boolean z, EnumSet<ix.st> enumSet, zw zwVar, com.byazt.r.l lVar, boolean z2, com.byazt.rv.st stVar) {
        this.jf = true;
        this.z = true;
        this.ut = true;
        this.d = 1;
        this.o = 2;
        this.aa = 3;
        this.n = new AtomicBoolean(false);
        if (this instanceof eb) {
            return;
        }
        this.dw = jf.getContext().getApplicationContext();
        k(z2);
        this.st = view;
        this.jf = z;
        this.x = enumSet == null ? EnumSet.noneOf(ix.st.class) : enumSet;
        this.wy = lVar;
        this.px = stVar;
        this.c = zwVar;
        z();
        k(8);
        st(context, this.st, zwVar);
        k();
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ab() {
        com.byazt.nf.mi.st(new lg("native_video_layout_download_listener") { // from class: com.byazt.sq.re.1
            @Override // java.lang.Runnable
            public void run() {
                re reVar = re.this;
                if (reVar.ab == null) {
                    reVar.ab = dm.st(reVar.dw, reVar.c, reVar.nh);
                }
                com.byazt.rv.st stVar = re.this.mp;
                if (stVar != null) {
                    ((com.byazt.sn.st) stVar.st(com.byazt.sn.st.class)).st(re.this.ab);
                }
                com.byazt.rv.st stVar2 = re.this.y;
                if (stVar2 != null) {
                    ((com.byazt.sn.st) stVar2.st(com.byazt.sn.st.class)).st(re.this.ab);
                }
                if (re.this.au != null) {
                    re reVar2 = re.this;
                    reVar2.ab.st(reVar2.au);
                }
                com.byazt.sv.l lVar = re.this.ab;
                if (lVar != null) {
                    lVar.st();
                }
            }
        });
    }

    private void by() {
        if (ut()) {
            tp.st((View) this.l, 8);
            if (!jf.ix().er()) {
                tp.st(this.k, 8);
                tp.st(this.eb, 8);
                tp.st((View) this.re, 8);
                return;
            }
        }
        tp.st(this.k, 0);
        tp.st((View) this.tp, 8);
        tp.re(this.k);
        if (ut() && jf.ix().er()) {
            tp.st(this.eb, 8);
        } else {
            tp.re(this.eb);
        }
        if (this.re == null || TextUtils.isEmpty(ez.ix(this.c))) {
            return;
        }
        tp.re(this.re);
        com.byazt.va.ix.st(ez.ix(this.c)).to(this.re);
        st(this.re, ez.ix(this.c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        try {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            layoutParams.addRule(15);
            View view = this.m;
            if (view != null) {
                view.setLayoutParams(layoutParams);
            }
            View view2 = this.st;
            if (view2 == null) {
                return;
            }
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = this.st.getMeasuredHeight();
            int l = tp.l(this.dw, 200.0f);
            int l2 = tp.l(this.dw, 331.0f);
            int l3 = tp.l(this.dw, 110.0f);
            int l4 = tp.l(this.dw, 100.0f);
            if (measuredWidth >= l && measuredHeight >= l2) {
                re(1);
                return;
            }
            if (measuredWidth > l3 && measuredHeight > l4) {
                re(3);
                return;
            }
            re(2);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    private void mp() {
        if (this.dw == null || this.st == null) {
            return;
        }
        View view = new View(this.dw) { // from class: com.byazt.sq.re.8
            public final AtomicBoolean ix = new AtomicBoolean(true);

            private void ix() {
                com.byazt.sv.l lVar;
                if (this.ix.getAndSet(true) || (lVar = re.this.ab) == null) {
                    return;
                }
                lVar.l();
            }

            private void st() {
                if (re.this.c == null) {
                    return;
                }
                if (this.ix.getAndSet(false) && (com.byazt.sqp.st.st(re.this.c) || re.this.c.hb() == 4)) {
                    re.this.ab();
                }
                i.st(re.this.c.um(), re.this.ds, mi.class);
            }

            @Override // android.view.View
            public void onAttachedToWindow() {
                super.onAttachedToWindow();
                re.this.n.set(false);
                st();
            }

            @Override // android.view.View
            public void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                re.this.n.set(true);
                ix();
            }

            @Override // android.view.View
            public void onFinishTemporaryDetach() {
                super.onFinishTemporaryDetach();
                st();
            }

            @Override // android.view.View
            public void onMeasure(int i, int i2) {
                super.onMeasure(0, 0);
            }

            @Override // android.view.View
            public void onStartTemporaryDetach() {
                super.onStartTemporaryDetach();
                ix();
            }

            @Override // android.view.View
            public void onWindowFocusChanged(boolean z) {
                super.onWindowFocusChanged(z);
                com.byazt.sv.l lVar = re.this.ab;
                if (lVar == null || !z) {
                    return;
                }
                lVar.ix();
            }
        };
        View view2 = this.st;
        if (view2 instanceof ViewGroup) {
            ((ViewGroup) view2).addView(view, 0, new RelativeLayout.LayoutParams(0, 0));
        }
    }

    private boolean ut() {
        return TextUtils.equals(this.nh, "splash_ad") || TextUtils.equals(this.nh, "cache_splash_ad");
    }

    private void vr() {
        final long currentTimeMillis = System.currentTimeMillis();
        zw zwVar = this.c;
        if (zwVar != null && com.byazt.sqp.st.st(zwVar)) {
            String lg = yq.lg(this.c);
            if (!TextUtils.isEmpty(lg)) {
                com.byazt.va.ix.st(lg).to(this.zw);
            }
            String l = yq.l(this.c);
            String dm = yq.dm(this.c);
            if (!TextUtils.isEmpty(l)) {
                tp.st(this.gu, l);
            }
            if (this.tp == null) {
                return;
            }
            com.byazt.va.ix.st(dm).type(2).to(new x<Bitmap>() { // from class: com.byazt.sq.re.10
                @Override // com.byazt.mr.x
                public void onFailed(int i, String str, Throwable th) {
                    re reVar = re.this;
                    com.byazt.zc.k.st(reVar.c, reVar.nh, i, str);
                }

                @Override // com.byazt.mr.x
                public void onSuccess(e<Bitmap> eVar) {
                    Bitmap st = com.byazt.qh.ix.st(re.this.dw, eVar.getResult(), 25);
                    if (st == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(re.this.tp.getResources(), st);
                    com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.sq.re.10.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (re.this.tp != null) {
                                re.this.tp.setBackground(bitmapDrawable);
                            }
                        }
                    });
                    re reVar = re.this;
                    com.byazt.zc.k.k(reVar.c, reVar.nh, System.currentTimeMillis() - currentTimeMillis);
                }
            }, 4);
        }
    }

    private boolean wy() {
        zw zwVar = this.c;
        return zwVar != null && a.re(zwVar) == null && a.mi(this.c) == null && this.c.ds() == 1 && zw.ix(this.c);
    }

    private boolean y() {
        if (this.c == null) {
            return false;
        }
        if ("fullscreen_interstitial_ad".equals(this.nh) || "rewarded_video".equals(this.nh)) {
            int br = this.c.br();
            float po = this.c.po();
            if (br == 1 && po == 100.0f) {
                return true;
            }
        }
        return false;
    }

    private boolean yq() {
        zw zwVar;
        return this.z && this.m != null && (zwVar = this.c) != null && zwVar.rt() == 1;
    }

    private void z() {
        this.s = 1;
        String ix = uh.ix(this.c);
        String str = "embeded_ad_landingpage";
        if (ix == null) {
            ix = this.z ? "embeded_ad" : "embeded_ad_landingpage";
        }
        this.s = uh.l(ix);
        if (!this.z && ix.equals("draw_ad")) {
            str = "draw_ad_landingpage";
        } else if (this.z || !ix.equals("embeded_ad")) {
            str = ix;
        }
        this.nh = str;
    }

    public void ax() {
    }

    public void c() {
        tp.st(this.dm, 8);
        tp.st((View) this.lg, 8);
        tp.st(this.m, 8);
        tp.st((View) this.v, 8);
        tp.st((View) this.sl, 8);
        tp.st((View) this.t, 8);
        tp.st((View) this.ax, 8);
        tp.st(this.jz, 8);
        tp.st((View) this.b, 8);
    }

    public void dw() {
        zw zwVar = this.c;
        if (zwVar == null) {
            return;
        }
        if (this.c.dp() != 5 ? zwVar.dp() == 1 && s.iy(this.c) : true) {
            st(false, this.jf);
            st(this.st, jf.getContext());
            if (this.lg == null || TextUtils.isEmpty(ez.ix(this.c))) {
                return;
            }
            tp.st(this.dm, 0);
            tp.st((View) this.lg, 0);
            tp.st(this.m, 8);
            com.byazt.va.ix.st(ez.ix(this.c)).to(this.lg);
            st(this.lg, ez.ix(this.c));
        }
    }

    public void e() {
        View view;
        z();
        if (com.byazt.sqp.st.st(this.c)) {
            com.byazt.rv.st stVar = this.px;
            if (stVar != null) {
                this.mp = stVar;
            } else {
                this.mp = new com.byazt.rv.st(this.dw, this.c, this.nh, this.s);
            }
            ((com.byazt.sn.st) this.mp.st(com.byazt.sn.st.class)).st(new st.InterfaceC0272st() { // from class: com.byazt.sq.re.5
                @Override // com.byazt.sn.st.InterfaceC0272st
                public void st(View view2, int i) {
                    if (re.this.uh != null) {
                        re.this.uh.st(view2, i);
                    }
                }
            });
            if (this.px == null && (view = this.st) != null) {
                view.setOnClickListener(this.mp);
                this.st.setOnTouchListener(this.mp);
            }
            if (tp.k(this.rt)) {
                this.rt.setOnClickListener(this.mp);
                this.rt.setOnTouchListener(this.mp);
                return;
            }
            return;
        }
        mp();
        com.byazt.rv.st stVar2 = new com.byazt.rv.st(this.dw, this.c, this.nh, this.s);
        this.mp = stVar2;
        ((com.byazt.sn.st) stVar2.st(com.byazt.sn.st.class)).ix(true);
        ((com.byazt.sn.st) this.mp.st(com.byazt.sn.st.class)).st(new st.InterfaceC0272st() { // from class: com.byazt.sq.re.6
            @Override // com.byazt.sn.st.InterfaceC0272st
            public void st(View view2, int i) {
                if (re.this.uh != null) {
                    re.this.uh.st(view2, i);
                }
            }
        });
        ix(this.mp);
        if (this.z) {
            ((com.byazt.sn.st) this.mp.st(com.byazt.sn.st.class)).l(true);
        } else {
            ((com.byazt.sn.st) this.mp.st(com.byazt.sn.st.class)).l(false);
            ((com.byazt.sn.st) this.mp.st(com.byazt.sn.st.class)).st(true);
        }
        if (wy()) {
            com.byazt.rv.st stVar3 = new com.byazt.rv.st(this.dw, this.c, this.nh, this.s);
            this.y = stVar3;
            ix(stVar3);
            this.ds = new mi(this);
            ((com.byazt.sn.st) this.y.st(com.byazt.sn.st.class)).ix(true);
            ((com.byazt.sn.st) this.y.st(com.byazt.sn.st.class)).st(new st.InterfaceC0272st() { // from class: com.byazt.sq.re.7
                @Override // com.byazt.sn.st.InterfaceC0272st
                public void st(View view2, int i) {
                    if (re.this.uh != null) {
                        re.this.uh.st(view2, i);
                    }
                }
            });
            if (this.z) {
                ((com.byazt.sn.st) this.y.st(com.byazt.sn.st.class)).l(true);
            } else {
                ((com.byazt.sn.st) this.y.st(com.byazt.sn.st.class)).l(false);
            }
            st(this.y);
            View view2 = this.st;
            if (view2 != null) {
                view2.setOnClickListener(this.y);
                this.st.setOnTouchListener(this.y);
            }
        }
    }

    public void eb() {
    }

    public boolean ek() {
        ek ekVar = this.gi;
        return ekVar != null && ekVar.st();
    }

    public void f() {
        if (this.c == null) {
            return;
        }
        if (this.sp) {
            tp.st((View) this.an, 8);
        }
        if (com.byazt.sqp.st.st(this.c)) {
            String lg = yq.lg(this.c);
            String l = yq.l(this.c);
            String dm = yq.dm(this.c);
            tp.st(this.jz, 0);
            tp.st((View) this.b, 0);
            if (!TextUtils.isEmpty(lg)) {
                com.byazt.va.ix.st(lg).to(this.f3808a);
            }
            if (!TextUtils.isEmpty(l)) {
                tp.st(this.ja, l);
            }
            if (this.b == null) {
                return;
            }
            com.byazt.va.ix.st(dm).type(2).to(new x<Bitmap>() { // from class: com.byazt.sq.re.9
                @Override // com.byazt.mr.x
                public void onFailed(int i, String str, Throwable th) {
                }

                @Override // com.byazt.mr.x
                public void onSuccess(e<Bitmap> eVar) {
                    Bitmap st = com.byazt.qh.ix.st(re.this.dw, eVar.getResult(), 25);
                    if (st == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(re.this.b.getResources(), st);
                    com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.sq.re.9.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (re.this.b != null) {
                                re.this.b.setBackground(bitmapDrawable);
                            }
                        }
                    });
                }
            }, 4);
        }
    }

    public void g() {
        ek ekVar = this.gi;
        if (ekVar != null) {
            ekVar.st(false);
        }
    }

    public void gi() {
        if (ut()) {
            tp.st((View) this.l, 8);
            tp.eb(this.k);
            tp.eb(this.eb);
            ImageView imageView = this.re;
            if (imageView != null) {
                tp.eb(imageView);
            }
        }
    }

    public void i() {
        tp.st(this.k, 8);
        tp.st((View) this.tp, 0);
        vr();
    }

    public void ix(ViewGroup viewGroup) {
    }

    public com.byazt.u.ix iy() {
        return this.ix;
    }

    public boolean jf() {
        if (this.qj != null) {
            return true;
        }
        com.byazt.hd.ax.k("NewLiveViewLayout", "callback is null");
        return false;
    }

    public void l(boolean z) {
    }

    public boolean m() {
        return false;
    }

    public void p() {
        if (com.byazt.sqp.st.st(this.c)) {
            i();
        } else {
            tp.st((View) this.tp, 8);
            tp.re(this.k);
            tp.re(this.eb);
        }
        ImageView imageView = this.l;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        tp.st((View) this.l, 8);
    }

    public void q() {
        if (this.qj == null || this.gi != null) {
            return;
        }
        System.currentTimeMillis();
        ek ekVar = new ek();
        this.gi = ekVar;
        ekVar.st(this.dw, this.st);
        this.gi.st(this.qj, this);
        System.currentTimeMillis();
    }

    public boolean qj() {
        return !this.x.contains(ix.st.alwayShowMediaView) || this.jf;
    }

    public void re() {
    }

    public void sl() {
        st(true, false);
    }

    public void st(long j) {
    }

    public boolean t() {
        return this.i;
    }

    public boolean v() {
        return this.jf;
    }

    @TargetApi(14)
    public void x() {
        tp.st(this.st, 0);
        com.byazt.u.ix ixVar = this.ix;
        if (ixVar != null) {
            View view = ixVar.getView();
            tp.st(view, 8);
            tp.st(view, 0);
        }
    }

    private void dm(int i) {
        tp.st(this.m, i);
        tp.st(this.by, i);
    }

    private int mi(int i) {
        if (this.q <= 0 || this.g <= 0) {
            return 0;
        }
        int l = tp.l(this.dw, 228.0f);
        int l2 = tp.l(this.dw, 160.0f);
        int i2 = (int) (this.g * ((i * 1.0f) / this.q));
        return i2 > l ? l : i2 < l2 ? l2 : i2;
    }

    public void ix(boolean z) {
    }

    public void k() {
        this.ix.st(this);
        ImageView imageView = this.l;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.sq.re.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (re.this.jf()) {
                        TextView textView = re.this.ax;
                        if (textView == null || textView.getVisibility() != 0) {
                            re reVar = re.this;
                            reVar.qj.st(reVar, view);
                        }
                    }
                }
            });
        }
    }

    public boolean l(int i) {
        return false;
    }

    public void lg() {
        TTProgressBar tTProgressBar = this.ek;
        if (tTProgressBar != null) {
            tTProgressBar.setProgress(0);
            this.ek.setSecondaryProgress(0);
        }
        k(8);
        if (qj()) {
            this.ix.setVisibility(8);
        }
        ImageView imageView = this.re;
        if (imageView != null) {
            imageView.setImageDrawable(null);
            this.re.setBackground(null);
        }
        ImageView imageView2 = this.lg;
        if (imageView2 != null) {
            imageView2.setImageDrawable(null);
            this.lg.setBackground(null);
        }
        k(8);
        tp.st(this.dm, 8);
        tp.st((View) this.lg, 8);
        tp.st(this.m, 8);
        tp.st((View) this.v, 8);
        tp.st((View) this.sl, 8);
        tp.st((View) this.t, 8);
        tp.st(this.jz, 8);
        tp.st((View) this.b, 8);
        ek ekVar = this.gi;
        if (ekVar != null) {
            ekVar.st(true);
        }
    }

    public void st(long j, long j2) {
    }

    public void eb(int i) {
        tp.st(this.st, 0);
        com.byazt.u.ix ixVar = this.ix;
        if (ixVar != null) {
            ixVar.setVisibility(i);
        }
    }

    public void re(int i) {
        zw zwVar;
        if (this.v == null || (zwVar = this.c) == null || zwVar.nx() == null || this.c.nx().st() == null) {
            return;
        }
        if (i == 1) {
            int l = tp.l(this.dw, 71.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(l, l);
            layoutParams.addRule(14);
            this.v.setLayoutParams(layoutParams);
            this.sl.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.bottomMargin = tp.l(this.dw, 16.0f);
            layoutParams2.topMargin = tp.l(this.dw, 8.0f);
            layoutParams2.leftMargin = tp.l(this.dw, 16.0f);
            layoutParams2.rightMargin = tp.l(this.dw, 16.0f);
            layoutParams2.addRule(3, this.v.getId());
            layoutParams2.addRule(14);
            this.t.setLayoutParams(layoutParams2);
            this.t.setTextSize(16.0f);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, tp.l(this.dw, 32.0f));
            layoutParams3.addRule(14);
            layoutParams3.addRule(3, this.t.getId());
            layoutParams3.leftMargin = tp.l(this.dw, 20.0f);
            layoutParams3.rightMargin = tp.l(this.dw, 20.0f);
            this.ax.setPadding(tp.l(this.dw, 36.0f), tp.l(this.dw, 7.0f), tp.l(this.dw, 36.0f), tp.l(this.dw, 8.0f));
            this.ax.setLayoutParams(layoutParams3);
            this.ax.setEllipsize(TextUtils.TruncateAt.END);
            this.ax.setSingleLine(true);
            this.ax.setTextSize(14.0f);
            return;
        }
        if (i == 2) {
            int l2 = tp.l(this.dw, 40.0f);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(l2, l2);
            layoutParams4.addRule(14);
            this.v.setLayoutParams(layoutParams4);
            this.sl.setLayoutParams(layoutParams4);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams5.bottomMargin = tp.l(this.dw, 8.0f);
            layoutParams5.topMargin = tp.l(this.dw, 8.0f);
            layoutParams5.addRule(3, this.v.getId());
            layoutParams5.addRule(14);
            this.t.setLayoutParams(layoutParams5);
            this.t.setTextSize(10.0f);
            tp.st((View) this.ax, 8);
            return;
        }
        int l3 = tp.l(this.dw, 49.0f);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(l3, l3);
        layoutParams6.addRule(14);
        this.v.setLayoutParams(layoutParams6);
        this.sl.setLayoutParams(layoutParams6);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.bottomMargin = tp.l(this.dw, 8.0f);
        layoutParams7.topMargin = tp.l(this.dw, 8.0f);
        layoutParams7.addRule(3, this.v.getId());
        layoutParams7.addRule(14);
        this.t.setLayoutParams(layoutParams7);
        this.t.setTextSize(13.0f);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, tp.l(this.dw, 28.0f));
        layoutParams8.addRule(13);
        layoutParams8.addRule(3, this.t.getId());
        int l4 = tp.l(this.dw, 20.0f);
        int l5 = tp.l(this.dw, 25.0f);
        int l6 = tp.l(this.dw, 6.0f);
        TextPaint paint = this.ax.getPaint();
        Rect rect = new Rect();
        CharSequence text = this.ax.getText();
        if (TextUtils.isEmpty(text)) {
            text = "";
        }
        String charSequence = text.toString();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        this.ax.setTextSize(13.0f);
        if (this.ax.getWidth() > (l5 * 2) + rect.width() && this.ax.getHeight() > (l6 * 2) + rect.height()) {
            layoutParams8.leftMargin = l4;
            layoutParams8.rightMargin = l4;
            this.ax.setPadding(l5, tp.l(this.dw, 5.0f), l5, l6);
        }
        this.ax.setEllipsize(TextUtils.TruncateAt.END);
        this.ax.setSingleLine(true);
        this.ax.setLayoutParams(layoutParams8);
    }

    public void st(Message message) {
    }

    private void ix(com.byazt.rv.st stVar) {
        zw zwVar;
        if (stVar == null || (zwVar = this.c) == null) {
            return;
        }
        com.byazt.uj.ax st = com.byazt.hi.st.st(Integer.valueOf(zwVar.hashCode()));
        if (st instanceof p) {
            ((p) st).st((com.byazt.cbt.l) stVar.st(com.byazt.cbt.l.class));
        }
    }

    public void dm() {
        if (com.byazt.sqp.st.st(this.c)) {
            tp.st((View) this.tp, 8);
        } else {
            tp.eb(this.k);
        }
    }

    public void l(int i, int i2) {
        this.q = i;
        this.g = i2;
    }

    public void st(View view, boolean z) {
    }

    public void k(boolean z) {
        this.z = z;
        if (z) {
            com.byazt.rv.st stVar = this.mp;
            if (stVar != null) {
                ((com.byazt.sn.st) stVar.st(com.byazt.sn.st.class)).l(true);
            }
            com.byazt.rv.st stVar2 = this.y;
            if (stVar2 != null) {
                ((com.byazt.sn.st) stVar2.st(com.byazt.sn.st.class)).l(true);
                return;
            }
            return;
        }
        com.byazt.rv.st stVar3 = this.mp;
        if (stVar3 != null) {
            ((com.byazt.sn.st) stVar3.st(com.byazt.sn.st.class)).l(true);
            ((com.byazt.sn.st) this.mp.st(com.byazt.sn.st.class)).st(true);
        }
        com.byazt.rv.st stVar4 = this.y;
        if (stVar4 != null) {
            ((com.byazt.sn.st) stVar4.st(com.byazt.sn.st.class)).l(true);
            ((com.byazt.sn.st) this.y.st(com.byazt.sn.st.class)).st(true);
        }
    }

    public void st(ViewGroup viewGroup) {
    }

    public void eb(boolean z) {
        this.sp = z;
    }

    public void l(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.st.getParent() == null) {
            viewGroup.addView(this.st);
        }
        k(0);
    }

    public void st(String str) {
    }

    public void mi() {
        if (com.byazt.sqp.st.st(this.c)) {
            i();
        } else {
            by();
        }
        ImageView imageView = this.l;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        tp.st((View) this.l, 8);
    }

    @Override // com.byazt.r.ix
    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void st(zw zwVar, WeakReference weakReference, boolean z) {
        st(zwVar, (WeakReference<Context>) weakReference, z);
    }

    private void ix(Context context, View view) {
        if (view == null) {
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(2114387888);
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(2114387688);
        if (y()) {
            tp.st((View) relativeLayout, 0);
            tp.st((View) relativeLayout2, 8);
            this.tp = relativeLayout;
        } else {
            tp.st((View) relativeLayout2, 0);
            tp.st((View) relativeLayout, 8);
            this.tp = relativeLayout2;
        }
        RelativeLayout relativeLayout3 = this.tp;
        if (relativeLayout3 == null) {
            return;
        }
        this.zw = (RoundImageView) relativeLayout3.findViewById(2114387831);
        this.gu = (TextView) this.tp.findViewById(2114387742);
        this.rt = (RelativeLayout) this.tp.findViewById(2114387693);
    }

    private void st(com.byazt.rv.st stVar) {
        zw zwVar;
        if (stVar == null || (zwVar = this.c) == null || !com.byazt.sqp.st.st(zwVar)) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("click_live_element", "click_live_feed");
        ((com.byazt.cbt.st) stVar.st(com.byazt.cbt.st.class)).st(hashMap);
    }

    @Override // com.byazt.r.ix
    public View l() {
        return this.st;
    }

    public void st(NativeVideoTsView.st stVar) {
        this.uh = stVar;
    }

    public void st(t tVar) {
        st(tVar, this.mp);
        st(tVar, this.y);
    }

    private void st(t tVar, com.byazt.rv.st stVar) {
        g k;
        if (stVar == null) {
            return;
        }
        ((com.byazt.sn.st) stVar.st(com.byazt.sn.st.class)).st(tVar);
        com.byazt.cbt.l lVar = (com.byazt.cbt.l) stVar.st(com.byazt.cbt.l.class);
        if ((tVar instanceof com.byazt.pnh.l) && (k = ((com.byazt.pnh.l) tVar).k()) != null) {
            k.st(lVar);
        }
    }

    public void k(int i) {
        this.p = i;
        tp.st(this.st, i);
    }

    private void ix(View view, Context context) {
        TTViewStub tTViewStub;
        if (view == null || context == null || (tTViewStub = this.e) == null || tTViewStub.getParent() == null || this.by != null) {
            return;
        }
        this.e.st();
        this.by = view.findViewById(2114387674);
        this.j = (TextView) view.findViewById(2114387868);
        this.yq = (TextView) view.findViewById(2114387842);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [com.byazt.zf.TTLottieVideoContainer] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.byazt.zf.UpieVideoView] */
    public void st(Context context, View view, zw zwVar) {
        SSRenderTextureView sSRenderTextureView;
        System.currentTimeMillis();
        if (view != null) {
            view.setKeepScreenOn(true);
        }
        if (com.byazt.agh.st.ix(zwVar)) {
            sSRenderTextureView = new TTLottieVideoContainer(this.dw);
        } else if (com.byazt.agh.st.l(zwVar)) {
            sSRenderTextureView = new UpieVideoView(context, com.byazt.agh.st.lg(zwVar));
        } else {
            sSRenderTextureView = new SSRenderTextureView(this.dw);
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(sSRenderTextureView, 0, layoutParams);
            if (ut()) {
                view.setBackgroundColor(0);
            } else {
                view.setBackgroundColor(-16777216);
            }
        }
        tp.st((View) sSRenderTextureView, 8);
        this.ix = sSRenderTextureView;
        this.l = (ImageView) view.findViewById(2114387626);
        this.ek = (TTProgressBar) view.findViewById(2114387653);
        this.k = view.findViewById(2114387900);
        this.eb = view.findViewById(2114387631);
        this.re = (ImageView) view.findViewById(2114387651);
        this.mi = (TTViewStub) view.findViewById(2114387744);
        this.oj = (TTViewStub) view.findViewById(2114387666);
        this.e = (TTViewStub) view.findViewById(2114387828);
        if (com.byazt.sqp.st.st(zwVar)) {
            ix(context, view);
        }
        System.currentTimeMillis();
    }

    public re(Context context, View view, boolean z, EnumSet<ix.st> enumSet, zw zwVar, com.byazt.r.l lVar, com.byazt.rv.st stVar) {
        this(context, view, z, enumSet, zwVar, lVar, true, stVar);
    }

    public void ix(boolean z, boolean z2) {
        ImageView imageView = this.l;
        if (imageView != null) {
            if (z) {
                com.byazt.hd.i.st(this.dw, "tt_play_movebar_textpage", imageView);
            } else {
                com.byazt.hd.i.st(this.dw, "tt_stop_movebar_textpage", imageView);
            }
        }
    }

    public void ix(int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        View view = this.st;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        if (i == -1 || i == -2 || i > 0) {
            layoutParams.width = i;
        }
        if (i2 == -1 || i2 == -2 || i2 > 0) {
            layoutParams.height = i2;
        }
        this.st.setLayoutParams(layoutParams);
    }

    public void ix(int i) {
        com.byazt.hd.ax.st("Progress", "setSeekProgress-percent=".concat(String.valueOf(i)));
        tp.st((View) this.ek, 0);
        TTProgressBar tTProgressBar = this.ek;
        if (tTProgressBar != null) {
            tTProgressBar.setProgress(i);
        }
    }

    @Override // com.byazt.r.ix
    public void ix() {
        if (ut()) {
            tp.st(this.k, 8);
            tp.st(this.eb, 8);
            tp.st((View) this.re, 8);
            tp.st((View) this.l, 8);
            return;
        }
        tp.st((View) this.tp, 8);
        tp.eb(this.k);
        tp.eb(this.eb);
        ImageView imageView = this.re;
        if (imageView != null) {
            tp.eb(imageView);
        }
    }

    public void st(Context context, View view) {
        TTViewStub tTViewStub;
        if (view == null || context == null || (tTViewStub = this.oj) == null || tTViewStub.getParent() == null || this.jz != null) {
            return;
        }
        this.jz = this.oj.st();
        this.b = (RelativeLayout) view.findViewById(2114387953);
        this.f3808a = (RoundImageView) view.findViewById(2114387958);
        this.ja = (TextView) view.findViewById(2114387926);
        this.an = (TextView) view.findViewById(2114387877);
    }

    public void st(View view, Context context) {
        TTViewStub tTViewStub;
        if (view == null || context == null || (tTViewStub = this.mi) == null || tTViewStub.getParent() == null || this.dm != null) {
            return;
        }
        this.dm = this.mi.st();
        this.mi.setVisibility(0);
        this.lg = (ImageView) view.findViewById(2114387804);
        this.m = view.findViewById(2114387961);
        this.v = (RoundImageView) view.findViewById(2114387664);
        this.sl = (TextView) view.findViewById(2114387957);
        this.t = (TextView) view.findViewById(2114387764);
        this.ax = (TextView) view.findViewById(2114387686);
    }

    public boolean st(int i, com.byazt.o.k kVar, boolean z) {
        ek ekVar = this.gi;
        return ekVar == null || ekVar.st(i, kVar, z);
    }

    public void st(com.byazt.r.st stVar) {
        if (stVar instanceof ix) {
            this.qj = (ix) stVar;
            q();
        }
    }

    public void st(int i, int i2) {
        if (i == -1) {
            i = tp.k(this.dw);
        }
        if (i <= 0) {
            return;
        }
        this.iy = i;
        if (!v() && !m() && !this.x.contains(ix.st.fixedSize)) {
            this.f = mi(i);
        } else {
            this.f = i2;
        }
        ix(this.iy, this.f);
    }

    @Override // com.byazt.r.ix
    public void st() {
        st(false, this.jf);
        c();
    }

    @Override // com.byazt.r.ix
    public void st(boolean z) {
        this.ut = z;
    }

    public void st(final ImageView imageView, String str) {
        if (imageView == null || !com.byazt.agh.st.st(this.c) || com.byazt.agh.st.mi(this.c)) {
            return;
        }
        com.byazt.va.ix.st(str).config(Bitmap.Config.ARGB_4444).type(2).to(new x<Bitmap>() { // from class: com.byazt.sq.re.12
            @Override // com.byazt.mr.x
            public void onFailed(int i, String str2, Throwable th) {
            }

            @Override // com.byazt.mr.x
            public void onSuccess(e<Bitmap> eVar) {
                Bitmap result;
                if (eVar == null || (result = eVar.getResult()) == null) {
                    return;
                }
                final Bitmap st = com.byazt.qh.ix.st(re.this.dw, result, 25);
                com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.sq.re.12.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (st != null) {
                            imageView.setBackground(new BitmapDrawable(st));
                        }
                    }
                });
            }
        }, 4);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @SuppressLint({"ClickableViewAccessibility"})
    public void st(zw zwVar, WeakReference<Context> weakReference, boolean z) {
        String str;
        zw zwVar2;
        if (zwVar == null || ut()) {
            return;
        }
        st(false, this.jf);
        if (com.byazt.sqp.st.st(zwVar)) {
            st(jf.getContext(), this.st);
            f();
            return;
        }
        st(this.st, jf.getContext());
        View view = this.dm;
        if (view != null) {
            tp.st(view, 0);
        }
        ImageView imageView = this.lg;
        if (imageView != null) {
            tp.st((View) imageView, 0);
        }
        if (uh.l(this.c)) {
            ix(this.st, jf.getContext());
            tp.st(this.m, 8);
            tp.st((View) this.lg, 0);
            tp.st(this.by, 0);
            tp.st((View) this.j, 0);
            tp.st((View) this.yq, 0);
            if (this.yq != null && com.byazt.hd.e.l(jf.getContext()) == 0) {
                tp.st((View) this.yq, 8);
            }
            View view2 = this.dm;
            if (view2 != null) {
                view2.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.sq.re.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        com.byazt.r.l lVar = re.this.wy;
                        if (lVar != null) {
                            ((com.byazt.r.st) lVar).st();
                            com.byazt.ai.st stVar = re.this.vr;
                            if (stVar != null) {
                                stVar.st();
                            }
                        }
                    }
                });
            }
            if (this.lg != null && !TextUtils.isEmpty(ez.ix(this.c))) {
                if (com.byazt.agh.st.ix(zwVar)) {
                    com.byazt.va.ix.st(ez.ix(this.c)).to(this.lg);
                    st(this.lg, ez.ix(this.c));
                } else {
                    com.byazt.b.ix.st(2147483647L, ez.st(this.c), new ix.InterfaceC0109ix() { // from class: com.byazt.sq.re.3
                        @Override // com.byazt.b.ix.InterfaceC0109ix
                        public void st(Bitmap bitmap) {
                            if (bitmap == null) {
                                com.byazt.va.ix.st(ez.ix(re.this.c)).to(re.this.lg);
                                return;
                            }
                            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) re.this.lg.getLayoutParams();
                            if (bitmap.getWidth() > bitmap.getHeight()) {
                                float height = (bitmap.getHeight() * tp.k(jf.getContext())) / bitmap.getWidth();
                                layoutParams.width = tp.k(jf.getContext());
                                layoutParams.height = (int) height;
                                layoutParams.addRule(13);
                                re.this.lg.setLayoutParams(layoutParams);
                            }
                            re.this.lg.setImageBitmap(bitmap);
                        }
                    });
                }
            }
        } else {
            tp.st(this.m, 0);
            if (this.lg != null && !TextUtils.isEmpty(ez.ix(this.c))) {
                com.byazt.va.ix.st(ez.ix(this.c)).to(this.lg);
                st(this.lg, ez.ix(this.c));
            }
            if (yq()) {
                this.m.post(new Runnable() { // from class: com.byazt.sq.re.4
                    @Override // java.lang.Runnable
                    public void run() {
                        re.this.j();
                    }
                });
            }
        }
        if (!TextUtils.isEmpty(zwVar.ce())) {
            str = zwVar.ce();
        } else if (!TextUtils.isEmpty(zwVar.af())) {
            str = zwVar.af();
        } else if (!TextUtils.isEmpty(zwVar.gc())) {
            str = zwVar.gc();
        } else {
            str = "";
        }
        if (this.v != null && (zwVar2 = this.c) != null && zwVar2.nx() != null && this.c.nx().st() != null) {
            tp.st((View) this.v, 0);
            tp.st((View) this.sl, 4);
            com.byazt.va.ix.st(this.c.nx()).to(this.v);
            if (wy()) {
                this.v.setOnClickListener(this.y);
                this.v.setOnTouchListener(this.y);
            } else {
                this.v.setOnClickListener(this.mp);
                this.v.setOnTouchListener(this.mp);
            }
        } else if (!TextUtils.isEmpty(str)) {
            tp.st((View) this.v, 4);
            tp.st((View) this.sl, 0);
            TextView textView = this.sl;
            if (textView != null) {
                textView.setText(str.substring(0, 1));
                if (wy()) {
                    this.sl.setOnClickListener(this.y);
                    this.sl.setOnTouchListener(this.y);
                } else {
                    this.sl.setOnClickListener(this.mp);
                    this.sl.setOnTouchListener(this.mp);
                }
            }
        }
        if (this.t != null && !TextUtils.isEmpty(str)) {
            this.t.setText(str);
        }
        tp.st((View) this.t, 0);
        tp.st((View) this.ax, 0);
        String vf = zwVar.vf();
        if (TextUtils.isEmpty(vf)) {
            int hb = zwVar.hb();
            if (hb == 4) {
                vf = "立即下载";
            } else if (hb != 5) {
                vf = "查看详情";
            } else {
                vf = "立即拨打";
            }
        }
        TextView textView2 = this.ax;
        if (textView2 != null) {
            textView2.setText(vf);
            this.ax.setOnClickListener(this.mp);
            this.ax.setOnTouchListener(this.mp);
        }
        TextView textView3 = this.j;
        if (textView3 != null) {
            textView3.setText(vf);
            this.j.setOnClickListener(this.mp);
            this.j.setOnTouchListener(this.mp);
        }
        if (this.ut) {
            return;
        }
        dm(4);
    }

    @Override // com.byazt.u.st
    public void st(SurfaceTexture surfaceTexture, int i, int i2) {
        this.i = true;
        if (jf()) {
            this.qj.st(this, surfaceTexture);
        }
    }

    @Override // com.byazt.u.st
    public boolean st(SurfaceTexture surfaceTexture) {
        this.i = false;
        if (!jf()) {
            return true;
        }
        this.qj.ix(this, surfaceTexture);
        return true;
    }

    public void st(boolean z, boolean z2, boolean z3) {
        tp.st((View) this.ek, 0);
        tp.st((View) this.l, (z && (tp.k(this.k) && tp.k(this.tp))) ? 0 : 8);
    }

    public void st(boolean z, boolean z2) {
        tp.st((View) this.ek, z ? 0 : 8);
        tp.st((View) this.l, 8);
    }

    public void st(com.byazt.ai.st stVar) {
        this.vr = stVar;
        com.byazt.rv.st stVar2 = this.mp;
        if (stVar2 != null) {
            ((com.byazt.sn.st) stVar2.st(com.byazt.sn.st.class)).st(stVar);
        }
    }

    @Override // com.byazt.r.ix
    public void st(Drawable drawable) {
        View view = this.st;
        if (view != null) {
            view.setBackgroundDrawable(drawable);
        }
    }

    @Override // com.byazt.r.ix
    public void st(int i) {
        tp.st((View) this.rt, i);
    }

    public void st(st.InterfaceC0307st interfaceC0307st) {
        this.au = interfaceC0307st;
        com.byazt.sv.l lVar = this.ab;
        if (lVar != null) {
            lVar.st(interfaceC0307st);
        }
    }
}
