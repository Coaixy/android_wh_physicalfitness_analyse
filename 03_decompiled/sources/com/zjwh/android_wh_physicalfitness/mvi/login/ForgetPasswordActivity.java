package com.zjwh.android_wh_physicalfitness.mvi.login;

import android.os.CountDownTimer;
import android.view.View;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityForgetPasswordBinding;
import com.zjwh.android_wh_physicalfitness.mvi.code.VerCodeContract;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\b\u0010\u0016\u001a\u00020\u0010H\u0014J\b\u0010\u0017\u001a\u00020\u0010H\u0002J\b\u0010\u0018\u001a\u00020\u0010H\u0002J\b\u0010\u0019\u001a\u00020\u0010H\u0002J\b\u0010\u001a\u001a\u00020\u0010H\u0002J \u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0014H\u0002J\b\u0010\u001f\u001a\u00020\u0010H\u0002R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/login/ForgetPasswordActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityForgetPasswordBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IView;", "()V", "codePresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IPresenter;", "getCodePresenter", "()Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IPresenter;", "countDownTimer", "Landroid/os/CountDownTimer;", "isCodeSent", "", "mCodePresenter", "checkEdit", a.c, "", "initView", "onCodeFailed", "message", "", "onCodeSuccess", "onDestroy", "sendVerificationCode", "setupButtonListeners", "setupInputListeners", "startCountDown", "submit", "phoneNum", "verCode", "psw", "updateConfirmButtonState", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ForgetPasswordActivity extends BaseActivity<ActivityForgetPasswordBinding> implements VerCodeContract.IView {

    @Nullable
    private CountDownTimer countDownTimer;
    private boolean isCodeSent;

    @Nullable
    private VerCodeContract.IPresenter mCodePresenter;

    private final native boolean checkEdit();

    private final native VerCodeContract.IPresenter getCodePresenter();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void sendVerificationCode();

    private final native void setupButtonListeners();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setupButtonListeners$lambda$0(ForgetPasswordActivity forgetPasswordActivity, View view);

    private final native void setupInputListeners();

    private final native void startCountDown();

    private final native void submit(String phoneNum, String verCode, String psw);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void updateConfirmButtonState();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.code.VerCodeContract.IView
    public native void onCodeFailed(@NotNull String message);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.code.VerCodeContract.IView
    public native void onCodeSuccess();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();
}
