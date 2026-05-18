package com.lufunds.sdk.asset.page;

import a.a.a.a.e.k;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.lufunds.sdk.asset.impl.AuthorizeEncryptDataInnerCallback;
import com.lufunds.sdk.asset.web.LWebview;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class AssetController extends Activity implements View.OnClickListener {
    public static final String KEY_H5_URL_DATA = "KEY_H5_URL_DATA";
    public ImageView back;
    public ImageView close;
    public boolean isBack = false;
    public LWebview lWebview;
    private k mPhotoPicker;
    public RelativeLayout titleRl;
    public TextView titleView;

    public class a extends WebChromeClient {
        static {
            System.loadLibrary("nllvm1748336872893");
        }

        public a() {
        }

        @Override // android.webkit.WebChromeClient
        public native void onReceivedTitle(WebView webView, String str);
    }

    public class b extends WebViewClient {
        static {
            System.loadLibrary("nllvm1748336872893");
        }

        public b() {
        }

        @Override // android.webkit.WebViewClient
        public native void onPageFinished(WebView webView, String str);

        @Override // android.webkit.WebViewClient
        public native void onPageStarted(WebView webView, String str, Bitmap bitmap);

        @Override // android.webkit.WebViewClient
        public native void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError);

        @Override // android.webkit.WebViewClient
        public native void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse);

        @Override // android.webkit.WebViewClient
        public native void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError);

        @Override // android.webkit.WebViewClient
        public native boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest);
    }

    public class c implements AuthorizeEncryptDataInnerCallback {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f6486a;

        static {
            System.loadLibrary("nllvm1748336872893");
        }

        public c(String str) {
            this.f6486a = str;
        }

        @Override // com.lufunds.sdk.asset.impl.AuthorizeEncryptDataInnerCallback
        public native void onInner(String str);
    }

    static {
        System.loadLibrary("nllvm1748336872893");
    }

    private native void dealTitleView();

    private native void dealWithIntent(Intent intent);

    /* JADX INFO: Access modifiers changed from: private */
    public native String getLoginUrl(String str);

    private native void goBack();

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean handleSchema(Uri uri);

    @Override // android.app.Activity
    public native void onActivityResult(int i, int i2, Intent intent);

    @Override // android.app.Activity
    public native void onBackPressed();

    @Override // android.view.View.OnClickListener
    public native void onClick(View view);

    @Override // android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    public native void onDestroy();

    @Override // android.app.Activity
    public native void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);

    @Override // android.app.Activity, android.view.Window.Callback
    public native void onWindowFocusChanged(boolean z);

    public native void setUserAgent(LWebview lWebview);
}
