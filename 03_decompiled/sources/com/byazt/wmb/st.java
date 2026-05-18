package com.byazt.wmb;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.Patterns;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import com.byazt.hd.ax;
import com.byazt.hv.by;
import com.byazt.hv.jf;
import com.byazt.hv.mp;
import com.byazt.hv.z;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.p;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.qc.SSWebView;
import com.byazt.tmb.zw;
import com.byazt.ww.mi;
import com.byazt.zc.m;
import com.byazt.zc.re;
import com.byazt.zrg.dm;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 695, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st {
    public mp dm;
    public AtomicInteger f;
    public int g;
    public zw ix;
    public int jf;
    public boolean k;
    public String l;
    public m lg;
    public String m;
    public SSWebView mi;
    public int q;
    public re sl;
    public TTBaseVideoActivity st;
    public com.byazt.uq.k v;
    public int eb = 0;
    public int re = 0;
    public int t = 0;
    public String ax = "";
    public boolean ek = false;
    public boolean e = false;
    public final AtomicBoolean iy = new AtomicBoolean(true);
    public AtomicBoolean i = new AtomicBoolean(false);
    public com.byazt.ww.st p = new com.byazt.ww.st() { // from class: com.byazt.wmb.st.1
        @Override // com.byazt.ww.st
        public int ix() {
            SSWebView sSWebView = st.this.mi;
            int measuredWidth = sSWebView != null ? sSWebView.getMeasuredWidth() : -1;
            ax.st("TTAndroidObject", "mWebView>>>>width=".concat(String.valueOf(measuredWidth)));
            return measuredWidth <= 0 ? tp.k((Context) st.this.st) : measuredWidth;
        }

        @Override // com.byazt.ww.st
        public int st() {
            SSWebView sSWebView = st.this.mi;
            int measuredHeight = sSWebView != null ? sSWebView.getMeasuredHeight() : -1;
            ax.st("TTAndroidObject", "mWebView>>>>height=".concat(String.valueOf(measuredHeight)));
            return measuredHeight <= 0 ? tp.eb((Context) st.this.st) : measuredHeight;
        }
    };
    public mi x = new mi() { // from class: com.byazt.wmb.st.2
        @Override // com.byazt.ww.mi
        public void ix() {
            SSWebView sSWebView = st.this.mi;
            if (sSWebView == null) {
                return;
            }
            sSWebView.pauseTimers();
        }

        @Override // com.byazt.ww.mi
        public void st() {
            SSWebView sSWebView = st.this.mi;
            if (sSWebView == null) {
                return;
            }
            sSWebView.onPause();
        }
    };

    public st(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, String str, int i, int i2, boolean z) {
        this.st = tTBaseVideoActivity;
        this.ix = zwVar;
        this.l = str;
        this.q = zwVar.br();
        if (jf.ix().fm()) {
            float f = this.st.getResources().getDisplayMetrics().density;
            float f2 = Resources.getSystem().getDisplayMetrics().density;
            this.g = tp.ix(f2, tp.st(f, i));
            this.jf = tp.ix(f2, tp.st(f, i2));
        } else {
            this.g = i;
            this.jf = i2;
        }
        this.k = z;
    }

    private void gi() {
        if (this.i.getAndSet(true)) {
            return;
        }
        try {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.mi, "translationY", tp.eb((Context) this.st), 0.0f);
            ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            ofFloat.setDuration(1000L);
            ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.wmb.st.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    st.this.i.set(false);
                }
            });
            ofFloat.start();
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(int i, int i2) {
        if (this.dm == null || this.st.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", i);
            jSONObject.put("height", i2);
            this.dm.ix("resize", jSONObject);
        } catch (Exception e) {
            ax.st(e);
        }
    }

    private void qj() {
        if (this.i.getAndSet(true)) {
            return;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.mi, "translationY", 0.0f, tp.eb((Context) this.st));
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.setDuration(1000L);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.wmb.st.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                tp.st((View) st.this.mi, 8);
                st.this.i.set(false);
            }
        });
        ofFloat.start();
    }

    public void ax() {
        re reVar = this.sl;
        if (reVar != null) {
            reVar.eb();
        }
    }

    public void c() {
    }

    public void dm() {
        SSWebView sSWebView = this.mi;
        if (sSWebView == null || !sSWebView.canGoBack()) {
            return;
        }
        this.mi.goBack();
    }

    public void dw() {
        mp mpVar = this.dm;
        if (mpVar == null) {
            return;
        }
        mpVar.st(new SSWebView.ix() { // from class: com.byazt.wmb.st.6
            @Override // com.byazt.qc.SSWebView.ix
            public void st(int i) {
                mp mpVar2 = st.this.dm;
                if (mpVar2 != null) {
                    mpVar2.st(i);
                }
            }
        });
    }

    public void e() {
        SSWebView sSWebView = this.mi;
        if (sSWebView != null) {
            sSWebView.onResume();
            this.mi.resumeTimers();
            tp.st((View) this.mi, 1.0f);
            dw();
        }
    }

    public void eb() {
        re reVar = this.sl;
        if (reVar != null) {
            reVar.st(System.currentTimeMillis());
        }
    }

    public void ek() {
        mp mpVar = this.dm;
        if (mpVar != null) {
            mpVar.wy();
        }
        m mVar = this.lg;
        if (mVar != null) {
            mVar.st(true);
            this.lg.e();
        }
        re reVar = this.sl;
        if (reVar != null) {
            reVar.re();
        }
        SSWebView sSWebView = this.mi;
        if (sSWebView != null) {
            by.st(this.st, sSWebView);
            by.st(this.mi);
            this.mi.destroy();
        }
        this.mi = null;
    }

    public void f() {
        m mVar = this.lg;
        if (mVar != null) {
            mVar.v();
        }
    }

    public void g() {
        m mVar = this.lg;
        if (mVar != null) {
            mVar.l();
            this.lg.k();
        }
    }

    public boolean i() {
        return st(this.m);
    }

    public void iy() {
        m mVar = this.lg;
        if (mVar != null) {
            mVar.lg();
        }
    }

    public boolean jf() {
        mp mpVar = this.dm;
        if (mpVar == null) {
            return false;
        }
        return mpVar.p();
    }

    public void k(boolean z) {
    }

    public void l(boolean z) {
        if (this.dm == null || this.st.isFinishing()) {
            return;
        }
        try {
            this.dm.re(z);
        } catch (Exception e) {
            ax.st(e);
        }
    }

    public void lg() {
        this.lg = null;
    }

    public int m() {
        return this.t;
    }

    public boolean mi() {
        SSWebView sSWebView = this.mi;
        if (sSWebView != null) {
            return sSWebView.canGoBack();
        }
        return false;
    }

    public void p() {
        SSWebView sSWebView = this.mi;
        if (sSWebView != null) {
            sSWebView.loadUrl("about:blank");
        }
    }

    public void q() {
        m mVar = this.lg;
        if (mVar != null) {
            mVar.sl();
        }
    }

    public void re() {
        if (this.st.an() instanceof dm) {
            qj();
        } else {
            tp.st((View) this.mi, 8);
        }
    }

    public void sl() {
        SSWebView sSWebView = this.mi;
        if (sSWebView != null) {
            sSWebView.onResume();
        }
        mp mpVar = this.dm;
        if (mpVar != null) {
            mpVar.z();
            SSWebView sSWebView2 = this.mi;
            if (sSWebView2 != null) {
                if (sSWebView2.getVisibility() == 0) {
                    this.dm.re(true);
                    st(true);
                    st(false, true);
                } else {
                    this.dm.re(false);
                    st(false);
                    st(true, false);
                }
            }
        }
        re reVar = this.sl;
        if (reVar != null) {
            reVar.k();
        }
        com.byazt.uq.k kVar = this.v;
        if (kVar != null) {
            kVar.ix(false);
        }
    }

    public abstract void st(DownloadListener downloadListener, com.byazt.rv.ix ixVar);

    public abstract void st(boolean z, Map<String, Object> map, View view);

    public void t() {
        SSWebView sSWebView = this.mi;
        if (sSWebView != null) {
            sSWebView.onPause();
        }
        mp mpVar = this.dm;
        if (mpVar != null) {
            mpVar.ab();
            this.dm.re(false);
            st(false);
            st(true, false);
        }
        com.byazt.uq.k kVar = this.v;
        if (kVar != null) {
            kVar.l();
        }
    }

    public String v() {
        return this.ax;
    }

    public abstract String x();

    public boolean k() {
        return this.ek;
    }

    public void st() {
        SSWebView sSWebView = this.mi;
        if (sSWebView != null) {
            sSWebView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.wmb.st.3
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    SSWebView sSWebView2 = st.this.mi;
                    if (sSWebView2 == null || sSWebView2.getViewTreeObserver() == null) {
                        return;
                    }
                    st.this.mi.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    int measuredWidth = st.this.mi.getMeasuredWidth();
                    int measuredHeight = st.this.mi.getMeasuredHeight();
                    if (st.this.mi.getVisibility() == 0) {
                        st.this.ix(measuredWidth, measuredHeight);
                    }
                }
            });
        }
    }

    public boolean l() {
        if (!i()) {
            return false;
        }
        AtomicInteger atomicInteger = this.f;
        if (atomicInteger == null || atomicInteger.get() == 0) {
            return this.iy.get();
        }
        return true;
    }

    public void st(boolean z) {
        if (this.dm == null || this.st.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", z ? 1 : 0);
            this.dm.ix("viewableChange", jSONObject);
        } catch (Exception e) {
            ax.st(e);
        }
    }

    public void ix(boolean z) {
        if (this.dm == null || this.st.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            this.dm.ix("volumeChange", jSONObject);
        } catch (Exception e) {
            ax.st(e);
        }
    }

    public void st(boolean z, boolean z2) {
        if (this.dm == null || this.st.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            jSONObject.put("endcard_show", z2);
            this.dm.ix("endcard_control_event", jSONObject);
        } catch (Exception e) {
            ax.st(e);
        }
    }

    public boolean ix() {
        return this.e;
    }

    public void st(int i, int i2) {
        if (this.dm == null || this.st.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("downloadStatus", i);
            jSONObject.put("downloadProcessRate", i2);
            this.dm.l("showDownloadStatus", jSONObject);
        } catch (Exception e) {
            ax.st(e);
        }
    }

    public void st(long j, long j2, int i) {
        if (j2 > 0) {
            st(i, (int) ((j * 100) / j2));
        }
    }

    public void st(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        com.byazt.uq.ix.st(this.st).st(false).ix(false).st(sSWebView);
        p.st(sSWebView, z.k, zw.k(this.ix));
        tp.st((com.byazt.pn.l) sSWebView);
        sSWebView.setMixedContentMode(0);
    }

    public void st(int i) {
        tp.st((View) this.mi, 0);
        if (i == 1) {
            tp.st((View) this.mi, 0.0f);
        }
        if (i == 2) {
            gi();
        }
        mp mpVar = this.dm;
        if (mpVar != null) {
            mpVar.st(this.st.q());
            this.dm.st(uh.q(this.ix), false);
        }
    }

    public void st(Map<String, Object> map) {
        m mVar = this.lg;
        if (mVar != null) {
            mVar.m();
        }
    }

    public void st(boolean z, int i, String str) {
        m mVar = this.lg;
        if (mVar == null) {
            return;
        }
        if (z) {
            mVar.ix();
        } else {
            mVar.st(i, str);
        }
    }

    private boolean st(String str) {
        try {
            new URL(str);
            if (URLUtil.isValidUrl(str)) {
                if (Patterns.WEB_URL.matcher(str).matches()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public void st(JSONObject jSONObject) {
        mp mpVar = this.dm;
        if (mpVar == null) {
            ax.k("BaseEndCard", "mJsObject is null!");
        } else {
            mpVar.ix("showPlayAgainEntrance", jSONObject);
        }
    }

    public void st(zw zwVar) {
        this.ix = zwVar;
        this.ek = false;
    }
}
