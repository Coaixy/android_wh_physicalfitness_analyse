package com.yfanads.android.adx.webview.view;

import android.content.Context;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import com.yfanads.android.utils.ScreenUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class WebViewPage extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public AdxWebView f12518a;
    public ProgressBar b;

    public WebViewPage(@NonNull Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        AdxWebView adxWebView = new AdxWebView(context);
        this.f12518a = adxWebView;
        addView(adxWebView);
        this.b = new ProgressBar(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(ScreenUtil.dip2px(context, 100.0f), ScreenUtil.dip2px(context, 100.0f));
        layoutParams.gravity = 17;
        this.b.setLayoutParams(layoutParams);
        addView(this.b);
    }

    public WebView getWebView() {
        return this.f12518a;
    }

    public void setDownloadListener(DownloadListener downloadListener) {
        this.f12518a.setDownloadListener(downloadListener);
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f12518a.setWebChromeClient(webChromeClient);
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        this.f12518a.setWebViewClient(webViewClient);
    }
}
