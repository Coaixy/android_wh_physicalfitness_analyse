package com.byazt.yrd;

import android.annotation.TargetApi;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import com.byazt.cvx.v;

@com.byazt.od.st(st = {0, 1, 156, 2105})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class AppPrivacyPolicyActivity extends Activity {
    public String eb;
    public WebView ix;
    public long k;
    public long l;
    public ImageView st;

    @com.byazt.od.st(st = {0, 1, 156, 704})
    /* renamed from: com.byazt.yrd.AppPrivacyPolicyActivity$1, reason: invalid class name */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            mi.st("lp_app_privacy_click_close", AppPrivacyPolicyActivity.this.k);
            AppPrivacyPolicyActivity.this.finish();
        }
    }

    @com.byazt.od.st(st = {0, 1, 156, 703})
    /* renamed from: com.byazt.yrd.AppPrivacyPolicyActivity$2, reason: invalid class name */
    public class AnonymousClass2 extends WebViewClient {
        public AnonymousClass2() {
        }

        private boolean st(Uri uri) {
            String scheme = uri.getScheme();
            return ("http".equals(scheme) || "https".equals(scheme)) ? false : true;
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (renderProcessGoneDetail.didCrash()) {
                v.st("The WebView rendering process crashed!");
                if (webView != null) {
                    ((ViewGroup) webView.getParent()).removeView(webView);
                    webView.destroy();
                }
                return true;
            }
            v.st("System killed the WebView rendering process to reclaim memory. Recreating...");
            if (webView != null) {
                ((ViewGroup) webView.getParent()).removeView(webView);
                webView.destroy();
            }
            return true;
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return st(webResourceRequest.getUrl());
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return st(Uri.parse(str));
        }
    }

    private native void ix();

    public static native void st(Activity activity, long j);

    private native void st(WebView webView);

    private native boolean st();

    @Override // android.app.Activity
    public native void onBackPressed();

    @Override // android.app.Activity
    public native void onCreate(Bundle bundle);
}
