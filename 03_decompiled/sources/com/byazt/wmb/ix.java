package com.byazt.wmb;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.byazt.b.ix;
import com.byazt.hd.ax;
import com.byazt.hv.mp;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.uh;
import com.byazt.pq.dm;
import com.byazt.qc.SSWebView;
import com.byazt.tmb.ez;
import com.byazt.tmb.s;
import com.byazt.tmb.zw;
import com.byazt.zc.m;
import com.byazt.zc.re;
import com.byazt.zrg.eb;
import com.byazt.zv.AbstractEndCardFrameLayout;
import com.obs.services.internal.utils.Mimetypes;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 695, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends st {
    public double ab;
    public final Map<String, Bitmap> c;
    public final com.byazt.ih.st dw;
    public final com.byazt.ww.ix gi;
    public String mp;
    public double qj;
    public double wy;
    public boolean y;
    public double z;

    public ix(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, String str, int i, int i2, boolean z, AbstractEndCardFrameLayout abstractEndCardFrameLayout) {
        super(tTBaseVideoActivity, zwVar, str, i, i2, z);
        this.c = new HashMap();
        this.dw = new com.byazt.ih.st() { // from class: com.byazt.wmb.ix.1
            @Override // com.byazt.ih.st
            public void st() {
                ix.this.st.dm(1);
            }
        };
        this.gi = new com.byazt.ww.ix() { // from class: com.byazt.wmb.ix.2
            @Override // com.byazt.ww.ix
            public void st(boolean z2, int i3, String str2) {
                if (z2) {
                    ix ixVar = ix.this;
                    ixVar.e = true;
                    if (ixVar.y) {
                        ix ixVar2 = ix.this;
                        ixVar2.st(ixVar2.qj, ix.this.z, ix.this.ab, ix.this.wy, ix.this.mp);
                        ix.this.y = false;
                    }
                }
                if (ez.v(ix.this.ix)) {
                    ix.this.st(z2, i3, str2);
                }
                SSWebView sSWebView = ix.this.mi;
                if (sSWebView != null) {
                    if (sSWebView.getVisibility() == 0) {
                        ix.this.dm.re(true);
                        ix.this.st(true);
                        ix.this.st(false, true);
                    } else {
                        ix.this.dm.re(false);
                        ix.this.st(false);
                        ix.this.st(true, false);
                    }
                }
            }
        };
        this.mi = abstractEndCardFrameLayout.getEndCardWebView();
        st();
    }

    private void z() {
        this.m = ez.lg(this.ix);
        float po = this.ix.po();
        if (TextUtils.isEmpty(this.m)) {
            return;
        }
        String trim = this.m.trim();
        this.m = trim;
        if (this.q == 1) {
            if (trim.contains("?")) {
                this.m += "&orientation=portrait";
            } else {
                this.m += "?orientation=portrait";
            }
        }
        if (this.m.contains("?")) {
            this.m += "&height=" + this.jf + "&width=" + this.g + "&aspect_ratio=" + po;
        } else {
            this.m += "?height=" + this.jf + "&width=" + this.g + "&aspect_ratio=" + po;
        }
        this.m = com.byazt.uy.st.st(this.m);
    }

    @Override // com.byazt.wmb.st
    public void ek() {
        super.ek();
        this.c.clear();
    }

    public boolean gi() {
        String str = this.m;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception unused) {
            return false;
        }
    }

    public void qj() {
        SSWebView sSWebView;
        if (this.ek || (sSWebView = this.mi) == null || sSWebView.getWebView() == null) {
            return;
        }
        this.mi.loadUrl(this.m);
        this.ek = true;
    }

    @Override // com.byazt.wmb.st
    public String x() {
        return "endcard";
    }

    @Override // com.byazt.wmb.st
    public void st(boolean z, Map<String, Object> map, View view) {
        if (this.mi == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        m mVar = new m(this.l, this.ix, jSONObject, null);
        this.lg = mVar;
        mVar.st(jSONObject, "webview_source", (Object) 2);
        re ix = new re(this.ix, this.mi).ix(true);
        this.sl = ix;
        ix.st(true);
        z();
        this.sl.st(gi() ? "landingpage_endcard" : z ? "reward_endcard" : "fullscreen_endcard");
        mp mpVar = new mp(this.st);
        this.dm = mpVar;
        mpVar.ix(this.mi).st(this.ix).ix(this.ix.yj()).k(this.ix.oe()).l(z ? 7 : 5).st(this.p).eb(uh.q(this.ix)).st(this.mi).ix(dm.st(this.ix)).st(this.lg).st(this.l).st(map).st(this.x).st(view).l(this.st.st()).st(this.dw);
        this.dm.st(this.gi);
    }

    @Override // com.byazt.wmb.st
    public void st(DownloadListener downloadListener, com.byazt.rv.ix ixVar) {
        if (this.mi == null) {
            return;
        }
        com.byazt.uq.k kVar = new com.byazt.uq.k(this.st, this.dm, this.ix.yj(), this.sl) { // from class: com.byazt.wmb.ix.3
            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                m mVar = ix.this.lg;
                if (mVar != null) {
                    mVar.mi();
                }
                super.onPageFinished(webView, str);
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                m mVar = ix.this.lg;
                if (mVar != null) {
                    mVar.re();
                }
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                ix.this.iy.set(false);
                ix.this.f = this.dm;
                ix ixVar2 = ix.this;
                ixVar2.t = i;
                ixVar2.ax = str;
                if (ixVar2.lg != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", i);
                        jSONObject.put("msg", str);
                        ix.this.lg.ix(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                super.onReceivedError(webView, i, str, str2);
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            @TargetApi(21)
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (ix.this.lg != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", webResourceResponse.getStatusCode());
                        jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                        ix.this.lg.ix(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                if (ix.this.m.equals(String.valueOf(webResourceRequest.getUrl()))) {
                    if (webResourceRequest.isForMainFrame()) {
                        ix.this.iy.set(false);
                        ix.this.f = this.dm;
                    }
                    if (webResourceResponse != null) {
                        ix.this.t = webResourceResponse.getStatusCode();
                        ix.this.ax = "onReceivedHttpError";
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                WebResourceResponse st = ix.this.st(str);
                return st != null ? st : super.shouldInterceptRequest(webView, str);
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                try {
                    String uri = webResourceRequest.getUrl().toString();
                    ix ixVar2 = ix.this;
                    if (ixVar2.ix != null) {
                        WebResourceResponse st = ixVar2.st(uri);
                        if (st != null) {
                            return st;
                        }
                        if (TextUtils.isEmpty(ix.this.ix.jr())) {
                            return super.shouldInterceptRequest(webView, uri);
                        }
                        ix.this.eb++;
                        return super.shouldInterceptRequest(webView, uri);
                    }
                    return super.shouldInterceptRequest(webView, uri);
                } catch (Throwable th) {
                    ax.l("CommonEndCard", "shouldInterceptRequest error1", th);
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            @TargetApi(23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (webResourceRequest.isForMainFrame()) {
                    ix.this.iy.set(false);
                    ix.this.f = this.dm;
                }
                if (ix.this.lg != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", webResourceError.getErrorCode());
                        jSONObject.put("msg", webResourceError.getDescription());
                        ix.this.lg.ix(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                ix.this.t = webResourceError.getErrorCode();
                ix.this.ax = String.valueOf(webResourceError.getDescription());
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }
        };
        this.v = kVar;
        this.mi.setWebViewClient(kVar);
        st(this.mi);
        this.mi.setBackgroundColor(-1);
        this.mi.setDisplayZoomControls(false);
        this.mi.setWebChromeClient(new com.byazt.uq.l(this.dm, this.sl) { // from class: com.byazt.wmb.ix.4
            @Override // com.byazt.uq.l, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
            }
        });
        this.mi.setDownloadListener(downloadListener);
    }

    @Override // com.byazt.wmb.st
    public void st(int i) {
        super.st(i);
        st(true);
        l(true);
        st(false, true);
    }

    public void st(double d, double d2, double d3, double d4, String str) {
        if (this.dm == null || this.st.isFinishing()) {
            return;
        }
        if (!this.e) {
            this.qj = d;
            this.z = d2;
            this.wy = d4;
            this.ab = d3;
            this.mp = str;
            this.y = true;
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("x", d);
            jSONObject.put("y", d2);
            jSONObject.put("width", d3);
            jSONObject.put("height", d4);
            jSONObject.put("videoFrameKey", str);
            this.dm.ix("endcardTransform", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void st(com.byazt.ty.ax axVar) {
        double d;
        double d2;
        double d3;
        double d4;
        if (s.x(this.ix)) {
            double d5 = this.g;
            double d6 = this.jf;
            if (axVar == null || !this.st.an().mi() || (axVar.dm() == 0.0d && axVar.lg() == 0.0d)) {
                d = d5;
                d2 = d6;
                d3 = 0.0d;
                d4 = 0.0d;
            } else {
                double re = axVar.re();
                d3 = re;
                d4 = axVar.mi();
                d = axVar.dm();
                d2 = axVar.lg();
            }
            st(d3, d4, d, d2, null);
            if (this.st.an() instanceof eb) {
                return;
            }
            final double d7 = d3;
            final double d8 = d4;
            final double d9 = d;
            final double d10 = d2;
            com.byazt.b.ix.st(2147483647L, ez.st(this.ix), new ix.InterfaceC0109ix() { // from class: com.byazt.wmb.ix.5
                @Override // com.byazt.b.ix.InterfaceC0109ix
                public void st(Bitmap bitmap) {
                    if (bitmap != null) {
                        String valueOf = String.valueOf(bitmap.hashCode());
                        ix.this.c.put(valueOf, bitmap);
                        ix.this.st(d7, d8, d9, d10, valueOf);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WebResourceResponse st(String str) {
        if (!str.startsWith("csjclientimg://")) {
            return null;
        }
        Bitmap bitmap = this.c.get(str.replace("csjclientimg://", ""));
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return new WebResourceResponse(Mimetypes.MIMETYPE_HTML, "UTF-8", new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
    }
}
