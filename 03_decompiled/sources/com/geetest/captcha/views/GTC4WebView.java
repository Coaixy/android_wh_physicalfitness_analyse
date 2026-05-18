package com.geetest.captcha.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.geetest.captcha.a0;
import com.geetest.captcha.h;
import com.geetest.captcha.i;
import com.geetest.captcha.utils.LogUtils;
import com.geetest.captcha.views.GTC4WebView;
import com.google.android.material.timepicker.TimeModel;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u0013\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\f"}, d2 = {"Lcom/geetest/captcha/views/GTC4WebView;", "Landroid/webkit/WebView;", "Lcom/geetest/captcha/a0;", "observable", "", "setWebViewObservable", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "a", "b", "captcha_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class GTC4WebView extends WebView {
    public static final /* synthetic */ int f = 0;

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    public b f4257a;

    @NotNull
    public final Handler b;
    public int c;

    @NotNull
    public final c d;

    @NotNull
    public final d e;

    public static final class a extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public final void onProgressChanged(@NotNull WebView view, int i) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onProgressChanged(view, i);
            LogUtils.f4252a.d("GTC4WebView", "onProgressChanged: " + i);
        }

        @Override // android.webkit.WebChromeClient
        public final void onReceivedTitle(@NotNull WebView view, @NotNull String title) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(title, "title");
            super.onReceivedTitle(view, title);
            LogUtils.f4252a.d("onReceivedTitle: " + title);
        }
    }

    public static final class c extends Lambda implements Function0<Unit> {
        public c() {
            super(0);
        }

        public static final void a(GTC4WebView this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            int i = GTC4WebView.f;
            this$0.getClass();
            this$0.stopLoading();
            b bVar = this$0.f4257a;
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            GTC4WebView gTC4WebView = GTC4WebView.this;
            int i = GTC4WebView.f;
            gTC4WebView.getClass();
            final GTC4WebView gTC4WebView2 = GTC4WebView.this;
            gTC4WebView2.b.postDelayed(new Runnable() { // from class: uq
                @Override // java.lang.Runnable
                public final void run() {
                    GTC4WebView.c.a(GTC4WebView.this);
                }
            }, GTC4WebView.this.c);
        }
    }

    public static final class d extends Lambda implements Function0<Unit> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            GTC4WebView.this.b.removeCallbacksAndMessages(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GTC4WebView(@Nullable Context context) {
        super(context);
        Intrinsics.checkNotNull(context);
        this.b = new Handler(Looper.getMainLooper());
        this.c = 10000;
        this.d = new c();
        this.e = new d();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public final void a(@NotNull a0 observable, @NotNull com.geetest.captcha.c dataBean, @NotNull String loadUrl) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        Intrinsics.checkNotNullParameter(dataBean, "dataBean");
        Intrinsics.checkNotNullParameter(loadUrl, "loadUrl");
        WebSettings settings = getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "settings");
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setBlockNetworkImage(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setCacheMode(2);
        settings.setSupportZoom(true);
        settings.setTextZoom(100);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        settings.setGeolocationEnabled(false);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        removeJavascriptInterface("searchBoxJavaBridge_");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        setOverScrollMode(2);
        setScrollContainer(false);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setWebChromeClient(new a());
        this.c = dataBean.j;
        b bVar = new b(loadUrl, dataBean.j, observable, this.d, this.e);
        this.f4257a = bVar;
        setWebViewClient(bVar);
        setBackgroundColor(dataBean.k);
        if (dataBean.c) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        super.onResume();
        resumeTimers();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        LogUtils.f4252a.release("GTC4WebView.onDetachedFromWindow");
        super.onDetachedFromWindow();
        removeJavascriptInterface("JSInterface");
        removeAllViews();
        removeAllViewsInLayout();
        stopLoading();
        this.b.removeCallbacksAndMessages(null);
    }

    @Override // android.webkit.WebView
    public final void onResume() {
        super.onResume();
        resumeTimers();
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LogUtils.f4252a.d("GTC4WebView", "newWidth: " + i + ", newHeight: " + i2 + ", oldWidth: " + i3 + ", oldHeight: " + i4);
    }

    public final void setWebViewObservable(@NotNull a0 observable) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        b bVar = this.f4257a;
        if (bVar != null) {
            Intrinsics.checkNotNullParameter(observable, "observable");
            bVar.c = observable;
        }
    }

    public static final class b extends WebViewClient {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f4258a;
        public final int b;

        @NotNull
        public a0 c;

        @NotNull
        public final Function0<Unit> d;

        @NotNull
        public final Function0<Unit> e;

        public b(@NotNull String loadUrl, int i, @NotNull a0 observable, @NotNull c startTimeout, @NotNull d stopTimeout) {
            Intrinsics.checkNotNullParameter(loadUrl, "loadUrl");
            Intrinsics.checkNotNullParameter(observable, "observable");
            Intrinsics.checkNotNullParameter(startTimeout, "startTimeout");
            Intrinsics.checkNotNullParameter(stopTimeout, "stopTimeout");
            this.f4258a = loadUrl;
            this.b = i;
            this.c = observable;
            this.d = startTimeout;
            this.e = stopTimeout;
        }

        public final void a() {
            LogUtils.f4252a.release("WebViewClient.onTimedOut. Timeout ms: " + this.b + '.');
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.getDefault(), TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(Math.abs(-8))}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
            a0 a0Var = this.c;
            String str = h.WEB_VIEW_HTTP.getType() + format;
            String str2 = i.c;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", this.f4258a);
            jSONObject.put("description", i.c + ", Timeout ms: " + this.b + '.');
            Unit unit = Unit.INSTANCE;
            a0Var.a(str, str2, jSONObject);
        }

        @Override // android.webkit.WebViewClient
        public final void onLoadResource(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            super.onLoadResource(view, url);
            LogUtils.f4252a.release("onLoadResource: " + url);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            super.onPageFinished(view, url);
            LogUtils.f4252a.release("onPageFinished: " + url);
            if (Intrinsics.areEqual(url, this.f4258a)) {
                this.e.invoke();
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(@Nullable WebView webView, @Nullable String str, @Nullable Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            LogUtils.f4252a.release("onPageStarted: " + str);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(@NotNull WebView view, @NotNull WebResourceRequest request, @NotNull WebResourceError error) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(error, "error");
            super.onReceivedError(view, request, error);
            LogUtils.f4252a.release("WebViewClient.onReceivedError: URL: " + request.getUrl() + ", Method: " + request.getMethod() + ", ErrorCode: " + error.getErrorCode() + ", Description: " + ((Object) error.getDescription()));
            if (Intrinsics.areEqual(request.getUrl().toString(), this.f4258a)) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String format = String.format(Locale.getDefault(), TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(Math.abs(error.getErrorCode()))}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
                a0 a0Var = this.c;
                String str = h.WEB_VIEW_HTTP.getType() + format;
                String str2 = i.b;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", request.getUrl());
                jSONObject.put("description", error.getDescription());
                Unit unit = Unit.INSTANCE;
                a0Var.a(str, str2, jSONObject);
            }
            this.e.invoke();
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedHttpError(@NotNull WebView view, @NotNull WebResourceRequest request, @NotNull WebResourceResponse errorResponse) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
            super.onReceivedHttpError(view, request, errorResponse);
            LogUtils.f4252a.release("WebViewClient.onReceivedHttpError: URL: " + request.getUrl() + ", Code: " + errorResponse.getStatusCode() + ", Message: " + errorResponse.getReasonPhrase());
            if (Intrinsics.areEqual(request.getUrl().toString(), this.f4258a)) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String format = String.format(Locale.getDefault(), TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(Math.abs(errorResponse.getStatusCode()))}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
                a0 a0Var = this.c;
                String str = i.b;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", request.getUrl());
                jSONObject.put("description", errorResponse.getReasonPhrase());
                Unit unit = Unit.INSTANCE;
                a0Var.a(format, str, jSONObject);
                this.e.invoke();
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedSslError(@NotNull WebView view, @NotNull SslErrorHandler handler, @NotNull SslError error) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(handler, "handler");
            Intrinsics.checkNotNullParameter(error, "error");
            super.onReceivedSslError(view, handler, error);
            LogUtils.f4252a.release("WebViewClient.onReceivedSslError: URL: " + error.getUrl() + ", ErrorCode: " + error.getPrimaryError() + ", Description: " + error);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(Math.abs(error.getPrimaryError()))}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            a0 a0Var = this.c;
            String str = h.WEB_VIEW_SSL.getType() + format;
            String str2 = i.d;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", error.getUrl());
            jSONObject.put("description", error.toString());
            Unit unit = Unit.INSTANCE;
            a0Var.a(str, str2, jSONObject);
            this.e.invoke();
        }

        @Override // android.webkit.WebViewClient
        @Nullable
        public final WebResourceResponse shouldInterceptRequest(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest) {
            LogUtils logUtils = LogUtils.f4252a;
            StringBuilder sb = new StringBuilder("shouldInterceptRequest(high): ");
            sb.append(webResourceRequest != null ? webResourceRequest.getUrl() : null);
            logUtils.release(sb.toString());
            if (Intrinsics.areEqual(String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null), this.f4258a)) {
                this.d.invoke();
            }
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest) {
            Context context;
            LogUtils logUtils = LogUtils.f4252a;
            StringBuilder sb = new StringBuilder("shouldOverrideUrlLoading(high): ");
            sb.append(webResourceRequest != null ? webResourceRequest.getUrl() : null);
            logUtils.release(sb.toString());
            try {
                Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
                intent.setData(Uri.parse(String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null)));
                if (webView == null || (context = webView.getContext()) == null) {
                    return true;
                }
                context.startActivity(intent);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return true;
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(@NotNull WebView view, int i, @NotNull String description, @NotNull String failingUrl) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
            super.onReceivedError(view, i, description, failingUrl);
            this.e.invoke();
        }
    }
}
