package com.byazt.qd;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.byazt.hv.jf;
import com.byazt.nf.mi;
import com.byazt.qc.SSWebView;
import com.byazt.qz.eb;

@com.byazt.od.st(st = {0, 1, 897, 2262})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class EcBackUpWebView extends SSWebView {
    public EcBackUpWebView(Context context) {
        super(context);
        mi.st(new Runnable() { // from class: com.byazt.qd.EcBackUpWebView.1
            @Override // java.lang.Runnable
            public void run() {
                EcBackUpWebView.this.re();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        setWebViewClient(new WebViewClient() { // from class: com.byazt.qd.EcBackUpWebView.2
            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                if (renderProcessGoneDetail.didCrash()) {
                    if (webView != null) {
                        ViewGroup viewGroup = (ViewGroup) webView.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(webView);
                        }
                        webView.destroy();
                        eb.st().ix();
                    }
                    return true;
                }
                if (webView != null) {
                    ViewGroup viewGroup2 = (ViewGroup) webView.getParent();
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(webView);
                    }
                    webView.destroy();
                    eb.st().ix();
                }
                return true;
            }
        });
        setWebChromeClient(new WebChromeClient());
        com.byazt.kl.ix io2 = jf.ix().io();
        if (io2 != null) {
            String k = io2.k();
            if (!TextUtils.isEmpty(k)) {
                loadUrl(k);
                return;
            }
        }
        loadUrl("https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/pattern-aggregation/pattern-aggregation-eCommerce-abtest/shoppingMall-defaultPage/index.html");
    }

    @Override // com.byazt.qc.SSWebView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        super.destroy();
    }
}
