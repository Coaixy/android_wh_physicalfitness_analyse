package com.kwad.sdk.core.webview.a;

import android.annotation.TargetApi;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.kwad.sdk.core.config.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends WebViewClient {
    private boolean bbn = true;
    protected String mUniqueId = "";

    public final void setNeedHybridLoad(boolean z) {
        this.bbn = z;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (!this.bbn || !e.JW()) {
            return super.shouldInterceptRequest(webView, str);
        }
        com.kwad.sdk.core.d.c.d("HybridWebViewClient", "shouldInterceptRequest: " + str);
        WebResourceResponse ac = com.kwad.sdk.core.webview.b.a.Px().ac(str, this.mUniqueId);
        return ac == null ? super.shouldInterceptRequest(webView, str) : ac;
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (this.bbn && e.JW()) {
            String uri = webResourceRequest.getUrl().toString();
            com.kwad.sdk.core.d.c.d("HybridWebViewClient", "shouldInterceptRequestAPI 21: " + uri);
            WebResourceResponse ac = com.kwad.sdk.core.webview.b.a.Px().ac(uri, this.mUniqueId);
            return ac == null ? super.shouldInterceptRequest(webView, webResourceRequest) : ac;
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }
}
