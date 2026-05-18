package com.baidu.mobads.sdk.internal;

import android.webkit.WebView;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class ai implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ JSONObject f3515a;
    final /* synthetic */ WebView b;
    final /* synthetic */ ae c;

    public ai(ae aeVar, JSONObject jSONObject, WebView webView) {
        this.c = aeVar;
        this.f3515a = jSONObject;
        this.b = webView;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f3515a == null || this.b == null) {
            return;
        }
        this.b.loadUrl("javascript:window.sdkCallback.userInteractCb(\"" + this.f3515a.toString().replace("\"", "\\\"") + "\")");
    }
}
