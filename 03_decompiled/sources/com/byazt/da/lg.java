package com.byazt.da;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.byazt.hv.by;
import com.byazt.hv.mp;
import com.byazt.hv.z;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.p;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.qc.SSWebView;
import com.byazt.tmb.ez;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.obs.services.internal.utils.Mimetypes;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.bu.ix
@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILEPLAY_NO_BUFFRING, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg implements com.byazt.bi.l {
    public boolean by;

    @com.byazt.bu.st(st = "end_card_param")
    public com.byazt.oe.st c;
    public com.byazt.zc.re dm;

    @com.byazt.bu.st(st = "orientation")
    public int dw;
    public com.byazt.zc.m eb;

    @com.byazt.bu.st(st = "material_meta")
    public zw f;

    @com.byazt.bu.st(st = "is_reward")
    public boolean g;

    @com.byazt.bu.st(st = "end_card_width")
    public int gi;

    @com.byazt.bu.st(st = "close_button")
    public View i;

    @com.byazt.bu.st(st = "web_view")
    public WeakReference<SSWebView> iy;

    @com.byazt.bu.st(st = "extra_map")
    public Map<String, Object> jf;
    public mp k;
    public com.byazt.uq.k mi;
    public double mp;

    @com.byazt.bu.st(st = "download_listener")
    public DownloadListener p;

    @com.byazt.bu.st(st = "event_tag")
    public String q;

    @com.byazt.bu.st(st = "end_card_height")
    public int qj;
    public String re;

    @com.byazt.bu.st(st = "activity")
    public TTBaseVideoActivity st;
    public String ut;
    public double vr;
    public double wy;

    @com.byazt.bu.st(st = "show_type")
    public int x;
    public double y;

    @com.byazt.bu.st(st = "action_type")
    public int z;
    public final Map<String, Bitmap> ab = new HashMap();
    public int ix = 0;
    public int l = 0;
    public int lg = 0;
    public String m = "";
    public boolean v = false;
    public boolean sl = false;
    public final AtomicBoolean t = new AtomicBoolean(true);
    public Handler j = new Handler(Looper.myLooper()) { // from class: com.byazt.da.lg.1
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            switch (message.what) {
                case 1:
                    lg.this.t();
                    break;
                case 2:
                    lg.this.eb();
                    break;
                case 3:
                    lg.this.mi();
                    break;
                case 4:
                    lg.this.dm();
                    break;
                case 5:
                    lg.this.lg();
                    break;
                case 6:
                    lg.this.m();
                    break;
                case 7:
                    lg.this.v();
                    break;
                case 8:
                    lg.this.sl();
                    break;
                case 9:
                    lg.this.ax();
                    break;
                case 10:
                    lg.this.ek();
                    break;
                case 11:
                    lg.this.e();
                    break;
                case 12:
                    lg.this.iy();
                    break;
                case 13:
                    lg.this.f();
                    break;
                case 14:
                    lg.this.q();
                    break;
            }
        }
    };
    public AtomicBoolean ax = new AtomicBoolean(false);
    public com.byazt.ww.st ek = new com.byazt.ww.st() { // from class: com.byazt.da.lg.6
        @Override // com.byazt.ww.st
        public int ix() {
            SSWebView sSWebView = lg.this.iy != null ? (SSWebView) lg.this.iy.get() : null;
            int measuredWidth = sSWebView != null ? sSWebView.getMeasuredWidth() : -1;
            return measuredWidth <= 0 ? tp.k((Context) lg.this.st) : measuredWidth;
        }

        @Override // com.byazt.ww.st
        public int st() {
            SSWebView sSWebView = lg.this.iy != null ? (SSWebView) lg.this.iy.get() : null;
            int measuredHeight = sSWebView != null ? sSWebView.getMeasuredHeight() : -1;
            return measuredHeight <= 0 ? tp.eb((Context) lg.this.st) : measuredHeight;
        }
    };
    public com.byazt.ww.mi e = new com.byazt.ww.mi() { // from class: com.byazt.da.lg.7
        @Override // com.byazt.ww.mi
        public void ix() {
            SSWebView sSWebView = lg.this.iy != null ? (SSWebView) lg.this.iy.get() : null;
            if (sSWebView == null) {
                return;
            }
            sSWebView.pauseTimers();
        }

        @Override // com.byazt.ww.mi
        public void st() {
            SSWebView sSWebView = lg.this.iy != null ? (SSWebView) lg.this.iy.get() : null;
            if (sSWebView == null) {
                return;
            }
            sSWebView.onPause();
        }
    };
    public final com.byazt.ww.ix yq = new com.byazt.ww.ix() { // from class: com.byazt.da.lg.8
        @Override // com.byazt.ww.ix
        public void st(boolean z, int i, String str) {
            if (z) {
                lg lgVar = lg.this;
                lgVar.sl = true;
                if (lgVar.by) {
                    lg lgVar2 = lg.this;
                    lgVar2.st(lgVar2.wy, lg.this.mp, lg.this.y, lg.this.vr, lg.this.ut);
                    lg.this.by = false;
                }
            }
            if (ez.v(lg.this.f)) {
                lg.this.st(z, i, str);
            }
        }
    };
    public final com.byazt.ih.st uh = new com.byazt.ih.st() { // from class: com.byazt.da.lg.9
        @Override // com.byazt.ih.st
        public void st() {
            lg.this.st.dm(1);
        }
    };

    private void g() {
        com.byazt.oe.st stVar = this.c;
        if (stVar == null) {
            return;
        }
        stVar.st(new com.byazt.oe.st() { // from class: com.byazt.da.lg.10
        });
    }

    private void i() {
        WeakReference<SSWebView> weakReference;
        if (this.ax.getAndSet(true) || (weakReference = this.iy) == null) {
            return;
        }
        try {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(weakReference.get(), "translationY", tp.eb((Context) this.st), 0.0f);
            ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            ofFloat.setDuration(1000L);
            ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.da.lg.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    lg.this.ax.set(false);
                }
            });
            ofFloat.start();
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    private void jf() {
        this.re = ez.lg(this.f);
        float po = this.f.po();
        if (TextUtils.isEmpty(this.re)) {
            return;
        }
        if (this.dw == 1) {
            if (this.re.contains("?")) {
                this.re += "&orientation=portrait";
            } else {
                this.re += "?orientation=portrait";
            }
        }
        if (this.re.contains("?")) {
            this.re += "&height=" + this.qj + "&width=" + this.gi + "&aspect_ratio=" + po;
        } else {
            this.re += "?height=" + this.qj + "&width=" + this.gi + "&aspect_ratio=" + po;
        }
        this.re = com.byazt.uy.st.st(this.re);
    }

    private void p() {
        WeakReference<SSWebView> weakReference;
        final SSWebView sSWebView;
        if (this.ax.getAndSet(true) || (weakReference = this.iy) == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(sSWebView, "translationY", 0.0f, tp.eb((Context) this.st));
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.setDuration(1000L);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.da.lg.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                tp.st((View) sSWebView, 8);
                lg.this.ax.set(false);
            }
        });
        ofFloat.start();
    }

    private void x() {
        mp mpVar = this.k;
        if (mpVar == null) {
            return;
        }
        mpVar.st(new SSWebView.ix() { // from class: com.byazt.da.lg.5
            @Override // com.byazt.qc.SSWebView.ix
            public void st(int i) {
                mp mpVar2 = lg.this.k;
                if (mpVar2 != null) {
                    mpVar2.st(i);
                }
            }
        });
    }

    public void ax() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.iy;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        sSWebView.onResume();
        sSWebView.resumeTimers();
        tp.st((View) sSWebView, 1.0f);
        x();
    }

    public void e() {
        com.byazt.zc.m mVar = this.eb;
        if (mVar != null) {
            mVar.v();
        }
    }

    public void ek() {
        com.byazt.zc.m mVar = this.eb;
        if (mVar != null) {
            mVar.lg();
        }
    }

    public void f() {
        com.byazt.zc.m mVar = this.eb;
        if (mVar != null) {
            mVar.l();
            this.eb.k();
        }
    }

    public void iy() {
        com.byazt.zc.m mVar = this.eb;
        if (mVar != null) {
            mVar.sl();
        }
    }

    public void lg() {
        this.eb = null;
    }

    public void m() {
        WeakReference<SSWebView> weakReference = this.iy;
        SSWebView sSWebView = weakReference != null ? weakReference.get() : null;
        if (sSWebView != null) {
            sSWebView.onResume();
        }
        mp mpVar = this.k;
        if (mpVar != null) {
            mpVar.z();
            if (sSWebView != null) {
                if (sSWebView.getVisibility() == 0) {
                    this.k.re(true);
                    st(true);
                    st(false, true);
                } else {
                    this.k.re(false);
                    st(false);
                    st(true, false);
                }
            }
        }
        com.byazt.zc.re reVar = this.dm;
        if (reVar != null) {
            reVar.k();
        }
        com.byazt.uq.k kVar = this.mi;
        if (kVar != null) {
            kVar.ix(false);
        }
    }

    public void q() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.iy;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        sSWebView.loadUrl("about:blank");
    }

    public void sl() {
        com.byazt.zc.re reVar = this.dm;
        if (reVar != null) {
            reVar.eb();
        }
    }

    public void t() {
        WeakReference<SSWebView> weakReference = this.iy;
        SSWebView sSWebView = weakReference != null ? weakReference.get() : null;
        if (sSWebView != null) {
            by.st(this.st, sSWebView);
            by.st(sSWebView);
            sSWebView.destroy();
        }
        WeakReference<SSWebView> weakReference2 = this.iy;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        mp mpVar = this.k;
        if (mpVar != null) {
            mpVar.wy();
        }
        com.byazt.zc.m mVar = this.eb;
        if (mVar != null) {
            mVar.st(true);
            this.eb.e();
        }
        com.byazt.zc.re reVar = this.dm;
        if (reVar != null) {
            reVar.re();
        }
        this.ab.clear();
    }

    public void v() {
        WeakReference<SSWebView> weakReference = this.iy;
        SSWebView sSWebView = weakReference != null ? weakReference.get() : null;
        if (sSWebView != null) {
            sSWebView.onPause();
        }
        mp mpVar = this.k;
        if (mpVar != null) {
            mpVar.ab();
            this.k.re(false);
            st(false);
            st(true, false);
        }
        com.byazt.uq.k kVar = this.mi;
        if (kVar != null) {
            kVar.l();
        }
    }

    public void dm() {
        if (this.st.an() instanceof com.byazt.zrg.dm) {
            p();
            return;
        }
        WeakReference<SSWebView> weakReference = this.iy;
        if (weakReference == null) {
            return;
        }
        tp.st((View) weakReference.get(), 8);
    }

    public void eb() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.iy;
        if (weakReference == null || (sSWebView = weakReference.get()) == null || this.v) {
            return;
        }
        sSWebView.loadUrl(this.re);
        this.v = true;
    }

    public void ix() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.iy;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        com.byazt.zc.m mVar = new com.byazt.zc.m(this.q, this.f, jSONObject, null);
        this.eb = mVar;
        mVar.st(jSONObject, "webview_source", (Object) 2);
        com.byazt.zc.re ix = new com.byazt.zc.re(this.f, sSWebView).ix(true);
        this.dm = ix;
        ix.st(true);
        jf();
        this.dm.st(k() ? "landingpage_endcard" : this.g ? "reward_endcard" : "fullscreen_endcard");
        mp mpVar = new mp(this.st) { // from class: com.byazt.da.lg.12
        };
        this.k = mpVar;
        mpVar.ix(sSWebView).st(this.f).ix(this.f.yj()).k(this.f.oe()).l(this.g ? 7 : 5).st(this.ek).eb(uh.q(this.f)).st(sSWebView).ix(com.byazt.pq.dm.st(this.f)).st(this.eb).st(this.q).st(this.jf).st(this.e).st(this.i).st(this.uh);
        this.k.st(this.yq);
    }

    public boolean k() {
        String str = this.re;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception unused) {
            return false;
        }
    }

    public void l() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.iy;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        com.byazt.uq.k kVar = new com.byazt.uq.k(this.st, this.k, this.f.yj(), this.dm) { // from class: com.byazt.da.lg.13
            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                com.byazt.zc.m mVar = lg.this.eb;
                if (mVar != null) {
                    mVar.mi();
                }
                super.onPageFinished(webView, str);
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                com.byazt.zc.m mVar = lg.this.eb;
                if (mVar != null) {
                    mVar.re();
                }
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                lg.this.t.set(false);
                lg lgVar = lg.this;
                lgVar.lg = i;
                lgVar.m = str;
                if (lgVar.eb != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", i);
                        jSONObject.put("msg", str);
                        lg.this.eb.ix(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                super.onReceivedError(webView, i, str, str2);
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            @TargetApi(21)
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (lg.this.eb != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", webResourceResponse.getStatusCode());
                        jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                        lg.this.eb.ix(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                if (lg.this.re.equals(String.valueOf(webResourceRequest.getUrl()))) {
                    if (webResourceRequest.isForMainFrame()) {
                        lg.this.t.set(false);
                    }
                    if (webResourceResponse != null) {
                        lg.this.lg = webResourceResponse.getStatusCode();
                        lg.this.m = "onReceivedHttpError";
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                WebResourceResponse st = lg.this.st(str);
                return st != null ? st : super.shouldInterceptRequest(webView, str);
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                try {
                    String uri = webResourceRequest.getUrl().toString();
                    if (lg.this.f != null) {
                        WebResourceResponse st = lg.this.st(uri);
                        if (st != null) {
                            return st;
                        }
                        if (TextUtils.isEmpty(lg.this.f.jr())) {
                            return super.shouldInterceptRequest(webView, uri);
                        }
                        lg.this.ix++;
                        return super.shouldInterceptRequest(webView, uri);
                    }
                    return super.shouldInterceptRequest(webView, uri);
                } catch (Throwable unused) {
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            @TargetApi(23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (webResourceRequest.isForMainFrame()) {
                    lg.this.t.set(false);
                }
                if (lg.this.eb != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", webResourceError.getErrorCode());
                        jSONObject.put("msg", webResourceError.getDescription());
                        lg.this.eb.ix(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                lg.this.lg = webResourceError.getErrorCode();
                lg.this.m = String.valueOf(webResourceError.getDescription());
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }
        };
        this.mi = kVar;
        sSWebView.setWebViewClient(kVar);
        st(sSWebView);
        sSWebView.setBackgroundColor(-1);
        sSWebView.setDisplayZoomControls(false);
        sSWebView.setWebChromeClient(new com.byazt.uq.l(this.k, this.dm) { // from class: com.byazt.da.lg.2
            @Override // com.byazt.uq.l, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
            }
        });
        sSWebView.setDownloadListener(this.p);
    }

    public void mi() {
        com.byazt.zc.re reVar = this.dm;
        if (reVar != null) {
            reVar.st(System.currentTimeMillis());
        }
    }

    public void re() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.iy;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        tp.st((View) sSWebView, 0);
        if (this.x == 1) {
            tp.st((View) sSWebView, 0.0f);
        }
        if (this.x == 2) {
            i();
        }
        mp mpVar = this.k;
        if (mpVar != null) {
            mpVar.st(uh.q(this.f), false);
        }
        st(true);
        ix(true);
        st(false, true);
    }

    @Override // com.byazt.bi.l
    public boolean st(Map<String, Object> map, Map<String, Object> map2, com.byazt.rd.st stVar) {
        if (this.z != 0) {
            re();
            return true;
        }
        st();
        ix();
        l();
        g();
        return true;
    }

    public void st(boolean z, int i, String str) {
        com.byazt.zc.m mVar = this.eb;
        if (mVar == null) {
            return;
        }
        if (z) {
            mVar.ix();
        } else {
            mVar.st(i, str);
        }
    }

    public void st() {
        final SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.iy;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        sSWebView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.da.lg.11
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                SSWebView sSWebView2 = sSWebView;
                if (sSWebView2 == null || sSWebView2.getViewTreeObserver() == null) {
                    return;
                }
                sSWebView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int measuredWidth = sSWebView.getMeasuredWidth();
                int measuredHeight = sSWebView.getMeasuredHeight();
                if (sSWebView.getVisibility() == 0) {
                    lg.this.st(measuredWidth, measuredHeight);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, int i2) {
        if (this.k == null || this.st.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", i);
            jSONObject.put("height", i2);
            this.k.ix("resize", jSONObject);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public void st(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        com.byazt.uq.ix.st(this.st).st(false).ix(false).st(sSWebView);
        p.st(sSWebView, z.k, zw.k(this.f));
        tp.st((com.byazt.pn.l) sSWebView);
        sSWebView.setMixedContentMode(0);
    }

    public void ix(boolean z) {
        if (this.k == null || this.st.isFinishing()) {
            return;
        }
        try {
            this.k.re(z);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public void st(boolean z) {
        if (this.k == null || this.st.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", z ? 1 : 0);
            this.k.ix("viewableChange", jSONObject);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public void st(boolean z, boolean z2) {
        if (this.k == null || this.st.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            jSONObject.put("endcard_show", z2);
            this.k.ix("endcard_control_event", jSONObject);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public void st(double d, double d2, double d3, double d4, String str) {
        if (this.k == null || this.st.isFinishing()) {
            return;
        }
        if (!this.sl) {
            this.wy = d;
            this.mp = d2;
            this.vr = d4;
            this.y = d3;
            this.ut = str;
            this.by = true;
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("x", d);
            jSONObject.put("y", d2);
            jSONObject.put("width", d3);
            jSONObject.put("height", d4);
            jSONObject.put("videoFrameKey", str);
            this.k.ix("endcardTransform", jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WebResourceResponse st(String str) {
        if (!str.startsWith("csjclientimg://")) {
            return null;
        }
        Bitmap bitmap = this.ab.get(str.replace("csjclientimg://", ""));
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return new WebResourceResponse(Mimetypes.MIMETYPE_HTML, "UTF-8", new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
    }
}
