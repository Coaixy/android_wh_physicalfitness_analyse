package com.byazt.ce;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hv.g;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.nf.mi;
import com.byazt.sq.NativeDrawVideoTsView;
import com.byazt.sq.NativeVideoTsView;
import com.byazt.tmb.zw;
import com.byazt.tz.LazeLayout;
import com.byazt.uj.t;
import com.byazt.yq.eb;
import java.lang.ref.WeakReference;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 408, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l extends com.byazt.th.st implements LazeLayout.st<NativeVideoTsView>, com.byazt.tz.st<NativeVideoTsView> {
    public com.byazt.cy.ix dm;
    public k eb;
    public Bitmap ix;
    public com.byazt.ai.st k;
    public int l;
    public LazeLayout lg;
    public volatile WeakReference<NativeVideoTsView> m;
    public final zw mi;
    public final Context re;
    public com.byazt.xr.st sl;
    public boolean st;
    public CreativeContainer v;

    public l(Context context, zw zwVar, int i, com.byazt.cy.ix ixVar) {
        super(new k(context, zwVar, i, ixVar));
        this.lg = null;
        this.m = null;
        this.sl = new com.byazt.xr.st(null) { // from class: com.byazt.ce.l.3
            @Override // com.byazt.xr.st
            public void ix(View view, t tVar) {
                NativeVideoTsView gi = l.this.eb.gi();
                if (gi != null) {
                    gi.v();
                }
            }

            @Override // com.byazt.xr.st
            public void st(View view, t tVar) {
                NativeVideoTsView gi = l.this.eb.gi();
                if (gi != null) {
                    gi.v();
                }
            }

            @Override // com.byazt.xr.st
            public void st(t tVar) {
                NativeVideoTsView gi = l.this.eb.gi();
                if (gi != null) {
                    gi.g();
                }
            }
        };
        this.dm = ixVar;
        k kVar = (k) gi();
        this.eb = kVar;
        this.mi = zwVar;
        this.re = context;
        ((com.byazt.pnh.l) kVar.y()).st(this.sl);
        if (context == null || this.eb.wy() || !CreativeContainer.st(zwVar)) {
            return;
        }
        this.v = new CreativeContainer(context, zwVar, ((com.byazt.pnh.l) this.eb.y()).k());
    }

    private void z() {
        int i = this.l;
        if (i >= 200) {
            this.l = 200;
        } else if (i <= 20) {
            this.l = 20;
        }
    }

    @Override // com.byazt.uj.t
    public String c() {
        zw zwVar = this.mi;
        if (zwVar != null) {
            return zwVar.st();
        }
        return null;
    }

    @Override // com.byazt.uj.t
    public eb dw() {
        return new com.byazt.za.l();
    }

    @Override // com.byazt.th.st, com.byazt.uj.t
    public View jf() {
        NativeVideoTsView nativeVideoTsView = null;
        if (this.mi == null || this.re == null) {
            return null;
        }
        if (this.eb.wy()) {
            if (!mi.st()) {
                try {
                    nativeVideoTsView = ix(this.re);
                } catch (Throwable unused) {
                }
                if (nativeVideoTsView != null) {
                    st(nativeVideoTsView);
                }
                return nativeVideoTsView;
            }
            this.lg = new LazeLayout(this.re, this, this);
        } else if (this.v != null) {
            com.byazt.pnh.l lVar = (com.byazt.pnh.l) this.eb.y();
            if (lVar != null && lVar.k() != null) {
                lVar.k().st(this.v);
            }
            return this.v;
        }
        com.byazt.uk.k.st().st(this.mi).st(this.eb.qj()).ix(this.eb.z());
        return this.lg;
    }

    @Override // com.byazt.th.st, com.byazt.uj.t
    public void x() {
        NativeVideoTsView nativeVideoTsView;
        super.x();
        if (this.m != null && (nativeVideoTsView = this.m.get()) != null) {
            nativeVideoTsView.g();
        }
        LazeLayout lazeLayout = this.lg;
        if (lazeLayout != null) {
            lazeLayout.st();
        }
        CreativeContainer creativeContainer = this.v;
        if (creativeContainer != null) {
            creativeContainer.setOnClickListener(null);
        }
    }

    @Override // com.byazt.tz.st
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public NativeVideoTsView ix(Context context) {
        NativeVideoTsView st = this.eb.st(true);
        st.setControllerStatusCallBack(new NativeVideoTsView.k() { // from class: com.byazt.ce.l.1
            @Override // com.byazt.sq.NativeVideoTsView.k
            public void st(boolean z, long j, long j2, long j3, boolean z2, boolean z3) {
                l.this.eb.st.st = z;
                l.this.eb.st.eb = j;
                l.this.eb.st.re = j2;
                l.this.eb.st.mi = j3;
                l.this.eb.st.k = z2;
                l.this.eb.st.dm = z3;
            }
        });
        st.setAdCreativeClickListener(new NativeVideoTsView.st() { // from class: com.byazt.ce.l.2
            @Override // com.byazt.sq.NativeVideoTsView.st
            public void st(View view, int i) {
                g k = ((com.byazt.pnh.l) l.this.eb.y()).k();
                if (k != null) {
                    k.st(view, i);
                }
            }
        });
        st.setVideoAdLoadListener(this.eb);
        st.setVideoAdInteractionListener(this.eb);
        st.setIsAutoPlay(st(uh.sl(this.mi)));
        st.setIsQuiet(this.mi.er() == 1);
        NativeDrawVideoTsView nativeDrawVideoTsView = (NativeDrawVideoTsView) st;
        nativeDrawVideoTsView.setCanInterruptVideoPlay(this.st);
        Bitmap bitmap = this.ix;
        if (bitmap != null) {
            nativeDrawVideoTsView.st(bitmap, this.l);
        }
        st.setDrawVideoListener(this.k);
        this.m = new WeakReference<>(st);
        return st;
    }

    @Override // com.byazt.tz.LazeLayout.st
    public void st(NativeVideoTsView nativeVideoTsView) {
        if (nativeVideoTsView != null) {
            nativeVideoTsView.setNativeRenderAd(true);
            nativeVideoTsView.st(0L, true, false);
        }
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
        k kVar = this.eb;
        if (kVar != null) {
            kVar.st(ixVar);
        }
    }

    @Override // com.byazt.uj.lg
    public void st(boolean z) {
        this.st = z;
    }

    @Override // com.byazt.uj.lg
    public void st(Bitmap bitmap, int i) {
        this.ix = bitmap;
        this.l = i;
        z();
    }

    private boolean st(int i) {
        int re = jf.ix().re(i);
        if (3 == re) {
            return false;
        }
        if (1 != re || !e.k(this.re)) {
            if (2 == re) {
                if (!e.eb(this.re) && !e.k(this.re)) {
                    e.re(this.re);
                }
            } else if (5 == re && !e.k(this.re)) {
                e.re(this.re);
            }
        }
        return true;
    }

    @Override // com.byazt.uj.lg
    public void st(com.byazt.ai.st stVar) {
        this.k = stVar;
    }
}
