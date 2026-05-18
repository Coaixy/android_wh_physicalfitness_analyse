package com.zjwh.android_wh_physicalfitness.mvi;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import com.hjq.bar.TitleBar;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.umeng.socialize.UMShareAPI;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BasePayActivity;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityWebviewBinding;
import com.zjwh.android_wh_physicalfitness.othe.JPushCmdUtils;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.share.ShareManager;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeUtil;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeWebView;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeWebViewClient;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.CallBackFunction;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002?@B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010%\u001a\u00020&H\u0002J\u0006\u0010'\u001a\u00020&J\b\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020&H\u0002J\b\u0010+\u001a\u00020&H\u0014J\b\u0010,\u001a\u00020&H\u0002J\b\u0010-\u001a\u00020&H\u0017J\b\u0010.\u001a\u00020&H\u0014J\u0012\u0010/\u001a\u00020&2\b\u00100\u001a\u0004\u0018\u000101H\u0016J\b\u00102\u001a\u00020&H\u0014J\b\u00103\u001a\u00020&H\u0014J\u0010\u00104\u001a\u00020&2\u0006\u00105\u001a\u000206H\u0014J\u0018\u00107\u001a\u00020&2\u0006\u00108\u001a\u00020\u00172\u0006\u00109\u001a\u00020\u0017H\u0016J\b\u0010:\u001a\u00020&H\u0002J\b\u0010;\u001a\u00020&H\u0002J\u001b\u0010<\u001a\u00020\u00122\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00120\rH\u0002¢\u0006\u0002\u0010>R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0004\n\u0002\u0010$¨\u0006A"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/WebViewActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePayActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityWebviewBinding;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePayActivity$PayDoneStatusListener;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "()V", WebViewActivity.IS_SHOW_TITLE, "", "mAvgSpeed", "", "mAvgStepFreq", "mFlePathCallback", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "mGeoCallback", "Landroid/webkit/GeolocationPermissions$Callback;", "mGeoOrigin", "", "mImgUrl", "mIsFirstPage", "mIsThirdPartyPage", "mRrId", "", "mSegmentJson", "mShareManager", "Lcom/zjwh/android_wh_physicalfitness/utils/share/ShareManager;", "mSpeedPerTenSec", "mStepsPerTenSec", "mType", "mUncompress", "mValueCallback", "mWebUrl", WebViewActivity.SPORT_TYPE, "startTime", "", "Ljava/lang/Long;", "callBack", "", "checkNetState", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "initExtra", "initView", "initWebView", "onBackPressed", "onDestroy", "onLeftClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "onPause", "onResume", "onSaveInstanceState", "outState", "Landroid/os/Bundle;", "payDoneStatusReturn", "payType", "payDoneStatus", "registerHandler", "showLocationDialog", "userInfo", "keys", "([Ljava/lang/String;)Ljava/lang/String;", "Companion", "InsideWebViewClient", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWebViewActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/WebViewActivity\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1055:1\n37#2,2:1056\n37#2,2:1067\n731#3,9:1058\n*S KotlinDebug\n*F\n+ 1 WebViewActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/WebViewActivity\n*L\n372#1:1056,2\n611#1:1067,2\n611#1:1058,9\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class WebViewActivity extends BasePayActivity<ActivityWebviewBinding> implements BasePayActivity.PayDoneStatusListener, StatusAction {
    public static final int ACTION_SHOW_CAMERA = 2;
    public static final int ACTION_SHOW_GALLERY = 1;
    public static final int ACTION_SHOW_PHOTO_DIALOG = 4;
    public static final int ACTION_SHOW_SHARE = 3;

    @NotNull
    public static final String AVG_SPEED = "avgSpeed";

    @NotNull
    public static final String AVG_STEP_FREQ = "avgstepfreq";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EXTRA_URL = "contenturl";

    @NotNull
    public static final String ISUNCOMPRESS = "isUncompress";

    @NotNull
    public static final String IS_SHOW_TITLE = "isShowTitle";

    @NotNull
    public static final String RUN_THEME_ENTITY = "run_theme_entity";

    @NotNull
    public static final String SEGMENT_JSON = "segmentJson";

    @NotNull
    public static final String SPEED_PER_TEN_SEC = "speedPerTenSec";

    @NotNull
    public static final String SPORT_TYPE = "sportType";

    @NotNull
    public static final String START_TIME = "startTime";

    @NotNull
    public static final String STEPS_PER_TEN_SEC = "stepsPerTenSec";
    private float mAvgSpeed;
    private float mAvgStepFreq;

    @Nullable
    private ValueCallback<Uri[]> mFlePathCallback;

    @Nullable
    private GeolocationPermissions.Callback mGeoCallback;

    @Nullable
    private String mGeoOrigin;

    @Nullable
    private String mImgUrl;

    @Nullable
    private String mSegmentJson;

    @Nullable
    private ShareManager mShareManager;
    private boolean mUncompress;

    @Nullable
    private ValueCallback<Uri> mValueCallback;
    private int sportType;

    @Nullable
    private Long startTime;

    @Nullable
    private String mWebUrl = "";
    private boolean mIsThirdPartyPage = true;
    private boolean mIsFirstPage = true;
    private int mType = -1;
    private int mRrId = -1;

    @Nullable
    private String mStepsPerTenSec = "";

    @Nullable
    private String mSpeedPerTenSec = "";
    private boolean isShowTitle = true;

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\tJ\"\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0019\u001a\u00020\u001aJ \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001b\u001a\u00020\u0004Jm\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\t2\b\u0010 \u001a\u0004\u0018\u00010\t2\b\u0010!\u001a\u0004\u0018\u00010\t2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u001a¢\u0006\u0002\u0010&R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/WebViewActivity$Companion;", "", "()V", "ACTION_SHOW_CAMERA", "", "ACTION_SHOW_GALLERY", "ACTION_SHOW_PHOTO_DIALOG", "ACTION_SHOW_SHARE", "AVG_SPEED", "", "AVG_STEP_FREQ", "EXTRA_URL", "ISUNCOMPRESS", "IS_SHOW_TITLE", "RUN_THEME_ENTITY", "SEGMENT_JSON", "SPEED_PER_TEN_SEC", "SPORT_TYPE", "START_TIME", "STEPS_PER_TEN_SEC", "start", "", "activity", "Landroid/app/Activity;", "webUrl", WebViewActivity.IS_SHOW_TITLE, "", "rrId", "avgStepFreq", "", WebViewActivity.AVG_SPEED, WebViewActivity.STEPS_PER_TEN_SEC, WebViewActivity.SPEED_PER_TEN_SEC, WebViewActivity.SEGMENT_JSON, "startTime", "", WebViewActivity.SPORT_TYPE, WebViewActivity.ISUNCOMPRESS, "(Landroid/app/Activity;Ljava/lang/String;IFFLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;IZ)V", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void start$default(Companion companion, Activity activity, String str, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = true;
            }
            companion.start(activity, str, z);
        }

        public final native void start(@NotNull Activity activity, @Nullable String webUrl);

        public final native void start(@NotNull Activity activity, @Nullable String webUrl, int rrId);

        public final native void start(@NotNull Activity activity, @Nullable String webUrl, int rrId, float avgStepFreq, float avgSpeed, @Nullable String stepsPerTenSec, @Nullable String speedPerTenSec, @Nullable String segmentJson, @Nullable Long startTime, int sportType, boolean isUncompress);

        public final native void start(@NotNull Activity activity, @Nullable String webUrl, boolean isShowTitle);

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\"\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J \u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/WebViewActivity$InsideWebViewClient;", "Lcom/zjwh/android_wh_physicalfitness/view/jsbridge/BridgeWebViewClient;", "webView", "Lcom/zjwh/android_wh_physicalfitness/view/jsbridge/BridgeWebView;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/WebViewActivity;Lcom/zjwh/android_wh_physicalfitness/view/jsbridge/BridgeWebView;)V", "onPageFinished", "", "view", "Landroid/webkit/WebView;", "url", "", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "error", "Landroid/net/http/SslError;", "shouldOverrideUrlLoading", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class InsideWebViewClient extends BridgeWebViewClient {
        public InsideWebViewClient(@Nullable BridgeWebView bridgeWebView) {
            super(bridgeWebView);
        }

        @Override // com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeWebViewClient, android.webkit.WebViewClient
        public void onPageFinished(@NotNull WebView view, @NotNull String url) {
            TextView leftView;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            super.onPageFinished(view, url);
            String title = view.getTitle();
            Intrinsics.checkNotNull(title);
            if (title.length() > 0) {
                if (StringsKt.contains$default((CharSequence) title, (CharSequence) "http", false, 2, (Object) null)) {
                    return;
                }
                WebViewActivity.this.setTitle(title);
                if (!Intrinsics.areEqual(StringsKt.trim((CharSequence) title).toString(), "我的成绩") && !Intrinsics.areEqual(StringsKt.trim((CharSequence) title).toString(), "跑步成绩") && !StringsKt.contains$default((CharSequence) title, (CharSequence) "消费记录", false, 2, (Object) null)) {
                    TitleBar titleBar = WebViewActivity.this.getTitleBar();
                    leftView = titleBar != null ? titleBar.getLeftView() : null;
                    if (leftView == null) {
                        return;
                    }
                    leftView.setText("");
                    return;
                }
                TitleBar titleBar2 = WebViewActivity.this.getTitleBar();
                leftView = titleBar2 != null ? titleBar2.getLeftView() : null;
                if (leftView == null) {
                    return;
                }
                leftView.setText("ID:" + UserManager.getInstance().getUId());
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(@NotNull WebView view, @NotNull String url, @Nullable Bitmap favicon) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            WebViewActivity.this.mIsThirdPartyPage = true;
            if (!StringsKt.startsWith$default(url, "mqqwpa", false, 2, (Object) null)) {
                super.onPageStarted(view, url, favicon);
                WebViewActivity.this.setTitle(R.string.p2refresh_doing_end_refresh);
                return;
            }
            view.stopLoading();
            if (UMShareAPI.get(WebViewActivity.this.getApplicationContext()).isInstall(WebViewActivity.this, SHARE_MEDIA.QQ)) {
                Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(url));
                intent.setPackage(WebViewActivity.this.getPackageName());
                WebViewActivity.this.startActivity(intent);
            } else {
                ToastUtil.show(R.string.umeng_socialize_text_qq_no_install);
            }
            view.goBack();
        }

        @Override // com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeWebViewClient, android.webkit.WebViewClient
        public void onReceivedSslError(@NotNull WebView view, @NotNull SslErrorHandler handler, @NotNull SslError error) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(handler, "handler");
            Intrinsics.checkNotNullParameter(error, "error");
            super.onReceivedSslError(view, handler, error);
        }

        @Override // com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeWebViewClient, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            super.shouldOverrideUrlLoading(view, url);
            Object param = SPUtils.getParam(SpKey.SP_ALLOW_SECRET, Boolean.FALSE);
            Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.Boolean");
            if (!((Boolean) param).booleanValue()) {
                Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(url));
                intent.setPackage(WebViewActivity.this.getPackageName());
                WebViewActivity.this.startActivity(intent);
                return true;
            }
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

    private final native void callBack();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void callBack$lambda$30(WebViewActivity webViewActivity, String str);

    private final native void initExtra();

    private final native void initWebView();

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initWebView$lambda$2$lambda$1(View view) {
        return false;
    }

    private final native void registerHandler();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$11(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$12(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$13(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$14(String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$15(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$16(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$18(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$19(String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$20(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$21(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$22(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$23(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$24(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$25(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$26(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$27(String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$28(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$5(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$6(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$7(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$8(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void registerHandler$lambda$29$lambda$9(WebViewActivity webViewActivity, String str, CallBackFunction callBackFunction);

    private final native void showLocationDialog();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showLocationDialog$lambda$3(WebViewActivity webViewActivity, DialogInterface dialogInterface, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showLocationDialog$lambda$4(WebViewActivity webViewActivity, DialogInterface dialogInterface, int i);

    private final native String userInfo(String[] keys);

    public final native void checkNetState();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @NotNull
    public native StatusLayout getStatusLayout();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseShareActivity, com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public native void onBackPressed();

    @Override // com.zjwh.android_wh_physicalfitness.common.BasePayActivity, com.zjwh.android_wh_physicalfitness.common.BaseShareActivity, com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onLeftClick(@Nullable TitleBar titleBar);

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onPause();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onResume();

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public native void onSaveInstanceState(@NotNull Bundle outState);

    @Override // com.zjwh.android_wh_physicalfitness.common.BasePayActivity.PayDoneStatusListener
    public void payDoneStatusReturn(int payType, int payDoneStatus) {
    }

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
