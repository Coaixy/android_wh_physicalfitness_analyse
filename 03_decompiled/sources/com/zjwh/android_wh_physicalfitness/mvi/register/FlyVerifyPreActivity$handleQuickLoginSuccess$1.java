package com.zjwh.android_wh_physicalfitness.mvi.register;

import android.content.Intent;
import com.zjwh.android_wh_physicalfitness.entity.OneClickLoginEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/register/FlyVerifyPreActivity$handleQuickLoginSuccess$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/OneClickLoginEntity;", "onError", "", "code", "", "message", "", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FlyVerifyPreActivity$handleQuickLoginSuccess$1 implements HttpCallback<OneClickLoginEntity> {
    final /* synthetic */ FlyVerifyPreActivity this$0;

    public FlyVerifyPreActivity$handleQuickLoginSuccess$1(FlyVerifyPreActivity flyVerifyPreActivity) {
        this.this$0 = flyVerifyPreActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
        this.this$0.dismissLoadingDialog();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable OneClickLoginEntity result) {
        if (result != null) {
            FlyVerifyPreActivity flyVerifyPreActivity = this.this$0;
            if (result.isRegistered()) {
                AppExtendKt.toast("该手机号已注册，请直接【登录】或尝试【使用其他手机号】注册");
                return;
            }
            Intent intent = new Intent(flyVerifyPreActivity, (Class<?>) SettingPassWordActivity.class);
            intent.putExtra("checkCode", String.valueOf(result.getCheckCode()));
            intent.putExtra("phone", result.getPhone());
            flyVerifyPreActivity.startActivity(intent);
            flyVerifyPreActivity.finish();
        }
    }
}
