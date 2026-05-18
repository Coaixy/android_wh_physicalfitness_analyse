package com.zjwh.android_wh_physicalfitness.mvi.login;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityForgetPasswordBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "code", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ForgetPasswordActivity$setupInputListeners$2 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ ForgetPasswordActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForgetPasswordActivity$setupInputListeners$2(ForgetPasswordActivity forgetPasswordActivity) {
        super(1);
        this.this$0 = forgetPasswordActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull String code) {
        ActivityForgetPasswordBinding binding;
        ActivityForgetPasswordBinding binding2;
        Intrinsics.checkNotNullParameter(code, "code");
        if (code.length() == 6) {
            binding2 = this.this$0.getBinding();
            binding2.inputVerifyCode.clearError();
        }
        binding = this.this$0.getBinding();
        binding.inputVerifyCode.clearError();
        this.this$0.updateConfirmButtonState();
    }
}
