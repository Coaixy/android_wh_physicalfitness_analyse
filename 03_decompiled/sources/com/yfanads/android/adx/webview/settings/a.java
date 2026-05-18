package com.yfanads.android.adx.webview.settings;

import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.igexin.push.g.s;
import com.yfanads.android.adx.service.c;
import com.yfanads.android.libs.utils.DeviceUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class a {
    public static String c;

    /* renamed from: a, reason: collision with root package name */
    public WebSettings f12516a;
    public boolean b;

    public final void a(WebView webView) {
        WebSettings settings = webView.getSettings();
        this.f12516a = settings;
        settings.setJavaScriptEnabled(false);
        this.f12516a.setPluginState(WebSettings.PluginState.OFF);
        this.f12516a.setUseWideViewPort(true);
        this.f12516a.setLoadWithOverviewMode(true);
        this.f12516a.setSupportZoom(false);
        this.f12516a.setBuiltInZoomControls(true);
        this.f12516a.setDisplayZoomControls(true);
        this.f12516a.setCacheMode(1);
        this.f12516a.setAllowFileAccess(false);
        this.f12516a.setJavaScriptCanOpenWindowsAutomatically(false);
        this.f12516a.setLoadsImagesAutomatically(true);
        this.f12516a.setDefaultTextEncodingName(s.b);
        this.f12516a.setBlockNetworkImage(false);
        this.f12516a.setMixedContentMode(0);
        this.f12516a.setDomStorageEnabled(true);
        c.a.f12505a.getClass();
        String ua = TextUtils.isEmpty(DeviceUtils.getUA()) ? c.H : DeviceUtils.getUA();
        c = ua;
        if (TextUtils.isEmpty(ua)) {
            return;
        }
        this.f12516a.setUserAgentString(c);
    }
}
