package com.yfanads.android.adx.webview.view;

import android.content.Context;
import android.webkit.WebView;
import com.yfanads.android.adx.webview.lifecycle.a;
import com.yfanads.android.adx.webview.lifecycle.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class AdxWebView extends WebView {

    /* renamed from: a, reason: collision with root package name */
    public a f12517a;
    public com.yfanads.android.adx.webview.settings.a b;

    public AdxWebView(Context context) {
        super(context);
        a();
    }

    public final void a() {
        com.yfanads.android.adx.webview.settings.a aVar = new com.yfanads.android.adx.webview.settings.a();
        this.b = aVar;
        aVar.a(this);
        this.f12517a = new a(this);
    }

    public b getWebLifeCycle() {
        return this.f12517a;
    }

    @Override // android.webkit.WebView
    public final void onPause() {
        this.f12517a.a();
    }

    @Override // android.webkit.WebView
    public final void onResume() {
        this.f12517a.b();
    }
}
