package com.zjwh.android_wh_physicalfitness.mvi.login;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityBindPhoneBinding;
import com.zjwh.android_wh_physicalfitness.mvi.code.VerCodeContract;
import com.zjwh.android_wh_physicalfitness.utils.Regexp;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.view.LeapInputField;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindPhoneActivity$setupClickListeners$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BindPhoneActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindPhoneActivity$setupClickListeners$1(BindPhoneActivity bindPhoneActivity) {
        super(0);
        this.this$0 = bindPhoneActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        boolean z;
        boolean z2;
        ActivityBindPhoneBinding binding;
        ActivityBindPhoneBinding binding2;
        VerCodeContract.IPresenter codePresenter;
        BindPhoneViewModel myViewModel;
        z = this.this$0.isCountdownRunning;
        if (z) {
            return;
        }
        z2 = this.this$0.isAgreeProtocol;
        if (!z2) {
            ToastUtil.show(R.string.txt_protocol_agree);
            return;
        }
        binding = this.this$0.getBinding();
        String obj = StringsKt.trim((CharSequence) binding.etPhone.getText()).toString();
        if (!Regexp.isMobilePhone(obj)) {
            binding2 = this.this$0.getBinding();
            LeapInputField leapInputField = binding2.etVerificationCode;
            String string = this.this$0.getString(R.string.msg_invalid_phone_number);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            leapInputField.showError(string);
            return;
        }
        this.this$0.countdownSeconds = 180;
        codePresenter = this.this$0.getCodePresenter();
        if (codePresenter != null) {
            BindPhoneActivity bindPhoneActivity = this.this$0;
            myViewModel = bindPhoneActivity.getMyViewModel();
            codePresenter.requestVerCode(bindPhoneActivity, obj, myViewModel.getIsUserBind() ? 6 : 1);
        }
    }
}
