package com.yfanads.android.adx.webview.client;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.tianmu.http.constant.HttpConstant;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class c extends WebViewClient {
    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String uri = webResourceRequest.getUrl().toString();
        if (TextUtils.isEmpty(uri)) {
            com.yfanads.android.adx.utils.a.b("shouldOverrideUrlLoading url is empty, return.");
            return false;
        }
        if (uri.startsWith("http://") || uri.startsWith(HttpConstant.HTTPS)) {
            webView.loadUrl(uri);
            return false;
        }
        try {
            Context context = webView.getContext();
            Intent parseUri = Intent.parseUri(uri, 0);
            if (parseUri.resolveActivity(context.getPackageManager()) == null) {
                return true;
            }
            parseUri.setFlags(268435456);
            context.startActivity(parseUri);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            com.yfanads.android.adx.utils.a.b("shouldOverrideUrlLoading startActivity error.");
            return true;
        }
    }
}
