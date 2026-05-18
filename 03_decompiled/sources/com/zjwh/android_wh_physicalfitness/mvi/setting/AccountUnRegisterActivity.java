package com.zjwh.android_wh_physicalfitness.mvi.setting;

import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityAccountUnregisterBinding;
import com.zjwh.android_wh_physicalfitness.mvi.code.VerCodeContract;
import com.zjwh.android_wh_physicalfitness.mvi.code.VerCodePImpl;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\b\u0010\u0012\u001a\u00020\u0010H\u0014J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0010H\u0016J\b\u0010\u0018\u001a\u00020\u0010H\u0014J\b\u0010\u0019\u001a\u00020\u0010H\u0002J\b\u0010\u001a\u001a\u00020\u0010H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/AccountUnRegisterActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityAccountUnregisterBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IView;", "()V", "countdownSeconds", "", "isCountdownRunning", "", "mCodePresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodePImpl;", "getMCodePresenter", "()Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodePImpl;", "mCodePresenter$delegate", "Lkotlin/Lazy;", "getUserDel", "", a.c, "initView", "loginOut", "onCodeFailed", "message", "", "onCodeSuccess", "onDestroy", "removeAllCookie", "startCountdown", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AccountUnRegisterActivity extends BaseActivity<ActivityAccountUnregisterBinding> implements VerCodeContract.IView {
    private boolean isCountdownRunning;

    /* renamed from: mCodePresenter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mCodePresenter = LazyKt.lazy(new Function0<VerCodePImpl>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity$mCodePresenter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final VerCodePImpl invoke() {
            AccountUnRegisterActivity accountUnRegisterActivity = AccountUnRegisterActivity.this;
            return new VerCodePImpl(accountUnRegisterActivity, accountUnRegisterActivity);
        }
    });
    private int countdownSeconds = 180;

    /* JADX INFO: Access modifiers changed from: private */
    public final native VerCodePImpl getMCodePresenter();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void getUserDel();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loginOut();

    private final native void removeAllCookie();

    private final native void startCountdown();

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
