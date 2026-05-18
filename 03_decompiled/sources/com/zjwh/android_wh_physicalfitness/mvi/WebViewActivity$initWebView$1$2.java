package com.zjwh.android_wh_physicalfitness.mvi;

import android.net.Uri;
import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityWebviewBinding;
import com.zjwh.android_wh_physicalfitness.view.WebView.VideoEnabledWebChromeClient;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeWebView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000K\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J,\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J*\u0010\u0018\u001a\u00020\u00032\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005¨\u0006\u001c"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/WebViewActivity$initWebView$1$2", "Lcom/zjwh/android_wh_physicalfitness/view/WebView/VideoEnabledWebChromeClient;", "onGeolocationPermissionsShowPrompt", "", "origin", "", br.f.L, "Landroid/webkit/GeolocationPermissions$Callback;", "onProgressChanged", "view", "Landroid/webkit/WebView;", "newProgress", "", "onReceivedTitle", "titleName", "onShowFileChooser", "", "webView", "filePathCxallback", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "fileChooserParams", "Landroid/webkit/WebChromeClient$FileChooserParams;", "openFileChooser", "valueCallback", "acceptType", "capture", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWebViewActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/WebViewActivity$initWebView$1$2\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1055:1\n296#2:1056\n*S KotlinDebug\n*F\n+ 1 WebViewActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/WebViewActivity$initWebView$1$2\n*L\n288#1:1056\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class WebViewActivity$initWebView$1$2 extends VideoEnabledWebChromeClient {
    final /* synthetic */ ActivityWebviewBinding $this_with;
    final /* synthetic */ WebViewActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewActivity$initWebView$1$2(ActivityWebviewBinding activityWebviewBinding, WebViewActivity webViewActivity, LinearLayout linearLayout, RelativeLayout relativeLayout, BridgeWebView bridgeWebView) {
        super(linearLayout, relativeLayout, null, bridgeWebView);
        this.$this_with = activityWebviewBinding;
        this.this$0 = webViewActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.WebView.BaseWebChromeClient, android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(@NotNull String origin, @NotNull GeolocationPermissions.Callback callback) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.this$0.mGeoOrigin = origin;
        this.this$0.mGeoCallback = callback;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(@NotNull WebView view, int newProgress) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (newProgress == 100) {
            this.$this_with.webProgress.setVisibility(8);
        } else {
            ProgressBar webProgress = this.$this_with.webProgress;
            Intrinsics.checkNotNullExpressionValue(webProgress, "webProgress");
            if (webProgress.getVisibility() == 8) {
                this.$this_with.webProgress.setVisibility(0);
            }
            this.$this_with.webProgress.setProgress(newProgress);
        }
        super.onProgressChanged(view, newProgress);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(@NotNull WebView view, @NotNull String titleName) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(titleName, "titleName");
        super.onReceivedTitle(view, titleName);
        if (titleName.length() <= 0 || StringsKt.contains$default((CharSequence) titleName, (CharSequence) "http", false, 2, (Object) null)) {
            return;
        }
        this.this$0.setTitle(titleName);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(@NotNull WebView webView, @NotNull ValueCallback<Uri[]> filePathCxallback, @NotNull WebChromeClient.FileChooserParams fileChooserParams) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(filePathCxallback, "filePathCxallback");
        Intrinsics.checkNotNullParameter(fileChooserParams, "fileChooserParams");
        this.this$0.mType = 4;
        this.this$0.mFlePathCallback = filePathCxallback;
        return true;
    }

    public final void openFileChooser(@NotNull ValueCallback<Uri> valueCallback, @Nullable String acceptType, @Nullable String capture) {
        Intrinsics.checkNotNullParameter(valueCallback, "valueCallback");
        this.this$0.mType = 4;
        this.this$0.mValueCallback = valueCallback;
    }
}
