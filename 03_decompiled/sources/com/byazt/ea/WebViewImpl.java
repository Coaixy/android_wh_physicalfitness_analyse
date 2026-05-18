package com.byazt.ea;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Paint;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.byazt.hd.lg;
import com.byazt.pn.ix;
import com.byazt.pn.l;
import com.byazt.qc.SSWebView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 321, 1733})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class WebViewImpl extends BaseWebView implements l {
    public static boolean ab = false;
    public volatile boolean mp;
    public Map<String, st> wy;
    public final com.byazt.pn.st y;

    public WebViewImpl(com.byazt.pn.st stVar, Context context) {
        super(st(context));
        this.mp = false;
        this.y = stVar;
        ix(context);
    }

    private void l(Context context) {
    }

    private static Context st(Context context) {
        return context;
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    @SuppressLint({"JavascriptInterface"})
    public void addJavascriptInterface(final Object obj, final String str) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.19
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (WebViewImpl.this.wy == null) {
                        WebViewImpl.this.wy = new HashMap();
                    }
                    ix ixVar = new ix(obj, str, WebViewImpl.this.y, WebViewImpl.this);
                    WebViewImpl.this.hashCode();
                    WebViewImpl.super.addJavascriptInterface(ixVar, str);
                    WebViewImpl.this.wy.put(str, ixVar);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public boolean canGoBack() {
        if (!st()) {
            return false;
        }
        try {
            return super.canGoBack();
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // android.webkit.WebView
    public boolean canGoBackOrForward(int i) {
        try {
            return super.canGoBackOrForward(i);
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // android.webkit.WebView
    public boolean canGoForward() {
        try {
            return super.canGoForward();
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public void clearCache(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.clearCache(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public void clearFormData() {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.clearFormData();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public void clearHistory() {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.clearHistory();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public void clearView() {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.47
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.clearView();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, android.view.View, com.byazt.pn.l
    public void computeScroll() {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.16
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.computeScroll();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.ea.BaseWebView, android.webkit.WebView
    public void destroy() {
        if (this.mp) {
            return;
        }
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.27
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (WebViewImpl.this.mp) {
                        return;
                    }
                    WebViewImpl.this.ix();
                    if (WebViewImpl.this.wy != null) {
                        Iterator it = WebViewImpl.this.wy.keySet().iterator();
                        while (it.hasNext()) {
                            WebViewImpl.super.removeJavascriptInterface((String) it.next());
                        }
                        WebViewImpl.this.wy = null;
                    }
                    WebViewImpl.super.destroy();
                    WebViewImpl.this.hashCode();
                    WebViewImpl.this.y.hashCode();
                    WebViewImpl.this.mp = true;
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public void evaluateJavascript(final String str, final ValueCallback<String> valueCallback) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.26
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.evaluateJavascript(str, valueCallback);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.ea.BaseWebView
    public WebChromeClient getChromeClient() {
        return this.l;
    }

    @Override // com.byazt.ea.BaseWebView
    public com.byazt.qc.ix getClient() {
        return this.ix;
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public int getContentHeight() {
        if (st()) {
            try {
                return super.getContentHeight();
            } catch (Throwable unused) {
                return 1;
            }
        }
        final Object obj = new Object();
        final int[] iArr = {-1};
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.7
            @Override // java.lang.Runnable
            public void run() {
                iArr[0] = WebViewImpl.super.getContentHeight();
                synchronized (obj) {
                    obj.notifyAll();
                }
            }
        });
        try {
            if (iArr[0] < 0) {
                synchronized (obj) {
                    obj.wait(5000L);
                }
            }
        } catch (InterruptedException unused2) {
        }
        return iArr[0];
    }

    @Override // com.byazt.ea.BaseWebView
    public Map<String, st> getJavascriptInterfaces() {
        return this.wy;
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public int getProgress() {
        if (st()) {
            try {
                return super.getProgress();
            } catch (Throwable unused) {
                return 100;
            }
        }
        final Object obj = new Object();
        final int[] iArr = {-1};
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.6
            @Override // java.lang.Runnable
            public void run() {
                iArr[0] = WebViewImpl.super.getProgress();
                synchronized (obj) {
                    obj.notifyAll();
                }
            }
        });
        try {
            if (iArr[0] < 0) {
                synchronized (obj) {
                    obj.wait(5000L);
                }
            }
        } catch (InterruptedException unused2) {
        }
        return iArr[0];
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public String getUrl() {
        if (st()) {
            try {
                return super.getUrl();
            } catch (Throwable unused) {
            }
        }
        com.byazt.qc.ix ixVar = this.ix;
        if (ixVar != null) {
            return ixVar.ix();
        }
        return null;
    }

    @Override // com.byazt.pn.l
    public String getUserAgentString() {
        if (st()) {
            try {
                return getSettings().getUserAgentString();
            } catch (Throwable unused) {
                return "";
            }
        }
        final Object obj = new Object();
        final String[] strArr = {""};
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.25
            @Override // java.lang.Runnable
            public void run() {
                strArr[0] = WebViewImpl.this.getSettings().getUserAgentString();
                synchronized (obj) {
                    obj.notifyAll();
                }
            }
        });
        try {
            String str = strArr[0];
            if (str == null || str.length() == 0) {
                synchronized (obj) {
                    obj.wait(5000L);
                }
            }
        } catch (InterruptedException unused2) {
        }
        return strArr[0];
    }

    @Override // com.byazt.pn.l
    public View getView() {
        return this;
    }

    @Override // com.byazt.pn.l
    public WebView getWebView() {
        return this;
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public void goBack() {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.goBack();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public void goBackOrForward(final int i) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.goBackOrForward(i);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public void goForward() {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.goForward();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.webkit.WebView
    public void loadData(final String str, final String str2, final String str3) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.56
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.loadData(str, str2, str3);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(final String str, final String str2, final String str3, final String str4, final String str5) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.58
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.setJavaScriptEnabled(str);
                    WebViewImpl.super.loadDataWithBaseURL(str, str2, str3, str4, str5);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView
    @TargetApi(19)
    public void loadUrl(final String str, final Map<String, String> map) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.23
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.setJavaScriptEnabled(str);
                    WebViewImpl.super.loadUrl(str, map);
                    com.byazt.qc.ix ixVar = WebViewImpl.this.ix;
                    if (ixVar != null) {
                        ixVar.st(str);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public void onPause() {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.24
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.onPause();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public void onResume() {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.4
            @Override // java.lang.Runnable
            public void run() {
                WebViewImpl.super.onResume();
            }
        });
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Pair<Boolean, Boolean> st;
        ix.st stVar = this.z;
        return (stVar == null || (st = stVar.st(this, motionEvent)) == null || !((Boolean) st.first).booleanValue()) ? super.onTouchEvent(motionEvent) : ((Boolean) st.second).booleanValue();
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public void pauseTimers() {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.48
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.pauseTimers();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public void postUrl(final String str, final byte[] bArr) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.45
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.setJavaScriptEnabled(str);
                    WebViewImpl.super.postUrl(str, bArr);
                    com.byazt.qc.ix ixVar = WebViewImpl.this.ix;
                    if (ixVar != null) {
                        ixVar.st(str);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public void reload() {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.60
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.reload();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.view.ViewGroup, com.byazt.pn.l
    public void removeAllViews() {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.50
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.removeAllViews();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public void removeJavascriptInterface(final String str) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.28
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (WebViewImpl.this.mp) {
                        return;
                    }
                    WebViewImpl.this.hashCode();
                    WebViewImpl.super.removeJavascriptInterface(str);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public void resumeTimers() {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.49
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.resumeTimers();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setAllowFileAccess(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.46
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.sl = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setAllowFileAccess(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setAllowFileAccessFromFileURLs(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.52
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.m = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setAllowFileAccessFromFileURLs(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setAllowUniversalAccessFromFileURLs(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.53
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.lg = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setAllowUniversalAccessFromFileURLs(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.view.View, com.byazt.pn.l
    public void setAlpha(final float f) {
        super.setAlpha(f);
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.44
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.setAlpha(f);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setAppCacheEnabled(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.29
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.x = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setAppCacheEnabled(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, android.view.View, com.byazt.pn.l
    public void setBackgroundColor(final int i) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.15
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.eb = Integer.valueOf(i);
                    WebViewImpl.super.setBackgroundColor(i);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setBlockNetworkImage(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.51
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.v = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setBlockNetworkImage(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setBuiltInZoomControls(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.35
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.q = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setBuiltInZoomControls(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setCacheMode(final int i) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.22
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.c = Integer.valueOf(i);
                    WebViewImpl.this.getSettings().setCacheMode(i);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setDatabaseEnabled(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.42
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.t = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setDatabaseEnabled(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setDefaultFontSize(final int i) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.40
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.ek = Integer.valueOf(i);
                    WebViewImpl.this.getSettings().setDefaultFontSize(i);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setDefaultTextEncodingName(final String str) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.39
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl webViewImpl = WebViewImpl.this;
                    webViewImpl.e = str;
                    webViewImpl.getSettings().setDefaultTextEncodingName(str);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setDisplayZoomControls(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.21
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.dw = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setDisplayZoomControls(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setDomStorageEnabled(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.33
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.g = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setDomStorageEnabled(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public void setDownloadListener(final DownloadListener downloadListener) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.13
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl webViewImpl = WebViewImpl.this;
                    DownloadListener downloadListener2 = downloadListener;
                    webViewImpl.k = downloadListener2;
                    WebViewImpl.super.setDownloadListener(downloadListener2);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setJavaScriptCanOpenWindowsAutomatically(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.32
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.jf = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setJavaScriptCanOpenWindowsAutomatically(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setJavaScriptEnabled(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.20
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.gi = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setJavaScriptEnabled(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, android.view.View, com.byazt.pn.l
    public void setLayerType(final int i, final Paint paint) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.17
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.setLayerType(i, paint);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setLayoutAlgorithm(final WebSettings.LayoutAlgorithm layoutAlgorithm) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.36
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl webViewImpl = WebViewImpl.this;
                    webViewImpl.f = layoutAlgorithm;
                    webViewImpl.getSettings().setLayoutAlgorithm(layoutAlgorithm);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setLoadWithOverviewMode(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.37
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.iy = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setLoadWithOverviewMode(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setMediaPlaybackRequiresUserGesture(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.55
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.mi = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setMediaPlaybackRequiresUserGesture(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setMixedContentMode(final int i) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.41
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.ax = Integer.valueOf(i);
                    WebViewImpl.this.getSettings().setMixedContentMode(i);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public void setNetworkAvailable(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.12
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.qj = Boolean.valueOf(z);
                    WebViewImpl.super.setNetworkAvailable(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.view.View, com.byazt.pn.l
    public void setOnScrollChangeListener(final View.OnScrollChangeListener onScrollChangeListener) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.57
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl webViewImpl = WebViewImpl.this;
                    View.OnScrollChangeListener onScrollChangeListener2 = onScrollChangeListener;
                    webViewImpl.re = onScrollChangeListener2;
                    WebViewImpl.super.setOnScrollChangeListener(onScrollChangeListener2);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, android.view.View, com.byazt.pn.l
    public void setOverScrollMode(final int i) {
        super.setOverScrollMode(i);
        lg.ix().post(new Runnable() { // from class: com.byazt.ea.WebViewImpl.18
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.setOverScrollMode(i);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setSavePassword(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.54
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.dm = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setSavePassword(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setSupportZoom(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.30
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.i = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setSupportZoom(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.ix
    public void setTouchEventListener(ix.st stVar) {
        this.z = stVar;
    }

    @Override // com.byazt.pn.l
    public void setUseWideViewPort(final boolean z) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.31
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.p = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setUseWideViewPort(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setUserAgentString(final String str) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.38
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.getSettings().setUserAgentString(str);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.view.View, com.byazt.pn.l
    public void setVisibility(final int i) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.43
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.setVisibility(i);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public void setWebChromeClient(final WebChromeClient webChromeClient) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.14
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl webViewImpl = WebViewImpl.this;
                    WebChromeClient webChromeClient2 = webChromeClient;
                    webViewImpl.l = webChromeClient2;
                    WebViewImpl.super.setWebChromeClient(webChromeClient2);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public void setWebViewClient(final WebViewClient webViewClient) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.11
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewClient webViewClient2 = webViewClient;
                    if (webViewClient2 == null) {
                        webViewClient2 = new SSWebView.st();
                    } else if (webViewClient2 instanceof com.byazt.qc.ix) {
                        webViewClient2 = ((com.byazt.qc.ix) webViewClient2).st();
                    }
                    WebViewImpl.this.ix = new com.byazt.qc.ix(webViewClient2);
                    WebViewImpl webViewImpl = WebViewImpl.this;
                    WebViewImpl.super.setWebViewClient(webViewImpl.ix);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.59
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.stopLoading();
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJavaScriptEnabled(String str) {
        WebSettings settings;
        try {
            if (TextUtils.isEmpty(str) || (settings = getSettings()) == null || ab) {
                return;
            }
            if (Uri.parse(str).getScheme().equals("file")) {
                settings.setJavaScriptEnabled(false);
            } else {
                settings.setJavaScriptEnabled(true);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.webkit.WebView, com.byazt.pn.l
    public void loadUrl(final String str) {
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.34
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.setJavaScriptEnabled(str);
                    WebViewImpl.super.loadUrl(str);
                    com.byazt.qc.ix ixVar = WebViewImpl.this.ix;
                    if (ixVar != null) {
                        ixVar.st(str);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void k() {
        try {
            WebSettings settings = getSettings();
            if (settings != null) {
                settings.setSavePassword(false);
            }
        } catch (Throwable unused) {
        }
    }

    public WebViewImpl(com.byazt.pn.st stVar, Context context, AttributeSet attributeSet) {
        super(st(context), attributeSet);
        this.mp = false;
        this.y = stVar;
        ix(context);
    }

    private void ix(Context context) {
        l(context);
        k();
        l();
    }

    private void l() {
        try {
            removeJavascriptInterface("searchBoxJavaBridge_");
            removeJavascriptInterface("accessibility");
            removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.ea.BaseWebView
    public void ix() {
        super.ix();
        st(new Runnable() { // from class: com.byazt.ea.WebViewImpl.1
            @Override // java.lang.Runnable
            @SuppressLint({"[ByDesign3.3]AvoidContentOrFileExecuteJS", "SetJavaScriptEnabled"})
            public void run() {
                try {
                    WebSettings settings = WebViewImpl.this.getSettings();
                    WebViewImpl.this.removeAllViews();
                    WebViewImpl.this.stopLoading();
                    WebViewImpl.this.setWebChromeClient(null);
                    WebViewImpl.this.setWebViewClient(null);
                    WebViewImpl.this.setDownloadListener(null);
                    settings.setJavaScriptEnabled(true);
                    settings.setAppCacheEnabled(false);
                    settings.setSupportZoom(false);
                    settings.setUseWideViewPort(true);
                    settings.setJavaScriptCanOpenWindowsAutomatically(true);
                    settings.setDomStorageEnabled(true);
                    settings.setBuiltInZoomControls(false);
                    settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
                    settings.setLoadWithOverviewMode(false);
                    settings.setDefaultTextEncodingName("UTF-8");
                    settings.setDefaultFontSize(16);
                    if (WebViewImpl.this.wy != null) {
                        Iterator it = WebViewImpl.this.wy.keySet().iterator();
                        while (it.hasNext()) {
                            WebViewImpl.this.removeJavascriptInterface((String) it.next());
                        }
                        WebViewImpl.this.wy = null;
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    public WebViewImpl(com.byazt.pn.st stVar, Context context, AttributeSet attributeSet, int i) {
        super(st(context), attributeSet, i);
        this.mp = false;
        this.y = stVar;
        ix(context);
    }

    @Override // com.byazt.pn.l
    public void st(String str, String str2, Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("event", str2);
            jSONObject.putOpt(RemoteMessageConst.MessageBody.PARAM, obj);
            ix(str, "csjEventListener", jSONObject);
        } catch (JSONException unused) {
        }
    }
}
