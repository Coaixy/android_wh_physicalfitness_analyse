package com.zjwh.android_wh_physicalfitness.mvi.setting;

import android.content.Intent;
import com.gtups.sdk.core.ErrorCode;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityAccountSettingBinding;
import com.zjwh.android_wh_physicalfitness.mvi.setting.AccountSettingContract;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\bH\u0014J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\"\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0014\u001a\u00020\bH\u0014J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\fH\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0010H\u0002J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\fH\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016J\b\u0010\u001c\u001a\u00020\bH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/AccountSettingActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityAccountSettingBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/AccountSettingContract$IView;", "()V", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/AccountSettingContract$IPresenter;", "bindSuccess", "", a.c, "initView", "maskPhoneNumber", "", "phoneNumber", "onActivityResult", "requestCode", "", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "onDestroy", "operateError", "message", "showConfirmDialog", "thirdType", "showLoadingDialog", "text", "unBindSuccess", "updateView", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AccountSettingActivity extends BaseActivity<ActivityAccountSettingBinding> implements AccountSettingContract.IView {
    private AccountSettingContract.IPresenter mPresenter;

    private final native String maskPhoneNumber(String phoneNumber);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void showConfirmDialog(int thirdType);

    private final native void updateView();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.setting.AccountSettingContract.IView
    public native void bindSuccess();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public native void onActivityResult(int requestCode, int resultCode, @Nullable Intent data);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.setting.AccountSettingContract.IView
    public native void operateError(@NotNull String message);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.setting.AccountSettingContract.IView
    public native void showLoadingDialog(@NotNull String text);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.setting.AccountSettingContract.IView
    public native void unBindSuccess();
}
