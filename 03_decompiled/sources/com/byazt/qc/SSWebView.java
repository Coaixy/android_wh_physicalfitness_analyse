package com.byazt.qc;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsListView;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.byazt.ea.BizWebView;
import com.byazt.hd.ax;
import com.byazt.hd.x;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 35, 2395})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class SSWebView extends BizWebView {
    public boolean ax;
    public AtomicInteger c;
    public boolean dm;
    public JSONObject dw;
    public float e;
    public com.byazt.lc.st eb;
    public float ek;
    public int f;
    public ix g;
    public JSONObject gi;
    public AtomicBoolean i;
    public float iy;
    public x jf;
    public float lg;
    public float m;
    public JSONObject mi;
    public AtomicBoolean p;
    public int q;
    public JSONObject qj;
    public String re;
    public long sl;
    public long t;
    public long v;
    public AtomicBoolean x;
    public l z;

    public interface ix {
        void st(int i);
    }

    public interface l {
        void st(MotionEvent motionEvent);

        void st(boolean z);
    }

    @com.byazt.od.st(st = {0, 1, 35, 1373})
    public static class st extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (webView == null) {
                return true;
            }
            ViewGroup viewGroup = (ViewGroup) webView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(webView);
            }
            webView.destroy();
            return true;
        }
    }

    public SSWebView(Context context) {
        super(context);
        this.lg = 0.0f;
        this.m = 0.0f;
        this.v = 0L;
        this.sl = 0L;
        this.t = 0L;
        this.ax = false;
        this.ek = 20.0f;
        this.iy = 50.0f;
        this.i = new AtomicBoolean();
        this.p = new AtomicBoolean();
        this.x = new AtomicBoolean(true);
        this.c = new AtomicInteger();
    }

    private static boolean ix(View view) {
        try {
            Class<?> loadClass = view.getClass().getClassLoader().loadClass("androidx.viewpager.widget.ViewPager");
            if (loadClass != null) {
                if (loadClass.isInstance(view)) {
                    return true;
                }
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        try {
            Class<?> loadClass2 = view.getClass().getClassLoader().loadClass("androidx.viewpager.widget.ViewPager");
            if (loadClass2 != null) {
                return loadClass2.isInstance(view);
            }
            return false;
        } catch (Throwable th2) {
            ax.st(th2);
            return false;
        }
    }

    private boolean l(View view) {
        try {
            Class<?> loadClass = view.getClass().getClassLoader().loadClass("androidx.core.view.ScrollingView");
            if (loadClass != null) {
                if (loadClass.isInstance(view)) {
                    return true;
                }
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        try {
            Class<?> loadClass2 = view.getClass().getClassLoader().loadClass("androidx.core.view.ScrollingView");
            if (loadClass2 != null) {
                return loadClass2.isInstance(view);
            }
            return false;
        } catch (Throwable th2) {
            ax.st(th2);
            return false;
        }
    }

    private void re() {
        this.jf = null;
        this.g = null;
        setTouchStateListener(null);
        I_();
        this.eb = null;
        this.mi = null;
        this.dm = false;
    }

    @Override // com.byazt.ea.BizWebView, com.byazt.ea.MultiWebview
    public void G_() {
        re();
        super.G_();
    }

    public boolean H_() {
        x xVar = this.jf;
        if (xVar == null) {
            return false;
        }
        return xVar.st();
    }

    public void I_() {
        this.p.set(false);
        x xVar = this.jf;
        if (xVar != null) {
            com.byazt.lc.st stVar = this.eb;
            xVar.k(stVar != null ? stVar.st() : 0);
        }
    }

    @Override // com.byazt.ea.BizWebView, com.byazt.ea.MultiWebview, com.byazt.pn.l
    public void destroy() {
        super.destroy();
        re();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        l lVar = this.z;
        if (lVar != null) {
            lVar.st(true);
            this.z.st(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public com.byazt.lc.st getMaterialMeta() {
        return this.eb;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.i.set(true);
        if (this.p.get()) {
            ix(this.c.get(), this.x.get());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i.set(false);
        x xVar = this.jf;
        if (xVar != null) {
            com.byazt.lc.st stVar = this.eb;
            xVar.ix(stVar != null ? stVar.st() : 0);
        }
    }

    @Override // android.view.ViewGroup
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ViewParent st2;
        try {
            st(motionEvent);
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            if ((motionEvent.getActionMasked() == 2 || motionEvent.getActionMasked() == 0) && this.ax && (st2 = st((View) this)) != null) {
                st2.requestDisallowInterceptTouchEvent(true);
            }
            return onInterceptTouchEvent;
        } catch (Throwable unused) {
            return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // com.byazt.ea.BizWebView, com.byazt.pn.l
    public void onPause() {
        super.onPause();
        l lVar = this.z;
        if (lVar != null) {
            lVar.st(false);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        x xVar = this.jf;
        if (xVar != null) {
            if (z) {
                com.byazt.lc.st stVar = this.eb;
                xVar.st(stVar != null ? stVar.st() : 0);
            } else {
                com.byazt.lc.st stVar2 = this.eb;
                xVar.ix(stVar2 != null ? stVar2.st() : 0);
            }
        }
    }

    public void setCalculationMethod(int i) {
        this.f = i;
    }

    public void setCalculationTwistMethod(int i) {
        this.q = i;
    }

    public void setDeepShakeValue(float f) {
        this.e = f;
    }

    public void setIsPreventTouchEvent(boolean z) {
        this.ax = z;
    }

    public void setLandingPage(boolean z) {
        this.dm = z;
    }

    public void setMaterialMeta(com.byazt.lc.st stVar) {
        this.eb = stVar;
    }

    public void setOnShakeListener(ix ixVar) {
        this.g = ixVar;
    }

    public void setShakeInteractConf(JSONObject jSONObject) {
        this.gi = jSONObject;
    }

    public void setShakeValue(float f) {
        this.ek = f;
    }

    public void setTag(String str) {
        this.re = str;
    }

    public void setTouchStateListener(l lVar) {
        this.z = lVar;
    }

    public void setTwistConfig(JSONObject jSONObject) {
        this.dw = jSONObject;
    }

    public void setTwistInteractConf(JSONObject jSONObject) {
        this.qj = jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.byazt.ea.BizWebView, com.byazt.pn.l
    public void setWebViewClient(WebViewClient webViewClient) {
        if (webViewClient instanceof l) {
            setTouchStateListener((l) webViewClient);
        } else {
            setTouchStateListener(null);
        }
        if (webViewClient == 0) {
            webViewClient = new st();
        }
        super.setWebViewClient(webViewClient);
    }

    public void setWriggleValue(float f) {
        this.iy = f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewParent st(View view) {
        ViewParent parent = view.getParent();
        if ((parent instanceof AbsListView) || (parent instanceof ScrollView) || (parent instanceof HorizontalScrollView) || !(parent instanceof View)) {
            return parent;
        }
        View view2 = (View) parent;
        return (ix(view2) || l(view2)) ? parent : st(view2);
    }

    @Override // android.view.View
    public String getTag() {
        return this.re;
    }

    public void st(int i, boolean z) {
        this.x.set(z);
        this.c.set(i);
        this.p.set(true);
        if (this.i.get()) {
            ix(i, z);
        }
    }

    private void ix(int i, boolean z) {
        x xVar = this.jf;
        if (xVar == null) {
            this.jf = new x(getContext(), i, z);
        } else {
            xVar.st(z);
        }
        this.jf.st(this.ek);
        this.jf.l(this.e);
        this.jf.ix(this.iy);
        this.jf.st(this.dw);
        this.jf.l(this.gi);
        this.jf.ix(this.qj);
        this.jf.eb(this.f);
        this.jf.re(this.q);
        this.jf.st(new x.st() { // from class: com.byazt.qc.SSWebView.1
            @Override // com.byazt.hd.x.st
            public void st(int i2) {
                if (i2 == 1) {
                    SSWebView.this.st(1);
                } else {
                    if (i2 != 2) {
                        return;
                    }
                    SSWebView.this.st(2);
                }
            }
        });
        x xVar2 = this.jf;
        com.byazt.lc.st stVar = this.eb;
        xVar2.l(stVar != null ? stVar.st() : 0);
    }

    public void st(int i) {
        ix ixVar = this.g;
        if (ixVar != null) {
            ixVar.st(i);
        }
    }

    private void st(MotionEvent motionEvent) {
        if (!this.dm || this.eb == null) {
            return;
        }
        if ((this.re == null && this.mi == null) || motionEvent == null) {
            return;
        }
        try {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.lg = motionEvent.getRawX();
                this.m = motionEvent.getRawY();
                this.v = System.currentTimeMillis();
                this.mi = new JSONObject();
                if (this.ix != null) {
                    this.ix.setTag(2064056319, Long.valueOf(this.v));
                    return;
                }
                return;
            }
            if (action == 1 || action == 3) {
                this.mi.put("start_x", String.valueOf(this.lg));
                this.mi.put("start_y", String.valueOf(this.m));
                this.mi.put("offset_x", String.valueOf(motionEvent.getRawX() - this.lg));
                this.mi.put("offset_y", String.valueOf(motionEvent.getRawY() - this.m));
                this.mi.put("url", String.valueOf(getUrl()));
                this.mi.put("tag", "");
                this.sl = System.currentTimeMillis();
                if (this.ix != null) {
                    this.ix.setTag(2064056318, Long.valueOf(this.sl));
                }
                this.mi.put("down_time", this.v);
                this.mi.put("up_time", this.sl);
                if (com.byazt.ne.st.st().ix() != null) {
                    long j = this.t;
                    long j2 = this.v;
                    if (j != j2) {
                        this.t = j2;
                        com.byazt.ne.st.st();
                    }
                }
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }
}
