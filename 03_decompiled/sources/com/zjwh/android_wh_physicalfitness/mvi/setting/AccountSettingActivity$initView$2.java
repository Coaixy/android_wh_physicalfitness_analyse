package com.zjwh.android_wh_physicalfitness.mvi.setting;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.mvi.setting.AccountSettingContract;
import com.zjwh.android_wh_physicalfitness.utils.TimeCommonUtils;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AccountSettingActivity$initView$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ AccountSettingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountSettingActivity$initView$2(AccountSettingActivity accountSettingActivity) {
        super(0);
        this.this$0 = accountSettingActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AccountSettingContract.IPresenter iPresenter;
        if (TimeCommonUtils.isFastDoubleClick()) {
            return;
        }
        if (UserManager.getInstance().getUserInfo().isBindingWechat()) {
            this.this$0.showConfirmDialog(2);
            return;
        }
        iPresenter = this.this$0.mPresenter;
        if (iPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            iPresenter = null;
        }
        iPresenter.loginThird(2);
    }
}
