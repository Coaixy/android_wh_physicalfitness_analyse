package com.byazt.ce;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.iv.j;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.nf.mi;
import com.byazt.nf.v;
import com.byazt.o.re;
import com.byazt.qd.EcMallWebView;
import com.byazt.qkd.iy;
import com.byazt.r.l;
import com.byazt.sq.NativeDrawVideoTsView;
import com.byazt.sq.NativeVideoTsView;
import com.byazt.tmb.ez;
import com.byazt.tmb.yq;
import com.byazt.tmb.zw;
import com.byazt.tz.LazeLayout;
import com.byazt.uj.t;
import com.byazt.wy.st;
import com.byazt.yq.eb;
import com.google.android.exoplayer2.C;
import com.life.humanaction.staisport.Constants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 408, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k extends com.byazt.th.ix implements com.byazt.sy.st, l.k, l.InterfaceC0262l, st.InterfaceC0307st, LazeLayout.st<NativeVideoTsView>, com.byazt.tz.st<NativeVideoTsView> {
    public volatile int ax;
    public com.byazt.lg.st dm;
    public zw e;
    public com.byazt.ev.st eb;
    public volatile boolean ek;
    public com.byazt.xr.st f;
    public com.byazt.cy.ix ix;
    public CreativeContainer iy;
    public int[] k;
    public int l;
    public boolean lg;
    public LazeLayout m;
    public int mi;
    public com.byazt.pnh.l re;
    public WeakReference<View> sl;
    public com.byazt.wy.st st;
    public com.byazt.ev.ix t;
    public volatile WeakReference<NativeVideoTsView> v;

    public k(Context context, zw zwVar, int i, com.byazt.cy.ix ixVar) {
        super(new com.byazt.pnh.l(context, zwVar, i, ixVar, true));
        this.k = null;
        this.lg = false;
        this.m = null;
        this.v = null;
        this.sl = null;
        this.f = new com.byazt.xr.st(null) { // from class: com.byazt.ce.k.4
            @Override // com.byazt.xr.st
            public void ix(View view, t tVar) {
                if (k.this.v == null || k.this.v.get() == null) {
                    return;
                }
                ((NativeVideoTsView) k.this.v.get()).v();
            }

            @Override // com.byazt.xr.st
            public void st(t tVar) {
            }

            @Override // com.byazt.xr.st
            public void st(View view, t tVar) {
                if (k.this.v == null || k.this.v.get() == null) {
                    return;
                }
                ((NativeVideoTsView) k.this.v.get()).v();
            }
        };
        com.byazt.pnh.l lVar = (com.byazt.pnh.l) y();
        this.re = lVar;
        lVar.k().st(this);
        this.l = i;
        this.ix = ixVar;
        this.st = new com.byazt.wy.st();
        this.e = zwVar;
        int sl = uh.sl(zwVar);
        this.mi = sl;
        st(sl);
        this.re.st(this.f);
        if (context == null || wy() || !CreativeContainer.st(zwVar)) {
            return;
        }
        this.iy = new CreativeContainer(context, zwVar, this.re.k());
    }

    private boolean by() {
        if (this.re.gi() == null || this.t == null) {
            return false;
        }
        int d = this.re.gi().d();
        return d == 1 || d == 2;
    }

    private int[] ut() {
        if (this.re.gi() == null) {
            return null;
        }
        if (this.re.gi().lx() == 166 && yq.st(this.re.gi())) {
            return new int[]{yq.sl(this.re.gi()), yq.t(this.re.gi())};
        }
        if (this.re.gi().xe() == 1 && this.re.gi().gv() == 1 && ez.e(this.re.gi()) != null) {
            return ez.e(this.re.gi()).getWidthAndHeight();
        }
        if (ez.ek(this.re.gi()) != null) {
            return ez.ek(this.re.gi()).getWidthAndHeight();
        }
        return null;
    }

    private View vr() {
        View view;
        WeakReference<View> weakReference = this.sl;
        if (weakReference != null && (view = weakReference.get()) != null) {
            return view;
        }
        EcMallWebView ecMallWebView = new EcMallWebView(this.re.getContext(), this.re.gi(), this.l == 9 ? 6 : 1);
        ecMallWebView.setMaterialMeta(j.st(this.e));
        this.sl = new WeakReference<>(ecMallWebView);
        return ecMallWebView;
    }

    @Override // com.byazt.wy.st.InterfaceC0307st
    public boolean ab() {
        return this.lg;
    }

    @Override // com.byazt.uj.t
    public String c() {
        zw zwVar = this.e;
        if (zwVar != null) {
            return zwVar.st();
        }
        return null;
    }

    @Override // com.byazt.uj.t
    public eb dw() {
        return new com.byazt.za.l();
    }

    public void finalize() throws Throwable {
        super.finalize();
        com.byazt.zu.st.l(c(), 3);
    }

    public NativeVideoTsView gi() {
        if (this.v != null) {
            return this.v.get();
        }
        return null;
    }

    @Override // com.byazt.th.ix, com.byazt.uj.t
    public Map<String, Object> i() {
        Map<String, Object> i = this.re.i();
        if (this.re.gi() == null || this.re.gi().lx() != 166) {
            return i;
        }
        if (com.byazt.sqp.st.st(this.re.gi())) {
            int k = yq.k(this.re.gi());
            int eb = yq.eb(this.re.gi());
            if (i == null) {
                i = new HashMap<>();
            }
            i.put("live_author_follower_count", Integer.valueOf(k));
            i.put("live_watch_count", Integer.valueOf(eb));
        }
        return i;
    }

    @Override // com.byazt.th.ix, com.byazt.uj.t
    public View jf() {
        NativeVideoTsView nativeVideoTsView;
        NativeVideoTsView nativeVideoTsView2 = null;
        if (this.re.gi() == null || this.re.getContext() == null) {
            return null;
        }
        if (com.byazt.ie.k.st(this.re.gi())) {
            return vr();
        }
        Context context = this.re.getContext();
        if (wy()) {
            if (!mi.st() || !jf.ix().we().ix) {
                try {
                    nativeVideoTsView2 = ix(context);
                } catch (Throwable unused) {
                }
                if (nativeVideoTsView2 != null) {
                    st(nativeVideoTsView2);
                }
                return nativeVideoTsView2;
            }
            if (this.v != null && (nativeVideoTsView = this.v.get()) != null) {
                nativeVideoTsView.setNativeRenderAd(true);
                return nativeVideoTsView;
            }
            this.m = new LazeLayout(context, this, this);
        } else if (this.iy != null) {
            com.byazt.pnh.l lVar = this.re;
            if (lVar != null && lVar.k() != null) {
                this.re.k().st(this.iy);
            }
            return this.iy;
        }
        com.byazt.uk.k.st().st(this.re.gi()).st(this.l).ix(this.mi);
        return this.m;
    }

    @Override // com.byazt.uj.m
    public int k() {
        com.byazt.pnh.l lVar = this.re;
        if (lVar != null) {
            zw gi = lVar.gi();
            int iy = this.re.iy();
            if (CreativeContainer.st(gi) && (iy == 5 || iy == 15)) {
                return gi.r().get(0).l();
            }
        }
        try {
            if (this.k == null) {
                this.k = ut();
            }
            int[] iArr = this.k;
            if (iArr != null && iArr.length >= 2) {
                return iArr[1];
            }
            return Constants.previewHeight;
        } catch (Throwable th) {
            ax.l("TTFeedAdImpl", "getAdViewHeight error", th);
            return Constants.previewHeight;
        }
    }

    @Override // com.byazt.wy.st.InterfaceC0307st
    public com.byazt.wy.st mp() {
        return this.st;
    }

    @Override // com.byazt.r.l.k
    public void p_() {
        com.byazt.ev.st stVar = this.eb;
        if (stVar != null) {
            stVar.st(this);
        }
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void q_() {
        com.byazt.ev.st stVar = this.eb;
        if (stVar != null) {
            stVar.ix(this);
        }
    }

    public int qj() {
        return this.l;
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void r_() {
        com.byazt.ev.st stVar = this.eb;
        if (stVar != null) {
            stVar.l(this);
        }
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void s_() {
        com.byazt.ev.st stVar = this.eb;
        if (stVar != null) {
            stVar.k(this);
        }
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void t_() {
        com.byazt.ev.st stVar = this.eb;
        if (stVar != null) {
            stVar.eb(this);
        }
        if (!by() || this.ek) {
            return;
        }
        this.t.st(0);
        this.ek = true;
    }

    public boolean wy() {
        return zw.ix(this.re.gi());
    }

    @Override // com.byazt.th.ix, com.byazt.uj.t
    public void x() {
        NativeVideoTsView nativeVideoTsView;
        if (this.v != null && (nativeVideoTsView = this.v.get()) != null) {
            nativeVideoTsView.g();
        }
        LazeLayout lazeLayout = this.m;
        if (lazeLayout != null) {
            lazeLayout.st();
        }
        CreativeContainer creativeContainer = this.iy;
        if (creativeContainer != null) {
            creativeContainer.setOnClickListener(null);
        }
        super.x();
    }

    public int z() {
        return this.mi;
    }

    @Override // com.byazt.uj.m
    public int l() {
        com.byazt.pnh.l lVar = this.re;
        if (lVar != null) {
            zw gi = lVar.gi();
            int iy = this.re.iy();
            if (CreativeContainer.st(gi) && (iy == 5 || iy == 15)) {
                return gi.r().get(0).ix();
            }
        }
        try {
            if (this.k == null) {
                this.k = ut();
            }
            int[] iArr = this.k;
            if (iArr != null && iArr.length >= 2) {
                return iArr[0];
            }
            return 1280;
        } catch (Throwable th) {
            ax.l("TTFeedAdImpl", "getAdViewWidth error", th);
            return 1280;
        }
    }

    @Override // com.byazt.uj.m
    public com.byazt.lg.st ix() {
        if (!zw.st(this.re.gi())) {
            return null;
        }
        if (this.dm == null) {
            this.dm = new com.byazt.lg.st() { // from class: com.byazt.ce.k.3
                public long ix = 0;

                @Override // com.byazt.lg.st
                public void ix() {
                    this.ix = SystemClock.elapsedRealtime();
                    iy.st stVar = new iy.st();
                    stVar.ix(true);
                    stVar.st(true);
                    com.byazt.qv.k.st(k.this, stVar);
                }

                @Override // com.byazt.lg.st
                public void k() {
                    com.byazt.zc.k.st(k.this.re.gi(), uh.ix(k.this.re.gi()), "feed_auto_play", 0L, 0, (Map<String, Object>) null);
                    if (ez.ek(k.this.re.gi()) != null) {
                        re st = ez.st(4, k.this.re.gi());
                        st.putExtra("material_meta", k.this.re.gi());
                        com.byazt.cy.ix tf = k.this.re.gi().tf();
                        st.putExtra("ad_slot", Integer.valueOf(tf != null ? tf.g() : 0));
                        st.setPlayerType(-1);
                        com.byazt.qv.k.st(k.this.re.gi(), (com.byazt.sy.st) k.this, st, true, com.byazt.qv.k.st());
                    }
                }

                @Override // com.byazt.lg.st
                public void l() {
                    if (this.ix == 0) {
                        this.ix = SystemClock.elapsedRealtime();
                    }
                    long st = ((long) k.this.st()) * 1000;
                    long elapsedRealtime = (SystemClock.elapsedRealtime() - this.ix) - st;
                    long j = elapsedRealtime >= 0 ? elapsedRealtime : 0L;
                    iy.st stVar = new iy.st();
                    stVar.st(st);
                    stVar.l(st);
                    stVar.ix(j);
                    stVar.re(0);
                    stVar.st(true);
                    com.byazt.qv.k.k(k.this, stVar);
                }

                @Override // com.byazt.lg.st
                public String st() {
                    if (k.this.re.gi() == null || k.this.re.gi().oj() != 1 || ez.ek(k.this.re.gi()) == null) {
                        return null;
                    }
                    if (!k.this.lg) {
                        k.this.lg = true;
                    }
                    return ez.st(k.this.re.gi());
                }

                @Override // com.byazt.lg.st
                public void ix(long j) {
                    if (this.ix == 0) {
                        this.ix = SystemClock.elapsedRealtime();
                    }
                    long elapsedRealtime = (SystemClock.elapsedRealtime() - this.ix) - j;
                    long j2 = elapsedRealtime >= 0 ? elapsedRealtime : 0L;
                    iy.st stVar = new iy.st();
                    stVar.st(j);
                    stVar.l(((long) k.this.st()) * 1000);
                    stVar.ix(j2);
                    stVar.st(true);
                    com.byazt.qv.k.ix(k.this, stVar);
                }

                @Override // com.byazt.lg.st
                public void st(long j) {
                    if (this.ix == 0) {
                        this.ix = SystemClock.elapsedRealtime();
                    }
                    long elapsedRealtime = (SystemClock.elapsedRealtime() - this.ix) - j;
                    long j2 = elapsedRealtime >= 0 ? elapsedRealtime : 0L;
                    iy.st stVar = new iy.st();
                    stVar.st(j);
                    stVar.l(((long) k.this.st()) * 1000);
                    stVar.ix(j2);
                    stVar.st(true);
                    com.byazt.qv.k.st(k.this, stVar, -1);
                }

                @Override // com.byazt.lg.st
                public void l(long j) {
                    if (this.ix == 0) {
                        this.ix = SystemClock.elapsedRealtime();
                    }
                    long st = ((long) k.this.st()) * 1000;
                    long elapsedRealtime = (SystemClock.elapsedRealtime() - this.ix) - j;
                    long j2 = elapsedRealtime >= 0 ? elapsedRealtime : 0L;
                    iy.st stVar = new iy.st();
                    stVar.st(j);
                    stVar.l(st);
                    stVar.ix(j2);
                    stVar.eb(0);
                    stVar.re(0);
                    stVar.st(true);
                    com.byazt.qv.k.st(k.this, stVar, null, -1);
                }

                @Override // com.byazt.lg.st
                public void st(int i, int i2) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("creative_id", k.this.re.gi().yj());
                    hashMap.put("error_code", Integer.valueOf(i));
                    hashMap.put("extra_error_code", Integer.valueOf(i2));
                    hashMap.put("is_customer", 1);
                    com.byazt.o.k ek = ez.ek(k.this.re.gi());
                    if (ek != null) {
                        hashMap.put("video_size", Long.valueOf(ek.getSize()));
                        hashMap.put("video_resolution", ek.getResolution());
                    }
                    com.byazt.zc.k.l(k.this.re.gi(), uh.ix(k.this.re.gi()), "play_start_error", hashMap);
                }

                @Override // com.byazt.lg.st
                public void st(long j, int i, int i2) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (this.ix == 0) {
                        this.ix = elapsedRealtime;
                    }
                    long j2 = elapsedRealtime - this.ix;
                    long st = ((long) k.this.st()) * 1000;
                    long j3 = j2 - j;
                    if (j3 < 0) {
                        j3 = 0;
                    }
                    int i3 = j2 == 0 ? 1 : 0;
                    iy.st stVar = new iy.st();
                    stVar.ix(j3);
                    stVar.l(st);
                    stVar.st(j);
                    stVar.st(i);
                    stVar.ix(i2);
                    stVar.st(true);
                    com.byazt.qv.k.st((com.byazt.sy.st) k.this, stVar, "customer error", i3, false);
                }
            };
        }
        return this.dm;
    }

    public NativeVideoTsView st(boolean z) {
        NativeVideoTsView nativeVideoTsView;
        if (z) {
            nativeVideoTsView = new NativeDrawVideoTsView(this.re.getContext(), this.re.gi());
        } else {
            nativeVideoTsView = new NativeVideoTsView(this.re.getContext(), this.re.gi(), false, false, uh.ix(this.l), false, false);
        }
        this.v = new WeakReference<>(nativeVideoTsView);
        this.re.st(this.v);
        this.re.ix();
        return nativeVideoTsView;
    }

    private void ix(long j, long j2) {
        int i;
        if (by() && !this.ek) {
            int d = this.re.gi().d();
            long j3 = d == 1 ? C.DEFAULT_SEEK_FORWARD_INCREMENT_MS : d == 2 ? 30000L : 0L;
            if (j2 <= j3) {
                i = (int) ((j2 - j) / 1000);
            } else {
                i = (int) ((j3 - j) / 1000);
            }
            if (i < 0) {
                i = 0;
            }
            if (i == this.ax) {
                return;
            }
            this.ax = i;
            if (this.ax == 0) {
                this.ek = true;
            }
            this.t.st(this.ax);
        }
    }

    @Override // com.byazt.tz.st
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public NativeVideoTsView ix(Context context) {
        NativeVideoTsView st = st(false);
        st.setVideoAdClickListenerTTNativeAd(this);
        st.setAdCreativeClickListener(new NativeVideoTsView.st() { // from class: com.byazt.ce.k.1
            @Override // com.byazt.sq.NativeVideoTsView.st
            public void st(View view, int i) {
                if (k.this.re.k() != null) {
                    k.this.re.k().st(view, i);
                }
            }
        });
        dm.iy().st(-1L);
        st.setControllerStatusCallBack(new NativeVideoTsView.k() { // from class: com.byazt.ce.k.2
            @Override // com.byazt.sq.NativeVideoTsView.k
            public void st(boolean z, long j, long j2, long j3, boolean z2, boolean z3) {
                com.byazt.wy.st stVar = k.this.st;
                if (stVar != null) {
                    stVar.st = z;
                    stVar.eb = j;
                    stVar.re = j2;
                    stVar.mi = j3;
                    stVar.k = z2;
                    stVar.dm = z3;
                }
            }
        });
        st.setVideoAdLoadListener(this);
        st.setVideoAdInteractionListener(this);
        if (5 == this.l) {
            st.setIsAutoPlay(this.re.z() ? this.ix.eb() : this.re.qj());
        } else {
            st.setIsAutoPlay(this.re.qj());
        }
        st.setIsQuiet(this.e.er() == 1);
        com.byazt.sv.l st2 = this.re.k().st();
        if (st2 != null) {
            st2.st(this);
        }
        return st;
    }

    @Override // com.byazt.tz.LazeLayout.st
    public void st(NativeVideoTsView nativeVideoTsView) {
        if (nativeVideoTsView != null) {
            nativeVideoTsView.setNativeRenderAd(true);
            nativeVideoTsView.st(0L, true, false);
        }
    }

    private void st(int i) {
        int re = jf.ix().re(i);
        if (3 == re) {
            this.re.ix(false);
            this.re.st(false);
            return;
        }
        if (1 == re && e.k(this.re.getContext())) {
            this.re.ix(false);
        } else if (2 == re) {
            if (!e.eb(this.re.getContext()) && !e.k(this.re.getContext()) && !e.re(this.re.getContext())) {
                return;
            } else {
                this.re.ix(false);
            }
        } else if (4 == re) {
            this.re.ix(true);
            return;
        } else {
            if (5 != re) {
                return;
            }
            if (!e.k(this.re.getContext()) && !e.re(this.re.getContext())) {
                return;
            }
        }
        this.re.st(true);
    }

    @Override // com.byazt.uj.m
    public void st(com.byazt.ev.st stVar) {
        this.eb = stVar;
    }

    @Override // com.byazt.uj.m
    public double st() {
        if (v.st(this.re.gi())) {
            return 0.0d;
        }
        return ez.mi(this.re.gi());
    }

    @Override // com.byazt.uj.m
    public void st(com.byazt.ev.ix ixVar) {
        this.t = ixVar;
    }

    @Override // com.byazt.r.l.k
    public void st(int i, int i2) {
        com.byazt.ev.st stVar = this.eb;
        if (stVar != null) {
            stVar.st(i, i2);
        }
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void st(long j, long j2) {
        com.byazt.ev.st stVar = this.eb;
        if (stVar != null) {
            stVar.st(j, j2);
        }
        ix(j, j2);
    }

    @Override // com.byazt.uj.t
    public void st(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.byazt.xr.st stVar, com.byazt.ml.k kVar) {
        View jf;
        try {
            st(viewGroup, (List<View>) null, list, list2, list3, (View) null, stVar);
            if (kVar != null) {
                View findViewById = viewGroup.findViewById(kVar.sl());
                if (findViewById != null && re() != null) {
                    findViewById.setVisibility(0);
                    if (findViewById instanceof ViewGroup) {
                        ((ViewGroup) findViewById).removeAllViews();
                        ImageView imageView = new ImageView(viewGroup.getContext());
                        imageView.setImageBitmap(re());
                        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
                        layoutParams.width = tp.l(viewGroup.getContext(), 38.0f);
                        layoutParams.height = tp.l(viewGroup.getContext(), 38.0f);
                        findViewById.setLayoutParams(layoutParams);
                        ((ViewGroup) findViewById).addView(imageView, -1, -1);
                    } else if (findViewById instanceof ImageView) {
                        ((ImageView) findViewById).setImageBitmap(re());
                    }
                }
                FrameLayout frameLayout = (FrameLayout) viewGroup.findViewById(kVar.mi());
                if (frameLayout == null || (jf = jf()) == null) {
                    return;
                }
                tp.dm(jf);
                frameLayout.removeAllViews();
                frameLayout.addView(jf, -1, -1);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    @Override // com.byazt.uj.t
    public void st(com.byazt.xr.ix ixVar) {
        com.byazt.pnh.l lVar = this.re;
        if (lVar != null) {
            lVar.st(ixVar);
        }
    }
}
