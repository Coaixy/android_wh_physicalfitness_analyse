package com.zjwh.android_wh_physicalfitness.mvi.login;

import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/login/LoginActivity$showLoginError$1", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$OnListener;", "onCancel", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "onConfirm", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LoginActivity$showLoginError$1 implements MessageDialog.OnListener {
    final /* synthetic */ HttpResult.Error $error;
    final /* synthetic */ LoginActivity this$0;

    public LoginActivity$showLoginError$1(LoginActivity loginActivity, HttpResult.Error error) {
        this.this$0 = loginActivity;
        this.$error = error;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
    public void onCancel(@Nullable BaseDialog dialog) {
        if (this.this$0.isFinishing()) {
            return;
        }
        this.this$0.setLoginButtonLoading(false);
        this.this$0.setLoginButtonEnabled(true);
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
    public void onConfirm(@Nullable BaseDialog dialog) {
        HttpResult.Error error = this.$error;
        if (error == null || error.getErrorCode() != 18003) {
            this.this$0.getViewModel().requestDeviceOperate(this.$error, null);
        } else {
            this.this$0.showCodeDialog(this.$error);
        }
    }
}
