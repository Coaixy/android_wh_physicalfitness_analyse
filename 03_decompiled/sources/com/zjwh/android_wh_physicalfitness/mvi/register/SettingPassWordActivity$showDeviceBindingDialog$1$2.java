package com.zjwh.android_wh_physicalfitness.mvi.register;

import android.app.Dialog;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivitySettingPassWordBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SettingPassWordActivity$showDeviceBindingDialog$1$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $data;
    final /* synthetic */ Dialog $this_apply;
    final /* synthetic */ SettingPassWordActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingPassWordActivity$showDeviceBindingDialog$1$2(Dialog dialog, SettingPassWordActivity settingPassWordActivity, String str) {
        super(0);
        this.$this_apply = dialog;
        this.this$0 = settingPassWordActivity;
        this.$data = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ActivitySettingPassWordBinding binding;
        ActivitySettingPassWordBinding binding2;
        this.$this_apply.dismiss();
        SettingPassWordActivity settingPassWordActivity = this.this$0;
        String str = this.$data;
        if (str == null) {
            str = "";
        }
        binding = settingPassWordActivity.getBinding();
        String obj = StringsKt.trim((CharSequence) binding.etPhone.getText()).toString();
        binding2 = this.this$0.getBinding();
        settingPassWordActivity.requestDeviceOperate(str, obj, StringsKt.trim((CharSequence) binding2.etPassword.getText()).toString());
    }
}
