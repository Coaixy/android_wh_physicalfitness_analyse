package com.zjwh.android_wh_physicalfitness.mvi.login;

import android.content.Intent;
import com.zjwh.android_wh_physicalfitness.entity.LoginPreEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.manager.FlyVerifyManager;
import com.zjwh.android_wh_physicalfitness.mvi.register.RegisterActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/login/LoginActivity$getLoginPre$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/LoginPreEntity;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LoginActivity$getLoginPre$1 implements HttpCallback<LoginPreEntity> {
    final /* synthetic */ LoginActivity this$0;

    public LoginActivity$getLoginPre$1(LoginActivity loginActivity) {
        this.this$0 = loginActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        this.this$0.getViewModel().setMFlySdkSuccess(false);
        this.this$0.startActivity(new Intent(this.this$0, (Class<?>) RegisterActivity.class));
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable LoginPreEntity result) {
        Unit unit;
        if (result != null) {
            LoginActivity loginActivity = this.this$0;
            if (Intrinsics.areEqual(result.getOneClickLogin(), Boolean.FALSE)) {
                loginActivity.getViewModel().setMFlySdkSuccess(FlyVerifyManager.INSTANCE.init(false));
            } else {
                loginActivity.getViewModel().setMFlySdkSuccess(false);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.this$0.getViewModel().setMFlySdkSuccess(false);
        }
    }
}
