package com.zjwh.android_wh_physicalfitness.mvi.register;

import cn.fly.verify.common.callback.OperationCallback;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.pure.entity.VerifyResult;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.manager.FlyVerifyManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FlyVerifyPreActivity$initData$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ FlyVerifyPreActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlyVerifyPreActivity$initData$2(FlyVerifyPreActivity flyVerifyPreActivity) {
        super(0);
        this.this$0 = flyVerifyPreActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        boolean z;
        z = this.this$0.isAgreeProtocol;
        if (!z) {
            this.this$0.showToast(R.string.txt_protocol_agree);
            return;
        }
        FlyVerifyManager flyVerifyManager = FlyVerifyManager.INSTANCE;
        final FlyVerifyPreActivity flyVerifyPreActivity = this.this$0;
        flyVerifyManager.verify(new OperationCallback<VerifyResult>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.FlyVerifyPreActivity$initData$2.1
            @Override // cn.fly.verify.common.callback.OperationCallback
            public void onFailure(@Nullable VerifyException verifyResult) {
                String message;
                if (verifyResult == null || (message = verifyResult.getMessage()) == null) {
                    return;
                }
                AppExtendKt.toast(message);
            }

            @Override // cn.fly.verify.common.callback.OperationCallback
            public void onComplete(@Nullable VerifyResult verifyResult) {
                if (verifyResult != null) {
                    FlyVerifyPreActivity flyVerifyPreActivity2 = FlyVerifyPreActivity.this;
                    String token = verifyResult.getToken();
                    Intrinsics.checkNotNullExpressionValue(token, "getToken(...)");
                    String opToken = verifyResult.getOpToken();
                    Intrinsics.checkNotNullExpressionValue(opToken, "getOpToken(...)");
                    String operator = verifyResult.getOperator();
                    Intrinsics.checkNotNullExpressionValue(operator, "getOperator(...)");
                    flyVerifyPreActivity2.handleQuickLoginSuccess(token, opToken, operator);
                }
            }
        });
    }
}
