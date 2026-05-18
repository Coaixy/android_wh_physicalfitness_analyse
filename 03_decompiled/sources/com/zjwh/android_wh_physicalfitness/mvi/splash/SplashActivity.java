package com.zjwh.android_wh_physicalfitness.mvi.splash;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.gyf.immersionbar.ImmersionBar;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.databinding.ActivitySplashBinding;
import com.zjwh.android_wh_physicalfitness.utils.WeakHandler;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0015H\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0014J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0015H\u0014J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\u0012\u0010\u001f\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\b\u0010\"\u001a\u00020\u0015H\u0014J\b\u0010#\u001a\u00020\u0015H\u0014J\b\u0010$\u001a\u00020\u0015H\u0014J\b\u0010%\u001a\u00020\u0015H\u0002J8\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u00072\b\u0010*\u001a\u0004\u0018\u00010\u00072\b\u0010+\u001a\u0004\u0018\u00010\u00072\b\u0010,\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010-\u001a\u00020\u0015H\u0002J\b\u0010.\u001a\u00020\u0015H\u0002J\b\u0010/\u001a\u00020\u0015H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u00061"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/splash/SplashActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivitySplashBinding;", "()V", "agreementDialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "categoryName", "", "finishHandler", "Lcom/zjwh/android_wh_physicalfitness/utils/WeakHandler;", "finishRunnable", "Ljava/lang/Runnable;", "mExtraData", "mShortLink", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/splash/SplashViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/splash/SplashViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "adShowSuccess", "", "createStatusBarConfig", "Lcom/gyf/immersionbar/ImmersionBar;", "getNet", a.c, "initFinishHandler", "delayTime", "", "initView", "loadSplashAd", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onPause", "onResume", "removeFinishHandler", "requestUserInfo", "isRegistered", "", PushConstants.SUB_ALIAS_STATUS_NAME, "userTag", "token", "psw", "splashPv", "startData", "startJump", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SuppressLint({"CustomSplashScreen"})
@SourceDebugExtension({"SMAP\nSplashActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplashActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/splash/SplashActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,470:1\n75#2,13:471\n325#3,4:484\n329#3,11:489\n340#3,2:501\n325#3,4:503\n329#3,11:508\n340#3,2:520\n325#3,4:522\n329#3,11:527\n340#3,2:539\n13309#4:488\n13310#4:500\n13309#4:507\n13310#4:519\n13309#4:526\n13310#4:538\n*S KotlinDebug\n*F\n+ 1 SplashActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/splash/SplashActivity\n*L\n61#1:471,13\n80#1:484,4\n80#1:489,11\n80#1:501,2\n197#1:503,4\n197#1:508,11\n197#1:520,2\n92#1:522,4\n92#1:527,11\n92#1:539,2\n80#1:488\n80#1:500\n197#1:507\n197#1:519\n92#1:526\n92#1:538\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SplashActivity extends BaseActivity<ActivitySplashBinding> {
    public static final int DELAY_TIME = 60000;

    @Nullable
    private BaseDialog agreementDialog;

    @Nullable
    private String categoryName;

    @Nullable
    private WeakHandler finishHandler;

    @Nullable
    private Runnable finishRunnable;

    @Nullable
    private String mExtraData;

    @Nullable
    private String mShortLink;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    public SplashActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(SplashViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.splash.SplashActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return ComponentActivity.this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.splash.SplashActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                return ComponentActivity.this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.splash.SplashActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void adShowSuccess();

    private final native void getNet();

    /* JADX INFO: Access modifiers changed from: private */
    public final native SplashViewModel getViewModel();

    private final native void initFinishHandler(int delayTime);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initFinishHandler$lambda$2(SplashActivity splashActivity);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$0(SplashActivity splashActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$1(SplashActivity splashActivity, View view);

    private final native void loadSplashAd();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void loadSplashAd$lambda$3(SplashActivity splashActivity);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void removeFinishHandler();

    private final native void requestUserInfo(boolean isRegistered, String alias, String userTag, String token, String psw);

    private final native void splashPv();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void startData();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void startJump();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    @NotNull
    public native ImmersionBar createStatusBarConfig();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public native void onCreate(@Nullable Bundle savedInstanceState);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onPause();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onResume();
}
