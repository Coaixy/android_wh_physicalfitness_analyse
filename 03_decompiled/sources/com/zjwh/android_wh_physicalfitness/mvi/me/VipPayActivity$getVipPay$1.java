package com.zjwh.android_wh_physicalfitness.mvi.me;

import com.zjwh.android_wh_physicalfitness.entity.pay.AliPayInfoEntity;
import com.zjwh.android_wh_physicalfitness.entity.pay.ThirdPayEntity;
import com.zjwh.android_wh_physicalfitness.entity.pay.VipPayEntity;
import com.zjwh.android_wh_physicalfitness.entity.pay.WeChatPayInfoEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/VipPayActivity$getVipPay$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/pay/VipPayEntity;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VipPayActivity$getVipPay$1 implements HttpCallback<VipPayEntity> {
    final /* synthetic */ int $goodId;
    final /* synthetic */ int $type;
    final /* synthetic */ VipPayActivity this$0;

    public VipPayActivity$getVipPay$1(VipPayActivity vipPayActivity, int i, int i2) {
        this.this$0 = vipPayActivity;
        this.$type = i;
        this.$goodId = i2;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable VipPayEntity result) {
        this.this$0.mHandleUnKnownPay = this.$type == 2;
        this.this$0.mOrderNo = String.valueOf(this.$goodId);
        if (result != null) {
            int i = this.$type;
            VipPayActivity vipPayActivity = this.this$0;
            ThirdPayEntity thirdPayEntity = new ThirdPayEntity();
            thirdPayEntity.setAliPay(new AliPayInfoEntity(result.getAliOrderStr()));
            thirdPayEntity.setPayChannel(i == 2 ? 2 : 1);
            thirdPayEntity.setWeChatPay(new WeChatPayInfoEntity(result.getWechatAppId(), result.getWechatMerchantId(), result.getWechatPrepayId(), result.getWechatNonceStr(), result.getWechatTimestamp(), result.getWechatPackage(), result.getWechatSign()));
            vipPayActivity.checkedPayAndGotoPay(thirdPayEntity);
        }
    }
}
