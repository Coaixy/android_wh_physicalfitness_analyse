package com.byazt.sq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.byazt.aji.NativeExpressVideoView;
import com.byazt.hd.ab;
import com.byazt.hd.ax;
import com.byazt.hd.i;
import com.byazt.hd.lg;
import com.byazt.hv.jf;
import com.byazt.iv.g;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.iv.vr;
import com.byazt.mr.e;
import com.byazt.mr.x;
import com.byazt.nf.m;
import com.byazt.nf.v;
import com.byazt.qe.dm;
import com.byazt.qkd.iy;
import com.byazt.r.l;
import com.byazt.sq.k;
import com.byazt.tmb.a;
import com.byazt.tmb.ek;
import com.byazt.tmb.ez;
import com.byazt.tmb.zw;
import com.byazt.tz.TTViewStub;
import com.byazt.uj.t;
import com.byazt.zp.GifView;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 509, 2410})
@SuppressLint({"ViewConstructor"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class NativeVideoTsView extends FrameLayout implements l.st, ab.st, k.st {
    public static volatile com.byazt.yk.l nh;

    /* renamed from: a, reason: collision with root package name */
    public View.OnAttachStateChangeListener f3805a;
    public final ab ab;
    public dm an;
    public boolean au;
    public boolean ax;
    public ViewTreeObserver b;
    public l.InterfaceC0262l by;
    public boolean c;
    public volatile boolean d;
    public boolean dm;
    public boolean ds;
    public boolean dw;
    public int e;
    public com.byazt.r.l eb;
    public String ek;
    public boolean f;
    public final AtomicBoolean g;
    public NativeExpressVideoView gi;
    public boolean gu;
    public boolean i;
    public boolean ix;
    public AtomicBoolean iy;
    public boolean j;
    public ViewGroup ja;
    public String jf;
    public ViewTreeObserver.OnGlobalLayoutListener jz;
    public zw k;
    public final Context l;
    public boolean lg;
    public RelativeLayout m;
    public FrameLayout mi;
    public final String mp;
    public AtomicBoolean o;
    public l oj;
    public boolean p;
    public boolean px;
    public k q;
    public boolean qj;
    public ViewGroup re;
    public boolean rt;
    public ix s;
    public ImageView sl;
    public boolean sp;
    public boolean st;
    public ImageView t;
    public int tp;
    public int uh;
    public long ut;
    public ImageView v;
    public long vr;
    public boolean wy;
    public boolean x;
    public TTViewStub y;
    public boolean yq;
    public long z;
    public boolean zw;

    @com.byazt.od.st(st = {0, 1, 509, 1616})
    public class ix implements Runnable {
        public volatile boolean ix;

        private ix() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeVideoTsView.this.ix(this.ix);
        }

        public Runnable st(boolean z) {
            this.ix = z;
            return this;
        }
    }

    public interface k {
        void st(boolean z, long j, long j2, long j3, boolean z2, boolean z3);
    }

    @com.byazt.od.st(st = {0, 1, 509, 1033})
    public static class l implements x {
        public String eb;
        public WeakReference<ViewGroup> ix;
        public zw k;
        public WeakReference<GifView> l = new WeakReference<>(null);
        public int mi;
        public int re;
        public ek st;

        public l(ek ekVar, ViewGroup viewGroup, zw zwVar, String str, int i, int i2) {
            this.st = ekVar;
            this.ix = new WeakReference<>(viewGroup);
            this.k = zwVar;
            this.eb = str;
            this.re = i;
            this.mi = i2;
        }

        @Override // com.byazt.mr.x
        public void onFailed(int i, String str, Throwable th) {
            ax.k("copflg", "fail: ".concat(String.valueOf(str)));
            GifView gifView = this.l.get();
            if (gifView != null) {
                gifView.setVisibility(8);
            }
            com.byazt.zc.k.st(this.k, this.eb, 2);
        }

        @Override // com.byazt.mr.x
        public void onSuccess(final e eVar) {
            try {
                ViewGroup viewGroup = this.ix.get();
                if (viewGroup == null) {
                    return;
                }
                viewGroup.postDelayed(new Runnable() { // from class: com.byazt.sq.NativeVideoTsView.l.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            ViewGroup viewGroup2 = (ViewGroup) l.this.ix.get();
                            if (viewGroup2 == null) {
                                return;
                            }
                            Context context = viewGroup2.getContext();
                            l lVar = l.this;
                            lVar.st(context, lVar.st, eVar, viewGroup2);
                        } catch (Exception e) {
                            ax.st(e);
                        }
                    }
                }, 100L);
            } catch (Exception e) {
                onFailed(1002, "", e);
            }
        }

        private int st() {
            if (this.st.re() > 0.0d) {
                return (int) (this.mi * this.st.re());
            }
            return this.mi / 2;
        }

        private void st(Context context, FrameLayout.LayoutParams layoutParams, int i) {
            if (this.st.l() == 2) {
                layoutParams.gravity = 8388693;
                layoutParams.rightMargin = i;
                layoutParams.bottomMargin = i;
            } else {
                layoutParams.gravity = 8388659;
                layoutParams.leftMargin = i;
                layoutParams.topMargin = tp.l(context, 19.0f);
            }
        }

        private void st(Object obj, e eVar, GifView gifView) {
            if (obj instanceof byte[]) {
                if (eVar.isGif()) {
                    gifView.st((byte[]) obj, false);
                    gifView.setRepeatConfig(false);
                } else {
                    gifView.setImageDrawable(g.st((byte[]) obj, 0));
                }
            }
        }

        private void st(GifView gifView) {
            if (gifView == null || gifView.getParent() == null) {
                return;
            }
            ((ViewGroup) gifView.getParent()).removeView(gifView);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void st(Context context, ek ekVar, e eVar, ViewGroup viewGroup) {
            FrameLayout.LayoutParams layoutParams;
            GifView gifView = new GifView(context);
            gifView.setAdjustViewBounds(true);
            gifView.setBackgroundColor(0);
            int l = tp.l(context, 12.0f);
            this.re = viewGroup.getWidth() <= 0 ? this.re : viewGroup.getWidth();
            this.mi = viewGroup.getHeight() <= 0 ? this.mi : viewGroup.getHeight();
            int st = st();
            if (ekVar.st() == 3) {
                if (st > tp.l(context, 88.0f)) {
                    st = tp.l(context, 88.0f);
                }
            } else if (ekVar.st() == 4 && st > tp.l(context, 178.0f)) {
                st = tp.l(context, 178.0f);
            }
            int i = this.re - l;
            int mi = (int) (st * ekVar.mi());
            if (mi > i && mi > 0 && i > 0) {
                layoutParams = new FrameLayout.LayoutParams(i, -2);
            } else {
                layoutParams = new FrameLayout.LayoutParams(-2, st);
            }
            st(context, layoutParams, l);
            gifView.setVisibility(0);
            st(eVar.getResult(), eVar, gifView);
            st(this.l.get());
            viewGroup.addView(gifView, layoutParams);
            this.l = new WeakReference<>(gifView);
            com.byazt.zc.k.st(this.k, this.eb, 0);
        }
    }

    public interface st {
        void st(View view, int i);
    }

    public NativeVideoTsView(Context context, zw zwVar) {
        this(context, zwVar, false, false);
    }

    private void ab() {
        if (iy()) {
            return;
        }
        if (nh == null) {
            nh = getKvCache();
        }
        nh.put("key_video_isfromvideodetailpage", false);
        nh.put("key_video_is_from_detail_page", false);
    }

    private void c() {
        com.byazt.r.l lVar = this.eb;
        if (lVar == null) {
            return;
        }
        lVar.k(this.st);
        ((com.byazt.sq.k) this.eb).st((k.st) this);
        this.eb.st(this);
    }

    private void dm() {
        st(0L, 0);
        this.by = null;
    }

    private boolean dw() {
        return TextUtils.equals(this.ek, "splash_ad") || TextUtils.equals(this.ek, "cache_splash_ad");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.byazt.yk.l getKvCache() {
        return vr.st("sp_multi_native_video_data");
    }

    private void gi() {
        boolean qj = qj();
        if (this.d && qj) {
            com.byazt.r.l lVar = this.eb;
            if (lVar instanceof com.byazt.sq.k) {
                ((com.byazt.sq.k) lVar).z();
            }
            this.d = false;
        } else {
            if (this.s == null) {
                this.s = new ix();
            } else {
                lg.ix().removeCallbacks(this.s);
            }
            this.s.st(qj);
            lg.ix().post(this.s);
        }
        this.ab.sendEmptyMessageDelayed(1, this.vr);
    }

    private void i() {
        addView(st(this.l));
        B_();
    }

    private void mp() {
        if (nh == null) {
            nh = getKvCache();
        }
        com.byazt.r.l lVar = this.eb;
        if (lVar == null || iy() || !nh.get("key_video_is_update_flag", false)) {
            return;
        }
        boolean z = nh.get("key_native_video_complete", false);
        long j = nh.get("key_video_current_play_position", -1L);
        long j2 = nh.get("key_video_total_play_duration", lVar.ax() + lVar.sl());
        long j3 = nh.get("key_video_duration", lVar.ax());
        lVar.l(z);
        if (z) {
            lVar.ix(j3);
        } else {
            lVar.ix(j);
        }
        lVar.l(j2);
        lVar.k(j3);
        nh.put("key_video_is_update_flag", false);
    }

    private void p() {
        if (!(this instanceof NativeDrawVideoTsView) || this.iy.get() || com.byazt.hv.dm.iy().tp() == null) {
            return;
        }
        this.t.setImageBitmap(com.byazt.hv.dm.iy().tp());
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.t.getLayoutParams();
        int l2 = tp.l(getContext(), this.e);
        layoutParams.width = l2;
        layoutParams.height = l2;
        this.t.setLayoutParams(layoutParams);
        this.iy.set(true);
    }

    private boolean qj() {
        View view;
        if (!v.st(this.k)) {
            view = this;
        } else if (a.st(this.k) == 2) {
            view = this.gi;
        } else {
            ViewParent parent = getParent();
            view = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        }
        return com.byazt.hv.vr.ix(view, com.byazt.yg.l.st().st(50, this.k), 5);
    }

    private void ut() {
        tp.eb(this.sl);
        tp.eb(this.m);
    }

    private boolean vr() {
        return 5 == jf.ix().re(uh.sl(this.k));
    }

    private void wy() {
        if (this.ja == null) {
            return;
        }
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                viewGroup.setClipChildren(false);
                if (viewGroup.hashCode() == this.ja.hashCode()) {
                    this.ja.hashCode();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
        ViewTreeObserver viewTreeObserver = this.b;
        if (viewTreeObserver == null || (onGlobalLayoutListener = this.jz) == null) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    private boolean y() {
        return 2 == jf.ix().re(uh.sl(this.k));
    }

    private boolean z() {
        if (iy()) {
            return false;
        }
        if (nh == null) {
            nh = getKvCache();
        }
        return nh.get("key_video_is_from_detail_page", false) || nh.get("key_video_isfromvideodetailpage", false);
    }

    public void B_() {
        this.eb = st(this.l, this.mi, this.k, this.ek, !iy(), this.x, this.c);
        c();
        this.f3805a = new View.OnAttachStateChangeListener() { // from class: com.byazt.sq.NativeVideoTsView.3
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                NativeVideoTsView nativeVideoTsView = NativeVideoTsView.this;
                nativeVideoTsView.b = nativeVideoTsView.re.getViewTreeObserver();
                if (NativeVideoTsView.this.b == null || NativeVideoTsView.this.jz == null) {
                    return;
                }
                NativeVideoTsView.this.b.addOnGlobalLayoutListener(NativeVideoTsView.this.jz);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                NativeVideoTsView.this.x();
            }
        };
        this.jz = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.sq.NativeVideoTsView.4
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int width = NativeVideoTsView.this.re.getWidth();
                int height = NativeVideoTsView.this.re.getHeight();
                ((com.byazt.sq.k) NativeVideoTsView.this.eb).st(width, height);
                NativeVideoTsView.this.x();
                NativeVideoTsView.this.ix(width, height);
            }
        };
    }

    public void C_() {
        tp.st((View) this.m, 8);
        l.InterfaceC0262l interfaceC0262l = this.by;
        if (interfaceC0262l != null && !this.ds) {
            this.ds = true;
            interfaceC0262l.q_();
        }
        tp.st((View) this.m, 8);
        dm dmVar = this.an;
        if (dmVar != null) {
            dmVar.st();
        }
    }

    public void ax() {
        if (!this.g.get()) {
            this.g.set(true);
            if (this.eb != null) {
                ab abVar = this.ab;
                if (abVar != null) {
                    abVar.removeCallbacksAndMessages(null);
                }
                this.eb.st(true, 3);
            }
        }
        this.o.set(false);
    }

    public boolean e() {
        return this.dm;
    }

    public void eb() {
        this.q = null;
        f();
        ax();
    }

    public boolean ek() {
        return this.st;
    }

    public void f() {
        com.byazt.r.ix f;
        com.byazt.r.l lVar = this.eb;
        if (lVar == null || (f = lVar.f()) == null) {
            return;
        }
        f.st();
        View l2 = f.l();
        if (l2 != null) {
            l2.setVisibility(8);
            if (l2.getParent() != null) {
                ((ViewGroup) l2.getParent()).removeView(l2);
            }
        }
    }

    public void g() {
        ab abVar = this.ab;
        if (abVar != null) {
            abVar.removeCallbacksAndMessages(null);
        }
    }

    public com.byazt.r.l getNativeVideoController() {
        return this.eb;
    }

    public boolean getVideoError() {
        return this.p;
    }

    public boolean iy() {
        return this.ix;
    }

    @Override // com.byazt.sq.k.st
    public void lg() {
        this.d = true;
        if (this.ab.hasMessages(1)) {
            return;
        }
        this.ab.sendEmptyMessage(1);
    }

    public boolean m() {
        return this.px;
    }

    public void mi() {
        zw zwVar = this.k;
        if (zwVar == null) {
            return;
        }
        int re = jf.ix().re(uh.sl(zwVar));
        if (re == 1) {
            this.st = com.byazt.hd.e.k(this.l);
        } else if (re == 2) {
            this.st = com.byazt.hd.e.eb(this.l) || com.byazt.hd.e.k(this.l) || com.byazt.hd.e.re(this.l) || com.byazt.hd.e.l(jf.getContext()) == 1;
        } else if (re == 3) {
            this.st = false;
        } else if (re == 4) {
            this.f = true;
        } else if (re == 5) {
            this.st = com.byazt.hd.e.k(this.l) || com.byazt.hd.e.re(this.l);
        }
        if (this.ix) {
            this.dm = false;
        } else {
            this.dm = this.k.er() == 1;
        }
        if ("splash_ad".equals(this.ek)) {
            this.st = true;
            this.dm = true;
        }
        com.byazt.r.l lVar = this.eb;
        if (lVar != null) {
            lVar.k(this.st);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        View.OnAttachStateChangeListener onAttachStateChangeListener;
        super.onAttachedToWindow();
        if (this.zw) {
            ViewGroup viewGroup = this.re;
            if (viewGroup != null && (onAttachStateChangeListener = this.f3805a) != null) {
                viewGroup.addOnAttachStateChangeListener(onAttachStateChangeListener);
            }
            k();
            com.byazt.ox.dm.st(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        View.OnAttachStateChangeListener onAttachStateChangeListener;
        super.onDetachedFromWindow();
        ViewGroup viewGroup = this.re;
        if (viewGroup != null && (onAttachStateChangeListener = this.f3805a) != null) {
            viewGroup.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        eb();
        this.oj = null;
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        if (this.zw) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        v();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        eb();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        com.byazt.r.l lVar;
        com.byazt.r.l lVar2;
        com.byazt.r.l lVar3;
        com.byazt.r.l lVar4;
        super.onWindowFocusChanged(z);
        if (this.zw) {
            this.j = z;
            mp();
            if (z() && (lVar4 = this.eb) != null && lVar4.g()) {
                ab();
                tp.st((View) this.m, 8);
                k(true);
                dm();
                return;
            }
            mi();
            if (!iy() && ek() && (lVar2 = this.eb) != null && !lVar2.e()) {
                if (this.ab != null) {
                    if (z && (lVar3 = this.eb) != null && !lVar3.g()) {
                        this.ab.obtainMessage(1).sendToTarget();
                        return;
                    } else {
                        this.ab.removeMessages(1);
                        ix(false);
                        return;
                    }
                }
                return;
            }
            if (ek()) {
                return;
            }
            if (!z && (lVar = this.eb) != null && lVar.iy() != null && this.eb.iy().isPlaying()) {
                this.ab.removeMessages(1);
                ix(false);
            } else if (z) {
                this.ab.obtainMessage(1).sendToTarget();
            }
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        com.byazt.r.l lVar;
        com.byazt.r.l lVar2;
        com.byazt.r.l lVar3;
        super.onWindowVisibilityChanged(i);
        if (this.zw) {
            wy();
            mp();
            if (this.au) {
                this.au = i == 0;
            }
            if (z() && (lVar3 = this.eb) != null && lVar3.g()) {
                ab();
                tp.st((View) this.m, 8);
                k(true);
                dm();
                return;
            }
            mi();
            if (iy() || !ek() || (lVar = this.eb) == null || lVar.e() || this.k == null) {
                return;
            }
            boolean ix2 = com.byazt.hv.vr.ix(this, com.byazt.yg.l.st().st(20, this.k), 5);
            isShown();
            if (this.qj && ez.ek(this.k) != null && ix2) {
                com.byazt.o.re st2 = ez.st(4, this.k);
                st2.setCid(this.k.yj());
                st2.setWidth(this.re.getWidth());
                st2.setHeight(this.re.getHeight());
                st2.setLogExtra(this.k.oe());
                st2.setCurrent(this.z);
                st2.setQuiet(e());
                st(st2);
                tp.st((View) this.m, 8);
            } else {
                try {
                    StringBuilder sb = new StringBuilder("onWindowVisibilityChanged materialMeta.getVideo() is null ");
                    sb.append(this.m == null);
                    sb.append(PPSLabelView.Code);
                    sb.append(this.au);
                    sb.append(PPSLabelView.Code);
                    sb.append(hashCode());
                    ax.k("NativeVideoAdView", sb.toString());
                    if (this.au && this.m == null) {
                        sl();
                        tp.st((View) this.m, 0);
                    }
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
            if (i != 0 || !this.j || this.ab == null || (lVar2 = this.eb) == null || lVar2.g()) {
                return;
            }
            this.ab.obtainMessage(1).sendToTarget();
        }
    }

    public void q() {
        if (this.eb != null) {
            ut();
            this.eb.ix();
        }
    }

    public void setAdCreativeClickListener(st stVar) {
        com.byazt.r.l lVar = this.eb;
        if (lVar != null) {
            ((com.byazt.sq.k) lVar).st(stVar);
        }
    }

    public void setComplete(boolean z) {
        com.byazt.r.l lVar = this.eb;
        if (lVar != null) {
            lVar.l(z);
        }
    }

    public void setControllerStatusCallBack(k kVar) {
        this.q = kVar;
    }

    public void setDrawVideoListener(com.byazt.ai.st stVar) {
        com.byazt.r.l lVar = this.eb;
        if (lVar != null) {
            ((com.byazt.sq.k) lVar).st(stVar);
        }
    }

    public void setEasyPlayableEventSender(dm dmVar) {
        this.an = dmVar;
    }

    public void setEnableAutoCheck(boolean z) {
        this.zw = z;
    }

    public void setEnableBlur(boolean z) {
        this.lg = z;
    }

    public void setIsAutoPlay(boolean z) {
        zw zwVar;
        if (this.wy || (zwVar = this.k) == null) {
            return;
        }
        int re = jf.ix().re(uh.sl(zwVar));
        if (z && re != 4 && (!com.byazt.hd.e.eb(this.l) ? !(!com.byazt.hd.e.re(this.l) ? com.byazt.hd.e.k(this.l) : y() || vr()) : !y())) {
            z = false;
        }
        this.st = z;
        com.byazt.r.l lVar = this.eb;
        if (lVar != null) {
            lVar.k(z);
        }
        if (this.st) {
            tp.st((View) this.m, 8);
        } else {
            sl();
            RelativeLayout relativeLayout = this.m;
            if (relativeLayout != null) {
                tp.st((View) relativeLayout, 0);
                if (ez.ek(this.k) != null) {
                    com.byazt.va.ix.st(ez.ix(this.k)).to(this.v);
                    st(this.v, ez.ix(this.k));
                } else {
                    ax.k("NativeVideoAdView", "attachTask materialMeta.getVideo() is null !!");
                }
            }
        }
        this.wy = true;
    }

    public void setIsQuiet(boolean z) {
        this.dm = z;
        com.byazt.r.l lVar = this.eb;
        if (lVar != null) {
            lVar.ix(z);
        }
    }

    public void setMaterialMeta(zw zwVar) {
        this.k = zwVar;
    }

    public void setNativeExpressVideoView(NativeExpressVideoView nativeExpressVideoView) {
        this.gi = nativeExpressVideoView;
    }

    public void setNativeRenderAd(boolean z) {
        this.px = z;
    }

    public void setNativeVideoAdListener(l.st stVar) {
        com.byazt.r.l lVar = this.eb;
        if (lVar != null) {
            lVar.st(stVar);
        }
    }

    public void setNativeVideoController(com.byazt.r.l lVar) {
        this.eb = lVar;
    }

    public void setNeedNativeVideoPlayBtnVisible(boolean z) {
        this.ax = z;
    }

    public void setVideoAdClickListenerTTNativeAd(t tVar) {
        com.byazt.r.l lVar = this.eb;
        if (lVar != null) {
            ((com.byazt.sq.k) lVar).st(tVar);
        }
    }

    public void setVideoAdInteractionListener(l.InterfaceC0262l interfaceC0262l) {
        this.by = interfaceC0262l;
    }

    public void setVideoAdLoadListener(l.k kVar) {
        com.byazt.r.l lVar = this.eb;
        if (lVar != null) {
            lVar.st(kVar);
        }
    }

    public void setVideoCacheUrl(String str) {
        this.jf = str;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 4 || i == 8) {
            ax();
        }
    }

    public void sl() {
        TTViewStub tTViewStub;
        if (dw() || this.l == null || (tTViewStub = this.y) == null || tTViewStub.getParent() == null || this.k == null || this.m != null) {
            return;
        }
        if (this.y.getParent() != null && (this.y.getParent() instanceof ViewGroup)) {
            this.m = (RelativeLayout) this.y.st();
        }
        this.v = (ImageView) findViewById(2114387954);
        ImageView imageView = (ImageView) findViewById(2114387847);
        this.t = imageView;
        if (this.ax) {
            tp.st((View) imageView, 0);
        }
        if (!TextUtils.isEmpty(ez.ix(this.k))) {
            com.byazt.va.ix.st(ez.ix(this.k)).to(this.v);
            st(this.v, ez.ix(this.k));
        }
        p();
    }

    public boolean t() {
        zw zwVar = this.k;
        return zwVar != null && zwVar.ik() == 4 && a.st(this.k) == 1 && !TextUtils.equals("draw_ad", this.ek);
    }

    public void v() {
        k kVar;
        com.byazt.r.l lVar;
        if (this.ix || (kVar = this.q) == null || (lVar = this.eb) == null) {
            return;
        }
        kVar.st(lVar.g(), this.eb.ax(), this.eb.ax() + this.eb.sl(), this.eb.v(), this.st, this.dm);
    }

    public NativeVideoTsView(Context context) {
        this(context, null, false, false);
    }

    public void ix(long j, int i) {
        this.p = true;
    }

    public void k() {
        com.byazt.r.l lVar = this.eb;
        if (lVar == null) {
            B_();
        } else if ((lVar instanceof com.byazt.sq.k) && !iy()) {
            ((com.byazt.sq.k) this.eb).zw();
        }
        if (this.eb == null || !this.g.get()) {
            return;
        }
        this.g.set(false);
        mi();
        if (!ek()) {
            if (this.eb.g()) {
                k(true);
                return;
            }
            ax.st("NativeVideoAdView", "attachTask.......mRlImgCover.....VISIBLE");
            sl();
            tp.st((View) this.m, 0);
            return;
        }
        ImageView imageView = this.sl;
        if (imageView != null) {
            tp.st((View) imageView, 8);
        }
        if (ez.ek(this.k) == null) {
            ax.k("NativeVideoAdView", "attachTask materialMeta.getVideo() is null !!");
            return;
        }
        com.byazt.o.re st2 = ez.st(4, this.k);
        st2.setCid(this.k.yj());
        st2.setWidth(this.re.getWidth());
        st2.setHeight(this.re.getHeight());
        st2.setLogExtra(this.k.oe());
        st2.setCurrent(0L);
        st2.setAudio(v.st(this.k));
        st2.setQuiet(e());
        if (dw()) {
            String splashCacheDir = m.st(0).getSplashCacheDir();
            if (this.k.zg()) {
                splashCacheDir = m.st();
            }
            st2.setCacheParentDir(splashCacheDir);
        }
        st(st2);
        this.eb.l(false);
    }

    public void l(boolean z) {
        dm dmVar = this.an;
        if (dmVar != null) {
            dmVar.st(z);
        }
    }

    public NativeVideoTsView(Context context, zw zwVar, boolean z, boolean z2) {
        this(context, zwVar, z, z2, "embeded_ad", false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(int i, int i2) {
        if (iy()) {
            return;
        }
        zw zwVar = this.k;
        ek wl = zwVar == null ? null : zwVar.wl();
        if (wl != null && i2 > 0) {
            if (!wl.dm()) {
                com.byazt.zc.k.st(this.k, this.ek, 1);
                return;
            }
            this.uh = i;
            this.tp = i2;
            if (this.oj == null) {
                this.oj = new l(wl, this.re, this.k, this.ek, i, i2);
            }
            com.byazt.va.ix.st(wl.eb()).type(3).config(Bitmap.Config.RGB_565).to(this.oj);
        }
    }

    public NativeVideoTsView(Context context, zw zwVar, String str, boolean z, boolean z2) {
        this(context, zwVar, false, false, str, z, z2);
    }

    public NativeVideoTsView(Context context, zw zwVar, boolean z, boolean z2, String str, boolean z3, boolean z4) {
        super(context);
        this.st = true;
        this.dm = true;
        this.ix = false;
        this.i = false;
        this.p = false;
        this.x = false;
        this.c = true;
        this.dw = false;
        this.ax = true;
        this.ek = "embeded_ad";
        this.e = 50;
        this.qj = true;
        this.iy = new AtomicBoolean(false);
        this.wy = false;
        this.mp = com.byazt.iv.v.ix();
        this.f = false;
        this.vr = 50L;
        this.ut = 500L;
        this.j = true;
        this.yq = false;
        this.zw = true;
        this.gu = true;
        this.sp = false;
        this.g = new AtomicBoolean(false);
        this.au = true;
        this.d = false;
        this.o = new AtomicBoolean(false);
        this.ek = str;
        this.l = context;
        this.k = zwVar;
        this.ix = z;
        this.dw = z2;
        this.x = z3;
        this.c = z4;
        this.ab = new ab(com.byazt.nf.mi.ix(), this);
        setContentDescription("NativeVideoAdView");
        mi();
        i();
        com.byazt.nf.mi.ix(new com.byazt.id.lg("ts_video") { // from class: com.byazt.sq.NativeVideoTsView.1
            @Override // java.lang.Runnable
            public void run() {
                if (NativeVideoTsView.nh == null) {
                    com.byazt.yk.l unused = NativeVideoTsView.nh = NativeVideoTsView.this.getKvCache();
                }
            }
        });
    }

    @Override // com.byazt.r.l.st
    public void st(long j, int i) {
        this.sp = true;
        l.InterfaceC0262l interfaceC0262l = this.by;
        if (interfaceC0262l != null) {
            interfaceC0262l.t_();
        }
    }

    @Override // com.byazt.r.l.st
    public void st() {
        if (this.by == null || !dw()) {
            return;
        }
        this.by.t_();
    }

    @Override // com.byazt.r.l.st
    public void st(long j, long j2) {
        com.byazt.r.l lVar;
        if (j != j2) {
            this.sp = false;
        }
        l.InterfaceC0262l interfaceC0262l = this.by;
        if (interfaceC0262l != null) {
            interfaceC0262l.st(j, j2);
        }
        if (qj() || (lVar = this.eb) == null) {
            return;
        }
        lVar.re();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(boolean z) {
        if (this.sp || this.i == z) {
            return;
        }
        if (!z) {
            lg.ix().removeCallbacks(this.s);
        }
        this.i = z;
        l(z);
        if (this.k == null || this.eb == null) {
            return;
        }
        boolean z2 = z();
        ab();
        if (z2 && this.eb.g()) {
            k(true);
            dm();
            return;
        }
        if (z && !this.eb.g() && !this.eb.e()) {
            if (this.eb.iy() != null && this.eb.iy().isPaused()) {
                if (this.st) {
                    if ("ALP-AL00".equals(this.mp)) {
                        this.eb.dm();
                    } else {
                        ((com.byazt.sq.k) this.eb).re(z2);
                    }
                    l.InterfaceC0262l interfaceC0262l = this.by;
                    if (interfaceC0262l != null) {
                        interfaceC0262l.s_();
                        return;
                    }
                    return;
                }
                this.i = false;
                return;
            }
            if (this.st && this.eb.iy() == null) {
                if (!this.g.get()) {
                    this.g.set(true);
                }
                this.o.set(false);
                k();
                return;
            }
            return;
        }
        if (this.eb.iy() == null || !this.eb.iy().isPlaying()) {
            return;
        }
        this.eb.re();
        l.InterfaceC0262l interfaceC0262l2 = this.by;
        if (interfaceC0262l2 != null) {
            interfaceC0262l2.r_();
        }
    }

    private View st(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        frameLayout.setId(2114387848);
        layoutParams.gravity = 17;
        frameLayout.setVisibility(8);
        this.re = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        frameLayout2.setId(2114387756);
        layoutParams2.gravity = 17;
        frameLayout2.setLayoutParams(layoutParams2);
        frameLayout.addView(frameLayout2);
        this.mi = frameLayout2;
        TTViewStub tTViewStub = new TTViewStub(context, new com.byazt.sts.eb());
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        tTViewStub.setId(2114387607);
        tTViewStub.setLayoutParams(layoutParams3);
        frameLayout.addView(tTViewStub);
        this.y = tTViewStub;
        return frameLayout;
    }

    public void k(boolean z) {
        com.byazt.r.l lVar = this.eb;
        if (lVar != null) {
            lVar.l(z);
            com.byazt.r.ix f = this.eb.f();
            if (f != null) {
                f.ix();
                View l2 = f.l();
                if (l2 != null) {
                    if (l2.getParent() != null) {
                        ((ViewGroup) l2.getParent()).removeView(l2);
                    }
                    l2.setVisibility(0);
                    addView(l2);
                    f.st(this.k, new WeakReference<>(this.l), false);
                }
            }
        }
    }

    public void st(final ImageView imageView, String str) {
        if (imageView == null || !com.byazt.agh.st.st(this.k) || com.byazt.agh.st.mi(this.k)) {
            return;
        }
        com.byazt.va.ix.st(str).config(Bitmap.Config.ARGB_4444).type(2).to(new x<Bitmap>() { // from class: com.byazt.sq.NativeVideoTsView.2
            @Override // com.byazt.mr.x
            public void onFailed(int i, String str2, Throwable th) {
            }

            @Override // com.byazt.mr.x
            public void onSuccess(e<Bitmap> eVar) {
                Bitmap result;
                if (eVar == null || (result = eVar.getResult()) == null) {
                    return;
                }
                final Bitmap st2 = com.byazt.qh.ix.st(NativeVideoTsView.this.l, result, 25);
                com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.sq.NativeVideoTsView.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (st2 != null) {
                            imageView.setBackground(new BitmapDrawable(st2));
                        }
                    }
                });
            }
        }, 4);
    }

    public void st(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.y.getParent() != null && (this.y.getParent() instanceof ViewGroup)) {
            this.m = (RelativeLayout) this.y.st();
        }
        ImageView imageView = (ImageView) findViewById(2114387954);
        this.v = imageView;
        imageView.setImageDrawable(null);
        this.t = (ImageView) findViewById(2114387847);
        com.byazt.va.ix.st(str).to(this.v);
        st(this.v, str);
        tp.st((View) this.m, 0);
    }

    public void ix(boolean z, boolean z2) {
        this.gu = z;
        this.rt = z2;
    }

    public void ix(int i) {
        if (com.byazt.hd.e.l(jf.getContext()) == 0) {
            return;
        }
        if (this.eb.iy() != null) {
            if (this.eb.iy().isPlaying() && i == 2) {
                ix(false);
                ab abVar = this.ab;
                if (abVar != null) {
                    abVar.removeMessages(1);
                }
                st(true);
                return;
            }
            if (this.eb.iy().isPaused() && i == 3) {
                this.st = true;
                ix(true);
                mi();
                ab abVar2 = this.ab;
                if (abVar2 != null) {
                    abVar2.sendEmptyMessageDelayed(1, this.vr);
                }
                st(false);
                return;
            }
        }
        if (ek() || this.o.get()) {
            return;
        }
        this.o.set(true);
        if (ez.ek(this.k) != null) {
            ut();
            com.byazt.o.re st2 = ez.st(4, this.k);
            st2.setCid(this.k.yj());
            st2.setWidth(this.re.getWidth());
            st2.setHeight(this.re.getHeight());
            st2.setLogExtra(this.k.oe());
            st2.setCurrent(this.z);
            st2.setQuiet(e());
            st2.setCacheParentDir(m.st(this.k.xe()).getOtherCacheDir());
            st(st2);
        } else {
            ax.k("NativeVideoAdView", "attachTask materialMeta.getVideo() is null !!");
        }
        ab abVar3 = this.ab;
        if (abVar3 != null) {
            abVar3.sendEmptyMessageDelayed(1, this.vr);
        }
        st(false);
    }

    public com.byazt.r.l st(Context context, ViewGroup viewGroup, zw zwVar, String str, boolean z, boolean z2, boolean z3) {
        return new com.byazt.sq.k(context, viewGroup, zwVar, str, z, z2, z3);
    }

    public boolean st(long j, boolean z, boolean z2) {
        boolean z3 = false;
        this.re.setVisibility(0);
        if (this.eb == null) {
            this.eb = new com.byazt.sq.k(this.l, this.mi, this.k, this.ek, this.x, this.c);
            c();
        }
        this.z = j;
        if (iy()) {
            this.eb.st(false);
            if (ez.ek(this.k) != null) {
                com.byazt.o.re st2 = ez.st(4, this.k);
                st2.setCid(this.k.yj());
                st2.setWidth(this.re.getWidth());
                st2.setHeight(this.re.getHeight());
                st2.setLogExtra(this.k.oe());
                st2.setCurrent(j);
                st2.setQuiet(e());
                if (z2) {
                    this.eb.ix(st2);
                    return true;
                }
                z3 = st(st2);
            }
            if (((j > 0 && !z && !z2) || (j > 0 && z && !this.dw)) && (this.eb instanceof com.byazt.swv.st)) {
                iy.st stVar = new iy.st();
                stVar.st(this.eb.v());
                stVar.l(this.eb.ax());
                stVar.ix(this.eb.sl());
                com.byazt.r.l lVar = this.eb;
                ((com.byazt.swv.st) lVar).ix(lVar.f(), stVar);
            }
            return z3;
        }
        if (t() || this.lg) {
            st(this.l, 25, ez.ix(this.k));
        }
        return true;
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        if (message.what != 1) {
            return;
        }
        gi();
    }

    public void ix() {
        if (com.byazt.hd.e.l(jf.getContext()) == 0) {
            return;
        }
        if (this.eb.iy() != null) {
            if (this.eb.iy().isPlaying()) {
                ix(false);
                ab abVar = this.ab;
                if (abVar != null) {
                    abVar.removeMessages(1);
                }
                st(true);
                return;
            }
            if (this.eb.iy().isPaused()) {
                this.st = true;
                ix(true);
                mi();
                ab abVar2 = this.ab;
                if (abVar2 != null) {
                    abVar2.sendEmptyMessageDelayed(1, this.vr);
                }
                st(false);
                return;
            }
        }
        if (ek() || this.o.get()) {
            return;
        }
        this.o.set(true);
        if (ez.ek(this.k) != null) {
            ut();
            com.byazt.o.re st2 = ez.st(4, this.k);
            st2.setCid(this.k.yj());
            st2.setWidth(this.re.getWidth());
            st2.setHeight(this.re.getHeight());
            st2.setLogExtra(this.k.oe());
            st2.setCurrent(this.z);
            st2.setQuiet(e());
            st(st2);
        } else {
            ax.k("NativeVideoAdView", "attachTask materialMeta.getVideo() is null !!");
        }
        ab abVar3 = this.ab;
        if (abVar3 != null) {
            abVar3.sendEmptyMessageDelayed(1, this.vr);
        }
        st(false);
    }

    public boolean st(com.byazt.o.re reVar) {
        if (this.eb == null) {
            return false;
        }
        this.qj = false;
        this.vr = this.ut;
        if (this.rt) {
            reVar.setQuiet(this.gu);
        }
        return this.eb.st(reVar);
    }

    @Override // com.byazt.sq.k.st
    public void st(int i) {
        mi();
    }

    public void st(boolean z) {
        if (this.sl == null) {
            this.sl = new ImageView(getContext());
            if (com.byazt.hv.dm.iy().tp() != null) {
                this.sl.setImageBitmap(com.byazt.hv.dm.iy().tp());
            } else {
                i.st(jf.getContext(), "tt_new_play_video", this.sl);
            }
            this.sl.setScaleType(ImageView.ScaleType.FIT_XY);
            int l2 = tp.l(getContext(), this.e);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(l2, l2);
            layoutParams.gravity = 17;
            this.re.addView(this.sl, layoutParams);
        }
        if (z) {
            this.sl.setVisibility(0);
        } else {
            this.sl.setVisibility(8);
        }
    }

    public void st(int i, int i2) {
        com.byazt.r.l lVar = this.eb;
        if (lVar != null) {
            ((com.byazt.sq.k) lVar).st(i, i2);
        }
    }

    public void st(final Context context, final int i, String str) {
        final com.byazt.r.ix f;
        com.byazt.r.l lVar = this.eb;
        if (lVar == null || (f = lVar.f()) == null) {
            return;
        }
        com.byazt.va.ix.st(str).config(Bitmap.Config.ARGB_4444).type(2).to(new x<Bitmap>() { // from class: com.byazt.sq.NativeVideoTsView.5
            @Override // com.byazt.mr.x
            public void onFailed(int i2, String str2, Throwable th) {
            }

            @Override // com.byazt.mr.x
            public void onSuccess(e<Bitmap> eVar) {
                Bitmap st2 = com.byazt.qh.ix.st(context, eVar.getResult(), i);
                if (st2 == null) {
                    return;
                }
                final BitmapDrawable bitmapDrawable = new BitmapDrawable(NativeVideoTsView.this.getResources(), st2);
                com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.sq.NativeVideoTsView.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.byazt.r.ix ixVar = f;
                        if (ixVar != null) {
                            ixVar.st(bitmapDrawable);
                        }
                    }
                });
            }
        }, 4);
    }
}
