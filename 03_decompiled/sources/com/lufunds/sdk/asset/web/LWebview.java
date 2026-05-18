package com.lufunds.sdk.asset.web;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class LWebview extends WebView {

    /* renamed from: a, reason: collision with root package name */
    public WebChromeClient f6487a;
    public WebViewClient b;

    static {
        System.loadLibrary("nllvm1748336872893");
    }

    public LWebview(Context context) {
        super(context);
        a(context, getSettings());
    }

    public native void a(Context context, WebSettings webSettings);

    @Override // android.webkit.WebView
    public native void destroy();

    public native WebChromeClient getChromeProxy();

    public native WebViewClient getWebClientProxy();

    public native void setDefaultWebChrome(WebChromeClient webChromeClient);

    public native void setDefaultWebClient(WebViewClient webViewClient);

    public native void setWebChrome(WebChromeClient webChromeClient);

    @Override // android.webkit.WebView
    public native void setWebChromeClient(WebChromeClient webChromeClient);

    public native void setWebClient(WebViewClient webViewClient);

    @Override // android.webkit.WebView
    public native void setWebViewClient(WebViewClient webViewClient);

    public LWebview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, getSettings());
    }

    public LWebview(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context, getSettings());
    }

    public LWebview(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(context, attributeSet, i, z);
        a(context, getSettings());
    }
}
