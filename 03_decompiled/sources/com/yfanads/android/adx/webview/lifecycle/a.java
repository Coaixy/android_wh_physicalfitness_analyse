package com.yfanads.android.adx.webview.lifecycle;

import com.yfanads.android.adx.webview.view.AdxWebView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public final AdxWebView f12515a;

    public a(AdxWebView adxWebView) {
        this.f12515a = adxWebView;
    }

    public final void a() {
        AdxWebView adxWebView = this.f12515a;
        if (adxWebView != null) {
            adxWebView.getSettings().setJavaScriptEnabled(false);
            this.f12515a.onPause();
            this.f12515a.pauseTimers();
        }
    }

    public final void b() {
        AdxWebView adxWebView = this.f12515a;
        if (adxWebView != null) {
            com.yfanads.android.adx.webview.settings.a aVar = adxWebView.b;
            boolean z = aVar.b;
            aVar.b = z;
            aVar.f12516a.setJavaScriptEnabled(z);
            this.f12515a.onResume();
            this.f12515a.resumeTimers();
        }
    }
}
