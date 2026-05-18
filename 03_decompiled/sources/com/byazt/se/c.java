package com.byazt.se;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeUtil;

@com.byazt.od.st(st = {0, 1, 512, 169})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class c extends st {
    public static final /* synthetic */ boolean lg = true;
    public com.byazt.pn.l dm;
    public String mi;

    public void eb() {
        com.byazt.pn.l lVar = this.dm;
        if (lVar != null) {
            lVar.removeJavascriptInterface(this.mi);
        }
    }

    @Override // com.byazt.se.st
    public Context getContext(m mVar) {
        Context context = mVar.eb;
        if (context != null) {
            return context;
        }
        com.byazt.pn.l lVar = mVar.st;
        if (lVar != null) {
            View view = lVar.getView();
            if (view != null) {
                return view.getContext();
            }
            WebView webView = mVar.st.getWebView();
            if (webView != null) {
                return webView.getContext();
            }
        }
        throw new IllegalStateException("WebView cannot be null!");
    }

    @Override // com.byazt.se.st
    @JavascriptInterface
    public void invokeMethod(String str) {
        super.invokeMethod(str);
    }

    @SuppressLint({"AddJavascriptInterface"})
    public void k() {
        if (!lg && this.dm == null) {
            throw new AssertionError();
        }
        com.byazt.pn.l lVar = this.dm;
        if (lVar != null) {
            lVar.addJavascriptInterface(this, this.mi);
        }
    }

    @Override // com.byazt.se.st
    public void l() {
        super.l();
        eb();
    }

    @Override // com.byazt.se.st
    public String st() {
        return this.dm.getUrl();
    }

    @Override // com.byazt.se.st
    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    public void st(m mVar) {
        this.dm = mVar.st;
        this.mi = mVar.l;
        if (mVar.ax) {
            return;
        }
        k();
    }

    @Override // com.byazt.se.st
    public void st(String str, e eVar) {
        if (eVar != null && !TextUtils.isEmpty(eVar.dm)) {
            String str2 = eVar.dm;
            st(str, String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Base64.encodeToString(String.format("iframe[src=\"%s\"", str2).getBytes(), 2), str, Base64.encodeToString(str2.getBytes(), 2)));
            return;
        }
        super.st(str, eVar);
    }

    @Override // com.byazt.se.st
    public void st(String str) {
        st(str, BridgeUtil.JAVASCRIPT_STR + this.mi + "._handleMessageFromToutiao(" + str + ")");
    }

    private void st(String str, String str2) {
        if (this.eb || TextUtils.isEmpty(str2) || this.eb) {
            return;
        }
        try {
            this.dm.evaluateJavascript(str2, null);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }
}
