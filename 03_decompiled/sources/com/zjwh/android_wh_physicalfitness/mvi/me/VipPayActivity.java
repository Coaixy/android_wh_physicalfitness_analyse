package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.webkit.GeolocationPermissions;
import android.webkit.WebView;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BasePayActivity;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityVipWebviewBinding;
import com.zjwh.android_wh_physicalfitness.othe.JPushCmdUtils;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeUtil;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeWebView;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeWebViewClient;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.CallBackFunction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\u0004\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002/0B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017J\b\u0010\u0019\u001a\u00020\u0011H\u0002J\u0012\u0010\u001a\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0014J\u0010\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020\u0011H\u0016J\b\u0010\"\u001a\u00020\u0011H\u0014J\b\u0010#\u001a\u00020\u0011H\u0014J\b\u0010$\u001a\u00020\u0011H\u0014J\u0010\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u001cH\u0014J\u0018\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u0017H\u0016J\b\u0010*\u001a\u00020\u0011H\u0002J\u001d\u0010+\u001a\u0004\u0018\u00010\t2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0-H\u0002¢\u0006\u0002\u0010.R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/VipPayActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePayActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityVipWebviewBinding;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePayActivity$PayDoneStatusListener;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "()V", "mGeoCallback", "Landroid/webkit/GeolocationPermissions$Callback;", "mGeoOrigin", "", "mHandleUnKnownPay", "", "mOrderNo", "mPayCallBack", "Lcom/zjwh/android_wh_physicalfitness/view/jsbridge/CallBackFunction;", "mWebUrl", "checkNetState", "", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "getVipPay", "totalAmount", "type", "", "goodId", "handleUnknown", "initExtra", "bundle", "Landroid/os/Bundle;", "initView", "initWebView", "webView", "Lcom/zjwh/android_wh_physicalfitness/view/jsbridge/BridgeWebView;", "onBackPressed", "onDestroy", "onPause", "onResume", "onSaveInstanceState", "outState", "payDoneStatusReturn", "payType", "payDoneStatus", "registerHandler", "userInfo", "keys", "", "([Ljava/lang/String;)Ljava/lang/String;", "Companion", "InsideWebViewClient", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVipPayActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VipPayActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/VipPayActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,385:1\n1#2:386\n256#3,2:387\n37#4,2:389\n*S KotlinDebug\n*F\n+ 1 VipPayActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/VipPayActivity\n*L\n198#1:387,2\n222#1:389,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VipPayActivity extends BasePayActivity<ActivityVipWebviewBinding> implements BasePayActivity.PayDoneStatusListener, StatusAction {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EXTRA_URL = "contenturl";

    @Nullable
    private GeolocationPermissions.Callback mGeoCallback;

    @Nullable
    private String mGeoOrigin;
    private boolean mHandleUnKnownPay;

    @Nullable
    private String mOrderNo;

    @Nullable
    private CallBackFunction mPayCallBack;

    @NotNull
    private String mWebUrl = "";

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/VipPayActivity$Companion;", "", "()V", "EXTRA_URL", "", "start", "", "activity", "Landroid/app/Activity;", "webUrl", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity, @Nullable String webUrl);

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\"\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/VipPayActivity$InsideWebViewClient;", "Lcom/zjwh/android_wh_physicalfitness/view/jsbridge/BridgeWebViewClient;", "webView", "Lcom/zjwh/android_wh_physicalfitness/view/jsbridge/BridgeWebView;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/me/VipPayActivity;Lcom/zjwh/android_wh_physicalfitness/view/jsbridge/BridgeWebView;)V", "onPageFinished", "", "view", "Landroid/webkit/WebView;", "url", "", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "shouldOverrideUrlLoading", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class InsideWebViewClient extends BridgeWebViewClient {
        public InsideWebViewClient(@Nullable BridgeWebView bridgeWebView) {
            super(bridgeWebView);
        }

        @Override // com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeWebViewClient, android.webkit.WebViewClient
        public void onPageFinished(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            super.onPageFinished(view, url);
            String title = view.getTitle();
            Intrinsics.checkNotNull(title);
            if (title.length() <= 0 || StringsKt.contains$default((CharSequence) title, (CharSequence) "http", false, 2, (Object) null)) {
                return;
            }
            VipPayActivity.access$getBinding(VipPayActivity.this).titleBar.setTitle(title);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(@NotNull WebView view, @NotNull String url, @Nullable Bitmap favicon) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            super.onPageStarted(view, url, favicon);
            VipPayActivity.access$getBinding(VipPayActivity.this).titleBar.setTitle(R.string.p2refresh_doing_end_refresh);
        }

        @Override // com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeWebViewClient, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            super.shouldOverrideUrlLoading(view, url);
            if (StringsKt.startsWith$default(url, BridgeUtil.YY_OVERRIDE_SCHEMA, false, 2, (Object) null)) {
                return true;
            }
            if (StringsKt.startsWith$default(url, "http", false, 2, (Object) null)) {
                return super.shouldOverrideUrlLoading(view, url);
            }
            Context context = view.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            JPushCmdUtils.webShortLinkJump((Activity) context, url);
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ActivityVipWebviewBinding access$getBinding(VipPayActivity vipPayActivity) {
        return (ActivityVipWebviewBinding) vipPayActivity.getBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void checkNetState();

    private final native void handleUnknown();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void handleUnknown$lambda$9(VipPayActivity vipPayActivity);

    private final native void initExtra(Bundle bundle);

    private final native void initWebView(BridgeWebView webView);

    private final native void registerHandler();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$8$lambda$2(VipPayActivity vipPayActivity, ActivityVipWebviewBinding activityVipWebviewBinding, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$8$lambda$3(String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$8$lambda$4(VipPayActivity vipPayActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$8$lambda$5(VipPayActivity vipPayActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$8$lambda$6(VipPayActivity vipPayActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$8$lambda$7(String str, CallBackFunction callBackFunction);

    private final native String userInfo(String[] keys);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public native StatusLayout getStatusLayout();

    public final native void getVipPay(@NotNull String totalAmount, int type, int goodId);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseShareActivity, com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public native void onBackPressed();

    @Override // com.zjwh.android_wh_physicalfitness.common.BasePayActivity, com.zjwh.android_wh_physicalfitness.common.BaseShareActivity, com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onPause();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onResume();

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public native void onSaveInstanceState(@NotNull Bundle outState);

    @Override // com.zjwh.android_wh_physicalfitness.common.BasePayActivity.PayDoneStatusListener
    public native void payDoneStatusReturn(int payType, int payDoneStatus);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showComplete();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showEmptyLayout();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showEmptyLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showError(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showError(@Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLayout(@DrawableRes int i, @StringRes int i2, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLoading(@RawRes int i);
}
