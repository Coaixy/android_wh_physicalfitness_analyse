package com.zjwh.android_wh_physicalfitness.mvi.login;

import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityForgetPasswordBinding;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.view.LeapInputField;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/login/ForgetPasswordActivity$submit$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "onError", "", "code", "", "message", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ForgetPasswordActivity$submit$1 implements HttpCallback<String> {
    final /* synthetic */ ForgetPasswordActivity this$0;

    public ForgetPasswordActivity$submit$1(ForgetPasswordActivity forgetPasswordActivity) {
        this.this$0 = forgetPasswordActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        ActivityForgetPasswordBinding binding;
        ActivityForgetPasswordBinding binding2;
        ActivityForgetPasswordBinding binding3;
        if (code == 10111) {
            binding = this.this$0.getBinding();
            LeapInputField leapInputField = binding.inputVerifyCode;
            if (message == null) {
                message = "验证码错误";
            }
            leapInputField.showError(message);
            return;
        }
        if (code != 10177) {
            binding3 = this.this$0.getBinding();
            LeapInputField leapInputField2 = binding3.inputNewPassword;
            if (message == null) {
                message = "密码不符合要求";
            }
            leapInputField2.showError(message);
            return;
        }
        binding2 = this.this$0.getBinding();
        LeapInputField leapInputField3 = binding2.inputNewPassword;
        if (message == null) {
            message = "密码不符合要求";
        }
        leapInputField3.showError(message);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        ActivityForgetPasswordBinding binding;
        ActivityForgetPasswordBinding binding2;
        binding = this.this$0.getBinding();
        binding.btnConfirm.setEnabled(true);
        binding2 = this.this$0.getBinding();
        binding2.btnConfirm.setText(R.string.txt_sure);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable String result) {
        ToastUtil.show(R.string.txt_reset_psw_success);
        this.this$0.finish();
    }
}
