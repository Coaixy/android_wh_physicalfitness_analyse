package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.webkit.GeolocationPermissions;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.view.WebView.VideoEnabledWebChromeClient;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeWebView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¨\u0006\u000f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/VipPayActivity$initWebView$1", "Lcom/zjwh/android_wh_physicalfitness/view/WebView/VideoEnabledWebChromeClient;", "onGeolocationPermissionsShowPrompt", "", "origin", "", br.f.L, "Landroid/webkit/GeolocationPermissions$Callback;", "onProgressChanged", "view", "Landroid/webkit/WebView;", "newProgress", "", "onReceivedTitle", "titleName", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VipPayActivity$initWebView$1 extends VideoEnabledWebChromeClient {
    final /* synthetic */ VipPayActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipPayActivity$initWebView$1(BridgeWebView bridgeWebView, VipPayActivity vipPayActivity, LinearLayout linearLayout, RelativeLayout relativeLayout) {
        super(linearLayout, relativeLayout, null, bridgeWebView);
        this.this$0 = vipPayActivity;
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
            VipPayActivity.access$getBinding(this.this$0).webProgress.setVisibility(8);
        } else {
            if (VipPayActivity.access$getBinding(this.this$0).webProgress.getVisibility() == 8) {
                VipPayActivity.access$getBinding(this.this$0).webProgress.setVisibility(0);
            }
            VipPayActivity.access$getBinding(this.this$0).webProgress.setProgress(newProgress);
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
}
