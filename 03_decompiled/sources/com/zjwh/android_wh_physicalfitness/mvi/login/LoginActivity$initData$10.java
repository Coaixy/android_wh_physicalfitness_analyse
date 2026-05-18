package com.zjwh.android_wh_physicalfitness.mvi.login;

import android.content.Intent;
import cn.fly.verify.pure.entity.PreVerifyResult;
import cn.fly.verify.pure.entity.UiElement;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.entity.FlyVerifyData;
import com.zjwh.android_wh_physicalfitness.manager.FlyVerifyManager;
import com.zjwh.android_wh_physicalfitness.mvi.register.FlyVerifyPreActivity;
import com.zjwh.android_wh_physicalfitness.mvi.register.RegisterActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LoginActivity$initData$10 extends Lambda implements Function0<Unit> {
    final /* synthetic */ LoginActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginActivity$initData$10(LoginActivity loginActivity) {
        super(0);
        this.this$0 = loginActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.this$0.showLoadingDialog("网络校验中");
        if (this.this$0.getViewModel().getMFlySdkSuccess()) {
            FlyVerifyManager flyVerifyManager = FlyVerifyManager.INSTANCE;
            final LoginActivity loginActivity = this.this$0;
            flyVerifyManager.preVerify(new Function3<Boolean, String, PreVerifyResult, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.login.LoginActivity$initData$10.1
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str, PreVerifyResult preVerifyResult) {
                    invoke(bool.booleanValue(), str, preVerifyResult);
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z, @Nullable String str, @Nullable PreVerifyResult preVerifyResult) {
                    LoginActivity.this.dismissLoadingDialog();
                    if (!z || preVerifyResult == null) {
                        LoginActivity.this.startActivity(new Intent(LoginActivity.this, (Class<?>) RegisterActivity.class));
                        return;
                    }
                    String securityPhone = preVerifyResult.getSecurityPhone();
                    String str2 = securityPhone == null ? "" : securityPhone;
                    String operator = preVerifyResult.getOperator();
                    String str3 = operator == null ? "" : operator;
                    UiElement uiElement = preVerifyResult.getUiElement();
                    String privacyName = uiElement != null ? uiElement.getPrivacyName() : null;
                    if (privacyName == null) {
                        privacyName = "";
                    }
                    UiElement uiElement2 = preVerifyResult.getUiElement();
                    String privacyUrl = uiElement2 != null ? uiElement2.getPrivacyUrl() : null;
                    if (privacyUrl == null) {
                        privacyUrl = "";
                    }
                    UiElement uiElement3 = preVerifyResult.getUiElement();
                    String slogan = uiElement3 != null ? uiElement3.getSlogan() : null;
                    FlyVerifyData flyVerifyData = new FlyVerifyData(str2, str3, privacyName, privacyUrl, slogan == null ? "" : slogan);
                    Intent intent = new Intent(LoginActivity.this, (Class<?>) FlyVerifyPreActivity.class);
                    intent.putExtra("flyVerifyData", flyVerifyData);
                    LoginActivity.this.startActivity(intent);
                }
            });
        } else {
            this.this$0.dismissLoadingDialog();
            this.this$0.startActivity(new Intent(this.this$0, (Class<?>) RegisterActivity.class));
        }
    }
}
