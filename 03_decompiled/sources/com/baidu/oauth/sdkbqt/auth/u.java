package com.baidu.oauth.sdkbqt.auth;

import android.app.AlertDialog;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ProgressBar;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class u extends WebChromeClient {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f3690a;

    public u(i iVar) {
        this.f3690a = iVar;
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i, String str2) {
        com.baidu.oauth.sdkbqt.a.d.a(str + " -- From line " + i + " of " + str2, new Object[0]);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        AlertDialog.Builder positiveButton = new AlertDialog.Builder(this.f3690a.getContext()).setTitle("JavaScript Message").setMessage(str2).setPositiveButton(com.igexin.push.core.b.B, new v(this, jsResult));
        positiveButton.setCancelable(false);
        positiveButton.create();
        positiveButton.show();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        this.f3690a.post(new w(this, str2, jsPromptResult, new String[]{""}));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        ProgressBar progressBar;
        ProgressBar progressBar2;
        ProgressBar progressBar3;
        ProgressBar progressBar4;
        ProgressBar progressBar5;
        progressBar = this.f3690a.l;
        if (progressBar != null) {
            if (i == 100) {
                progressBar5 = this.f3690a.l;
                progressBar5.setVisibility(8);
            } else {
                progressBar2 = this.f3690a.l;
                if (progressBar2.getVisibility() == 8) {
                    progressBar4 = this.f3690a.l;
                    progressBar4.setVisibility(0);
                }
                progressBar3 = this.f3690a.l;
                progressBar3.setProgress(i);
            }
        }
        super.onProgressChanged(webView, i);
    }
}
