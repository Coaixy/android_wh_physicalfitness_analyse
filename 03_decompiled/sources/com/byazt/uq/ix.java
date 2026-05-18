package com.byazt.uq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.byazt.hd.ax;
import com.byazt.nf.mi;
import java.lang.ref.WeakReference;

@com.byazt.od.st(st = {0, 1, 770, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public WeakReference<Context> st;
    public boolean ix = true;
    public boolean l = true;
    public boolean k = true;
    public boolean eb = true;
    public boolean re = true;
    public boolean mi = true;
    public boolean dm = true;

    private ix(Context context) {
        this.st = new WeakReference<>(context);
    }

    public static ix st(Context context) {
        return new ix(context);
    }

    public ix ix(boolean z) {
        this.l = z;
        return this;
    }

    private void ix(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            ax.l(th.toString());
        }
    }

    public ix st(boolean z) {
        this.dm = z;
        return this;
    }

    public void st(final com.byazt.pn.l lVar) {
        mi.st(new Runnable() { // from class: com.byazt.uq.ix.1
            @Override // java.lang.Runnable
            public void run() {
                ix.this.st(lVar.getWebView());
            }
        });
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void st(WebView webView) {
        if (webView == null || this.st.get() == null) {
            return;
        }
        ix(webView);
        WebSettings settings = webView.getSettings();
        st(settings);
        if (settings == null) {
            return;
        }
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Exception e) {
            ax.st(e);
        }
        try {
            if (this.l) {
                settings.setSupportZoom(true);
                settings.setBuiltInZoomControls(true);
            } else {
                settings.setSupportZoom(false);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(this.k);
        settings.setDomStorageEnabled(this.eb);
        settings.setAllowFileAccess(false);
        settings.setBlockNetworkImage(true ^ this.mi);
        settings.setDisplayZoomControls(false);
        if (Build.VERSION.SDK_INT < 28) {
            this.dm = false;
        }
        try {
            boolean z = this.dm;
            if (!z) {
                webView.setLayerType(0, null);
            } else if (z) {
                webView.setLayerType(2, null);
            }
        } catch (Throwable th2) {
            ax.st(th2);
        }
    }

    private void st(WebSettings webSettings) {
        try {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th) {
            ax.l(th.toString());
        }
    }

    public static String st(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || "0".equals(str2) || !str.contains("{{ad_id}}")) {
            return null;
        }
        return "javascript:(function () {    var JS_ACTLOG_URL = '" + str.replace("{{ad_id}}", str2) + "';    var head = document.getElementsByTagName('head')[0];    var script = document.createElement('script');    script.type = 'text/javascript';    script.src = JS_ACTLOG_URL;    head?.appendChild(script);})();";
    }
}
