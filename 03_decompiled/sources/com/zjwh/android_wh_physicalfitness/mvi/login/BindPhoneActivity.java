package com.zjwh.android_wh_physicalfitness.mvi.login;

import android.content.Context;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.hjq.bar.TitleBar;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityBindPhoneBinding;
import com.zjwh.android_wh_physicalfitness.entity.thirdlogin.BindInfoBean;
import com.zjwh.android_wh_physicalfitness.mvi.code.VerCodeContract;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00016B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\"\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002J$\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010\u0019H\u0002J\b\u0010 \u001a\u00020\u0016H\u0014J\b\u0010!\u001a\u00020\u0016H\u0014J\b\u0010\"\u001a\u00020\u0016H\u0002J\b\u0010#\u001a\u00020\u0016H\u0002J\u0010\u0010$\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0019H\u0016J\b\u0010%\u001a\u00020\u0016H\u0016J\u0012\u0010&\u001a\u00020\u00162\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u0012\u0010)\u001a\u00020\u00162\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u0018\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020\u0016H\u0002J\b\u00100\u001a\u00020\u0016H\u0002J\b\u00101\u001a\u00020\u0016H\u0002J\b\u00102\u001a\u00020\u0016H\u0002J\b\u00103\u001a\u00020\u0016H\u0002J\b\u00104\u001a\u00020\u0016H\u0002J\b\u00105\u001a\u00020\fH\u0002R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012¨\u00067"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/login/BindPhoneActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityBindPhoneBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IView;", "()V", "codePresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IPresenter;", "getCodePresenter", "()Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IPresenter;", "countdownSeconds", "", "isAgreeProtocol", "", "isCountdownRunning", "mCodePresenter", "myViewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/login/BindPhoneViewModel;", "getMyViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/login/BindPhoneViewModel;", "myViewModel$delegate", "Lkotlin/Lazy;", "clearError", "", "getBindPhone", "phoneNum", "", "verCode", "psw", "handleNetworkError", "code", "message", "data", a.c, "initView", "loginSuccess", "observeViewModel", "onCodeFailed", "onCodeSuccess", "onLeftClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "onRightClick", "onSaveInstanceState", "outState", "Landroid/os/Bundle;", "outPersistentState", "Landroid/os/PersistableBundle;", "setupAgreementText", "setupClickListeners", "setupTextWatchers", "startCountdown", "updateButtonState", "updateCheckboxState", "validateForm", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBindPhoneActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BindPhoneActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/login/BindPhoneActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,428:1\n75#2,13:429\n*S KotlinDebug\n*F\n+ 1 BindPhoneActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/login/BindPhoneActivity\n*L\n45#1:429,13\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindPhoneActivity extends BaseActivity<ActivityBindPhoneBinding> implements VerCodeContract.IView {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EXTRA_BIND_INFO = "extra_bind_info";

    @NotNull
    public static final String EXTRA_IS_USER_BIND = "extra_is_user_bind";
    private int countdownSeconds = 180;
    private boolean isAgreeProtocol;
    private boolean isCountdownRunning;

    @Nullable
    private VerCodeContract.IPresenter mCodePresenter;

    /* renamed from: myViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy myViewModel;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/login/BindPhoneActivity$Companion;", "", "()V", "EXTRA_BIND_INFO", "", "EXTRA_IS_USER_BIND", "startBindPhoneActivity", "", "activity", "Landroid/content/Context;", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/thirdlogin/BindInfoBean;", "isUserBind", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void startBindPhoneActivity$default(Companion companion, Context context, BindInfoBean bindInfoBean, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            companion.startBindPhoneActivity(context, bindInfoBean, z);
        }

        public final native void startBindPhoneActivity(@NotNull Context activity, @Nullable BindInfoBean bean, boolean isUserBind);

        private Companion() {
        }
    }

    public BindPhoneActivity() {
        final Function0 function0 = null;
        this.myViewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(BindPhoneViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.login.BindPhoneActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return ComponentActivity.this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.login.BindPhoneActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                return ComponentActivity.this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.login.BindPhoneActivity$special$$inlined$viewModels$default$3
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
    public final native void clearError();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void getBindPhone(String phoneNum, String verCode, String psw);

    /* JADX INFO: Access modifiers changed from: private */
    public final native VerCodeContract.IPresenter getCodePresenter();

    /* JADX INFO: Access modifiers changed from: private */
    public final native BindPhoneViewModel getMyViewModel();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void handleNetworkError(int code, String message, String data);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loginSuccess();

    private final native void observeViewModel();

    private final native void setupAgreementText();

    private final native void setupClickListeners();

    private final native void setupTextWatchers();

    private final native void startCountdown();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void updateButtonState();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void updateCheckboxState();

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean validateForm();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.code.VerCodeContract.IView
    public native void onCodeFailed(@NotNull String message);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.code.VerCodeContract.IView
    public native void onCodeSuccess();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onLeftClick(@Nullable TitleBar titleBar);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onRightClick(@Nullable TitleBar titleBar);

    @Override // android.app.Activity
    public native void onSaveInstanceState(@NotNull Bundle outState, @NotNull PersistableBundle outPersistentState);
}
