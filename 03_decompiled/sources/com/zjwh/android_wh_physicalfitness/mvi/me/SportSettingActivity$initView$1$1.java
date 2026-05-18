package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.widget.TextView;
import com.acse.ottn.activity.AcseHelpManager;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivitySportSettingBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.SportSettingContract;
import com.zjwh.android_wh_physicalfitness.utils.SdkVersionUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportSettingActivity$initView$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ TextView $button;
    final /* synthetic */ SportSettingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportSettingActivity$initView$1$1(SportSettingActivity sportSettingActivity, TextView textView) {
        super(0);
        this.this$0 = sportSettingActivity;
        this.$button = textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(String str) {
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ActivitySportSettingBinding binding;
        ActivitySportSettingBinding binding2;
        ActivitySportSettingBinding binding3;
        ActivitySportSettingBinding binding4;
        if (SdkVersionUtil.greaterOrEqualP()) {
            AcseHelpManager.openWithOneButton(this.this$0, 273, new AcseHelpManager.OnCurrentStateCallBack() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.OooO0OO
                @Override // com.acse.ottn.activity.AcseHelpManager.OnCurrentStateCallBack
                public final void onState(String str) {
                    SportSettingActivity$initView$1$1.invoke$lambda$0(str);
                }
            });
            return;
        }
        binding = this.this$0.getBinding();
        binding.SntLayout.setVisibility(8);
        TextView textView = this.$button;
        binding2 = this.this$0.getBinding();
        if (Intrinsics.areEqual(textView, binding2.btnBackground)) {
            SportSettingContract.IPresenter mPresenter = this.this$0.getMPresenter();
            if (mPresenter != null) {
                mPresenter.jumpBackground(this.this$0);
                return;
            }
            return;
        }
        binding3 = this.this$0.getBinding();
        if (Intrinsics.areEqual(textView, binding3.btnSleeping)) {
            SportSettingContract.IPresenter mPresenter2 = this.this$0.getMPresenter();
            if (mPresenter2 != null) {
                mPresenter2.jumpSleeping(this.this$0);
                return;
            }
            return;
        }
        binding4 = this.this$0.getBinding();
        if (Intrinsics.areEqual(textView, binding4.btnIgnoreBattery) && SdkVersionUtil.greaterOrEqualM()) {
            this.this$0.ignoreBatteryOptimization();
        }
    }
}
