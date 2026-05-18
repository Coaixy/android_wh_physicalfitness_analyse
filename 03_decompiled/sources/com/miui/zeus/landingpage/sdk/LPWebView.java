package com.miui.zeus.landingpage.sdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.landingpage.sdk.activity.WebViewActivity;
import com.miui.zeus.landingpage.sdk.js.LPJsCallee;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.o8;
import com.miui.zeus.mimo.sdk.p8;
import ijiami_1011.s.s.s;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class LPWebView extends WebView {
    private boolean isYMLandingPage;
    private Context mContext;
    private LPJsCallee mLPJsCallee;
    private OnWebPageFinishedListener mOnWebPageFinishedListener;
    private boolean mPreloadWithWebView;
    private boolean mShowClose;
    private boolean mShowTitle;
    private static final String TAG = s.d(new byte[]{125, 53, 110, 1, 85, 110, 8, 0, 69}, "1e9d78");
    private static final String DEFAULT_BROWSER_MAIN_CLASS_NAME = s.d(new byte[]{91, 93, 88, Ascii.ETB, 3, 11, 5, Ascii.ETB, 93, 89, 83, 72, 90, SignedBytes.MAX_POWER_OF_TWO, 90, 78, 17, 0, 19, 75, 112, 66, 88, 17, 75, 87, 71, 120, 1, 17, 8, 19, 91, 68, 78}, "8259be");

    public interface OnWebPageFinishedListener {
        void onReceivedTitle(WebView webView, String str);

        void onWebPageError(WebView webView, String str);

        void onWebPageFinished(WebView webView, String str);

        boolean shouldOverrideUrlLoading(WebView webView, String str);
    }

    public LPWebView(Context context) {
        this(context, null);
    }

    private void addJavascriptInterfaceOnMainThread(final String str) {
        if (this.mPreloadWithWebView) {
            return;
        }
        o8.d(new Runnable() { // from class: com.miui.zeus.landingpage.sdk.LPWebView.4
            @Override // java.lang.Runnable
            public void run() {
                if (LPWebView.this.mLPJsCallee == null || !com.miui.zeus.mimo.sdk.b.b(str)) {
                    return;
                }
                m.a(s.d(new byte[]{117, 102, 102, 85, 0, 99, 8, 0, 69}, "9610b5"), s.d(new byte[]{7, 2, 1, 114, 83, 78, 0, Ascii.SYN, 81, 66, 94, Ascii.SYN, Ascii.DC2, 47, 11, 76, 87, 74, 7, 4, 81, 85, 120, 8, 43, 7, 12, 86, 102, 80, 19, 0, 83, 84}, "ffe828"));
                LPWebView lPWebView = LPWebView.this;
                lPWebView.addJavascriptInterface(lPWebView.mLPJsCallee, s.d(new byte[]{88, 11, 17, 89}, "5bd098"));
            }
        });
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void configWebView(WebView webView) {
        WebSettings settings = webView.getSettings();
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setJavaScriptEnabled(true);
        settings.setDatabasePath(this.mContext.getCacheDir().getAbsolutePath());
        settings.setDatabaseEnabled(true);
        settings.setDefaultTextEncodingName(s.d(new byte[]{96, 103, 117, 26, 94}, "5337f6"));
        settings.setBlockNetworkImage(false);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccess(false);
        settings.setTextZoom(100);
        webView.resumeTimers();
        if (p8.d) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        settings.setMixedContentMode(1);
        webView.setWebViewClient(new WebViewClient() { // from class: com.miui.zeus.landingpage.sdk.LPWebView.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                super.onPageFinished(webView2, str);
                if (LPWebView.this.mOnWebPageFinishedListener != null) {
                    LPWebView.this.mOnWebPageFinishedListener.onWebPageFinished(webView2, str);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView2, int i, String str, String str2) {
                super.onReceivedError(webView2, i, str, str2);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView2, webResourceRequest, webResourceResponse);
                try {
                    LPWebView.this.onWebPageError(webView2, String.format(s.d(new byte[]{86, 8, 52, 85, 84, 92, 8, 19, 87, 84, Byte.MAX_VALUE, Ascii.DC2, 77, Ascii.SYN, 35, 66, 69, 86, 19, 69, 84, 81, 94, 10, 80, 8, 1, 101, 69, 85, 65, 95, Ascii.DC2, Ascii.NAK, 68, 74, Ascii.EM, 3, Ascii.DC4, 66, 88, 75, 34, 10, 86, 85, Ascii.ETB, 92, Ascii.EM, 67, Ascii.NAK, Ascii.FS, Ascii.ETB, Ascii.EM, 4, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, 95, 69, 43, 92, Ascii.NAK, Ascii.NAK, 81, 80, 92, 65, 95, Ascii.DC2, Ascii.NAK, 68}, "9ff079"), webResourceRequest.getUrl().toString(), Integer.valueOf(webResourceResponse.getStatusCode()), webResourceResponse.getReasonPhrase()));
                } catch (Exception unused) {
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView2, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.onReceivedSslError(webView2, sslErrorHandler, sslError);
                LPWebView.this.onWebPageError(webView2, String.format(s.d(new byte[]{13, 11, 51, 87, 80, 7, 8, 19, 87, 84, 100, Ascii.NAK, 14, 32, 19, SignedBytes.MAX_POWER_OF_TWO, 92, 16, 65, 95, Ascii.DC2, 16, 82, Ascii.DC4, 16, 10, 19, Byte.MAX_VALUE, 86, 17, Ascii.DC2, 4, 85, 85, Ascii.ETB, 92, 66, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC2}, "bea23b"), sslError.toString()));
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView2, WebResourceRequest webResourceRequest) {
                return LPWebView.this.isYMLandingPage ? e.b(LPWebView.this.mContext, webResourceRequest.getUrl()) : super.shouldInterceptRequest(webView2, webResourceRequest);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                m.a(s.d(new byte[]{124, 51, 54, 83, 82, 50, 8, 0, 69}, "0ca60d"), s.d(new byte[]{68, 92, 92, 68, 95, 87, 46, 19, 87, 66, 69, 15, 83, 81, 102, 67, 95, Byte.MAX_VALUE, 14, 4, 86, 89, 89, 1, Ascii.ETB, 14, 19, 68, 65, 95, 65}, "743133") + str);
                if (!str.startsWith(s.d(new byte[]{80, 17, Ascii.ETB, 68, 11, Ascii.GS, 78}, "8ec412")) && !str.startsWith(s.d(new byte[]{11, 68, 17, 69, 65, 11, 78, 74}, "c0e521"))) {
                    if (LPWebView.this.mOnWebPageFinishedListener != null) {
                        return LPWebView.this.mOnWebPageFinishedListener.shouldOverrideUrlLoading(webView2, str);
                    }
                    return true;
                }
                if (!LPWebView.this.isYMLandingPage || com.miui.zeus.mimo.sdk.b.b(str)) {
                    return false;
                }
                Intent intent = new Intent(LPWebView.this.mContext, (Class<?>) WebViewActivity.class);
                intent.putExtra(s.d(new byte[]{88, 81, 77, 60, 71, 94, 14, Ascii.DC2, 109, 68, 88, Ascii.SYN, 108, 86, 85, 17}, "344c46"), LPWebView.this.mShowTitle);
                intent.putExtra(s.d(new byte[]{10, 4, 65, 58, 74, 91, 14, Ascii.DC2, 109, 83, 91, 9, Ascii.DC2, 4, 103, 7, 76, 71, Ascii.NAK, 10, 92}, "aa8e93"), LPWebView.this.mShowClose);
                intent.putExtra(s.d(new byte[]{91, 86, Ascii.FS, 108, 17, 17, 13}, "03e3dc"), str);
                intent.setFlags(268435456);
                LPWebView.this.mContext.startActivity(intent);
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView2, webResourceRequest, webResourceError);
                if (webResourceRequest.isForMainFrame()) {
                    LPWebView.this.onWebPageError(webView2, String.format(s.d(new byte[]{90, 90, 54, 83, 84, 83, 8, 19, 87, 84, 114, Ascii.DC4, 71, 91, Ascii.SYN, Ascii.SYN, 81, 87, 8, 9, 91, 94, 80, 51, 71, 88, 68, 12, Ascii.ETB, 19, Ascii.DC2, 73, Ascii.DC2, 85, 69, Ascii.DC4, 90, 70, 39, 89, 83, 83, 65, 95, Ascii.DC2, Ascii.NAK, 68, 74, Ascii.NAK, Ascii.DC4, 68, 83, 69, 68, 14, Ascii.ETB, Byte.MAX_VALUE, 85, 68, Ascii.NAK, 84, 83, 1, Ascii.SYN, 13, Ascii.SYN, 68, Ascii.SYN}, "54d676"), webResourceRequest.getUrl().toString(), Integer.valueOf(webResourceError.getErrorCode()), webResourceError.getDescription().toString()));
                }
            }
        });
        webView.setWebChromeClient(new WebChromeClient() { // from class: com.miui.zeus.landingpage.sdk.LPWebView.2
            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView2, String str) {
                super.onReceivedTitle(webView2, str);
                if (LPWebView.this.mOnWebPageFinishedListener != null) {
                    LPWebView.this.mOnWebPageFinishedListener.onReceivedTitle(webView2, str);
                }
            }
        });
        webView.setDownloadListener(new android.webkit.DownloadListener() { // from class: com.miui.zeus.landingpage.sdk.LPWebView.3
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                try {
                    LPWebView lPWebView = LPWebView.this;
                    ActivityInfo defaultBrowserInfo = lPWebView.getDefaultBrowserInfo(lPWebView.mContext);
                    Intent parseUri = Intent.parseUri(str, 0);
                    parseUri.setClassName(defaultBrowserInfo != null ? defaultBrowserInfo.packageName : s.d(new byte[]{90, 86, 84, Ascii.ESC, 89, 12, 5, Ascii.ETB, 93, 89, 83, 72, 91, 75, 86, 66, 75, 7, 19}, "99958b"), defaultBrowserInfo != null ? defaultBrowserInfo.name : s.d(new byte[]{5, 10, 92, Ascii.ESC, 7, 89, 5, Ascii.ETB, 93, 89, 83, 72, 4, Ascii.ETB, 94, 66, Ascii.NAK, 82, 19, 75, 112, 66, 88, 17, Ascii.NAK, 0, 67, 116, 5, 67, 8, 19, 91, 68, 78}, "fe15f7"));
                    parseUri.addFlags(268435456);
                    LPWebView.this.mContext.startActivity(parseUri);
                } catch (Exception e) {
                    m.b(s.d(new byte[]{40, 51, 99, 86, 91, 103, 8, 0, 69}, "dc4391"), s.d(new byte[]{11, 12, 113, 13, 66, 87, 13, 10, 83, 84, 100, Ascii.DC2, 5, 16, 65, 66, 80, Ascii.EM, 91, 69}, "db5b59"), e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ActivityInfo getDefaultBrowserInfo(Context context) {
        ActivityInfo activityInfo;
        try {
            Intent intent = new Intent(s.d(new byte[]{89, 86, 85, Ascii.DC4, 91, 12, 5, 75, 91, 94, 67, 3, 86, 76, Ascii.US, 7, 87, 17, 8, 10, 92, Ascii.RS, 97, 47, 125, 111}, "881f4e"));
            intent.addCategory(s.d(new byte[]{81, 90, 7, 71, 9, 12, 5, 75, 91, 94, 67, 3, 94, SignedBytes.MAX_POWER_OF_TWO, 77, 86, 7, 17, 4, 2, 93, 66, 78, 72, 116, 113, 37, 116, 51, 41, 53}, "04c5fe"));
            intent.addCategory(s.d(new byte[]{82, 94, 93, 67, 93, 90, 5, 75, 91, 94, 67, 3, 93, 68, Ascii.ETB, 82, 83, 71, 4, 2, 93, 66, 78, 72, 114, 96, 105, 110, 112, 97, 46, 50, 97, 117, 101}, "309123"));
            intent.setDataAndType(Uri.parse(s.d(new byte[]{81, 71, 71, 66, 2, Ascii.CAN, 78}, "933287")), null);
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
            if (!queryIntentActivities.isEmpty() && (activityInfo = queryIntentActivities.get(0).activityInfo) != null && !TextUtils.isEmpty(activityInfo.packageName) && !TextUtils.isEmpty(activityInfo.name)) {
                m.a(TAG, s.d(new byte[]{82, 70, 91, 67, Ascii.SYN, 93, 19, 69, 91, 67, Ascii.ETB}, "0444e8") + activityInfo.packageName + s.d(new byte[]{Ascii.CAN, 69}, "4ee18e") + activityInfo.name);
                return activityInfo;
            }
        } catch (Exception e) {
            m.b(TAG, s.d(new byte[]{6, 93, Ascii.SYN, 119, 93, 81, 0, 16, 94, 68, 117, Ascii.DC4, 14, 79, 17, 86, 74, 126, 15, 3, 93, 16, 82, 70, 91, Ascii.CAN}, "a8b387"), e);
        }
        return null;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void init(Context context) {
        m.a(TAG, s.d(new byte[]{90, 90, 13, Ascii.ETB}, "34dc74"));
        this.mLPJsCallee = getLPJsCallee(context);
        this.mContext = context;
        configWebView(this);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        loadUrl(s.d(new byte[]{7, 84, 93, 68, 16, 10, 3, 9, 83, 94, 92}, "f621d0"));
        removeJavascriptInterface(s.d(new byte[]{85, 94, Ascii.SYN, 88}, "87c17a"));
        removeJavascriptInterface(s.d(new byte[]{46, 98, 122, 15, 67, 4, 19, 3, 83, 83, 82}, "d13a7a"));
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        stopLoading();
        clearFormData();
        clearMatches();
        clearSslPreferences();
        clearDisappearingChildren();
        clearHistory();
        clearAnimation();
        removeAllViews();
        LPJsCallee lPJsCallee = this.mLPJsCallee;
        if (lPJsCallee != null) {
            lPJsCallee.onDestroy();
            this.mLPJsCallee = null;
        }
        super.destroy();
    }

    public LPJsCallee getLPJsCallee(Context context) {
        return new LPJsCallee(context, this);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        m.a(TAG, s.d(new byte[]{93, 86, 89, 7, 54, 67, 13, 69, 71, 66, 91, 91}, "198cc1") + str);
        boolean b = com.miui.zeus.mimo.sdk.b.b(str);
        this.isYMLandingPage = b;
        if (b) {
            addJavascriptInterfaceOnMainThread(str);
        }
        super.loadUrl(str);
    }

    public void onWebPageError(WebView webView, String str) {
        OnWebPageFinishedListener onWebPageFinishedListener = this.mOnWebPageFinishedListener;
        if (onWebPageFinishedListener != null) {
            onWebPageFinishedListener.onWebPageError(webView, str);
        }
    }

    public void setAppLaunchProxy(LPJsCallee.AppLaunchProxy appLaunchProxy) {
        LPJsCallee lPJsCallee = this.mLPJsCallee;
        if (lPJsCallee != null) {
            lPJsCallee.setAppLaunchProxy(appLaunchProxy);
        }
    }

    public void setOnWebPageFinishedListener(OnWebPageFinishedListener onWebPageFinishedListener) {
        this.mOnWebPageFinishedListener = onWebPageFinishedListener;
    }

    public void setPreloadWithWebView(boolean z) {
        this.mPreloadWithWebView = z;
    }

    public void setShowTitle(boolean z, boolean z2) {
        this.mShowTitle = z;
        this.mShowClose = z2;
    }

    public LPWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isYMLandingPage = false;
        init(context);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        m.a(TAG, s.d(new byte[]{14, 9, 5, 1, 97, 16, 13, 84, Ascii.DC2, 69, 69, 10, 95}, "bfde4b") + str);
        boolean b = com.miui.zeus.mimo.sdk.b.b(str);
        this.isYMLandingPage = b;
        if (b) {
            addJavascriptInterfaceOnMainThread(str);
        }
        super.loadUrl(str, map);
    }

    public LPWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isYMLandingPage = false;
        init(context);
    }
}
