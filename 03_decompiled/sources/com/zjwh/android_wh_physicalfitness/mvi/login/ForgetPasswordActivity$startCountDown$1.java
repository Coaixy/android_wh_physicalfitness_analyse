package com.zjwh.android_wh_physicalfitness.mvi.login;

import android.os.CountDownTimer;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityForgetPasswordBinding;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/login/ForgetPasswordActivity$startCountDown$1", "Landroid/os/CountDownTimer;", "onFinish", "", "onTick", "millisUntilFinished", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ForgetPasswordActivity$startCountDown$1 extends CountDownTimer {
    final /* synthetic */ ForgetPasswordActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForgetPasswordActivity$startCountDown$1(ForgetPasswordActivity forgetPasswordActivity) {
        super(60000L, 1000L);
        this.this$0 = forgetPasswordActivity;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        ActivityForgetPasswordBinding binding;
        binding = this.this$0.getBinding();
        binding.inputVerifyCode.setRightText("获取验证码", Integer.valueOf(this.this$0.getResources().getColor(R.color.color_primary, null)));
        this.this$0.isCodeSent = false;
    }

    @Override // android.os.CountDownTimer
    public void onTick(long millisUntilFinished) {
        ActivityForgetPasswordBinding binding;
        binding = this.this$0.getBinding();
        binding.inputVerifyCode.setRightText("重新获取 (" + (millisUntilFinished / 1000) + ")", Integer.valueOf(this.this$0.getResources().getColor(R.color.text_color_999, null)));
    }
}
