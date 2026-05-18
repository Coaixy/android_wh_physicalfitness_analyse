package com.zjwh.android_wh_physicalfitness.mvi.register;

import android.app.Dialog;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityRegisterBinding;
import com.zjwh.android_wh_physicalfitness.mvi.code.VerCodeContract;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00010B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0014J\b\u0010\u001a\u001a\u00020\u0018H\u0014J\b\u0010\u001b\u001a\u00020\u0018H\u0002J\u0010\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0018H\u0016J\b\u0010 \u001a\u00020\u0018H\u0014J\"\u0010!\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010\u001e2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0002J\b\u0010%\u001a\u00020\u0018H\u0002J\b\u0010&\u001a\u00020\u0018H\u0002J\b\u0010'\u001a\u00020\u0018H\u0002J\u001a\u0010(\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010)\u001a\u0004\u0018\u00010\u001eH\u0002J\b\u0010*\u001a\u00020\u0018H\u0002J \u0010+\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0002J\b\u0010-\u001a\u00020\u0018H\u0002J\b\u0010.\u001a\u00020\u0018H\u0002J\b\u0010/\u001a\u00020\u000eH\u0002R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u00061"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/register/RegisterActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityRegisterBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IView;", "()V", "codePresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IPresenter;", "getCodePresenter", "()Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IPresenter;", "countdownSeconds", "", "deviceBindingDialog", "Landroid/app/Dialog;", "isAgreeProtocol", "", "isCountdownRunning", "mCodePresenter", "myViewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/register/RegisterViewModel;", "getMyViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/register/RegisterViewModel;", "myViewModel$delegate", "Lkotlin/Lazy;", "clearError", "", a.c, "initView", "observeViewModel", "onCodeFailed", "message", "", "onCodeSuccess", "onDestroy", "requestDeviceOperate", "error", "phoneNum", "psw", "setupAgreementText", "setupClickListeners", "setupTextWatchers", "showDeviceBindingDialog", "data", "startCountdown", "submit", "verCode", "updateButtonState", "updateCheckboxState", "validateForm", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRegisterActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegisterActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/register/RegisterActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,379:1\n75#2,13:380\n*S KotlinDebug\n*F\n+ 1 RegisterActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/register/RegisterActivity\n*L\n37#1:380,13\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RegisterActivity extends BaseActivity<ActivityRegisterBinding> implements VerCodeContract.IView {
    public static final int REGISTER_ERROR_REGISTERED = 10105;
    private int countdownSeconds = 180;

    @Nullable
    private Dialog deviceBindingDialog;
    private boolean isAgreeProtocol;
    private boolean isCountdownRunning;

    @Nullable
    private VerCodeContract.IPresenter mCodePresenter;

    /* renamed from: myViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy myViewModel;

    public RegisterActivity() {
        final Function0 function0 = null;
        this.myViewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(RegisterViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.RegisterActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return ComponentActivity.this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.RegisterActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                return ComponentActivity.this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.RegisterActivity$special$$inlined$viewModels$default$3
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
    public final native VerCodeContract.IPresenter getCodePresenter();

    /* JADX INFO: Access modifiers changed from: private */
    public final native RegisterViewModel getMyViewModel();

    private final native void observeViewModel();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void requestDeviceOperate(String error, String phoneNum, String psw);

    private final native void setupAgreementText();

    private final native void setupClickListeners();

    private final native void setupTextWatchers();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void showDeviceBindingDialog(String message, String data);

    private final native void startCountdown();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void submit(String phoneNum, String verCode, String psw);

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

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();
}
