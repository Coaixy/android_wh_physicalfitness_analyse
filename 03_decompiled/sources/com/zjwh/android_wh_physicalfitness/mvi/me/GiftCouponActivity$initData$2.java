package com.zjwh.android_wh_physicalfitness.mvi.me;

import androidx.lifecycle.LifecycleOwnerKt;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.adapter.GiftCouponAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.VipMessageDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GiftCouponActivity$initData$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ GiftCouponActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftCouponActivity$initData$2(GiftCouponActivity giftCouponActivity) {
        super(0);
        this.this$0 = giftCouponActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        GiftCouponAdapter giftCouponAdapter;
        int i;
        GiftCouponAdapter giftCouponAdapter2;
        GiftCouponAdapter giftCouponAdapter3;
        GiftCouponAdapter giftCouponAdapter4;
        GiftCouponAdapter giftCouponAdapter5;
        giftCouponAdapter = this.this$0.adapter;
        if (giftCouponAdapter.getSelectedPosition() != -1) {
            this.this$0.showDialog("赠送中");
            DiscoveryApiManager discoveryApiManager = DiscoveryApiManager.INSTANCE;
            i = this.this$0.mUid;
            giftCouponAdapter2 = this.this$0.adapter;
            giftCouponAdapter3 = this.this$0.adapter;
            int cardId = giftCouponAdapter2.getItem(giftCouponAdapter3.getSelectedPosition()).getCardId();
            giftCouponAdapter4 = this.this$0.adapter;
            giftCouponAdapter5 = this.this$0.adapter;
            int id = giftCouponAdapter4.getItem(giftCouponAdapter5.getSelectedPosition()).getId();
            final GiftCouponActivity giftCouponActivity = this.this$0;
            FlowKt.launchIn(discoveryApiManager.getExperienceCardGift(i, cardId, id, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.GiftCouponActivity$initData$2.1
                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onError(int code, @Nullable String message, @Nullable String data) {
                    if (message != null) {
                        AppExtendKt.toast(message);
                    }
                    GiftCouponActivity.this.dismissLoadingDialog();
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onFinished() {
                    HttpCallback.DefaultImpls.onFinished(this);
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onSuccess(@Nullable String result) {
                    AppExtendKt.toast("赠送成功");
                    GiftCouponActivity.this.dismissLoadingDialog();
                    VipMessageDialog.Builder cancel = new VipMessageDialog.Builder(GiftCouponActivity.this).setMessage("赠送成功\n对方重启app后即可生效").setCancel("知道了");
                    final GiftCouponActivity giftCouponActivity2 = GiftCouponActivity.this;
                    cancel.setListener(new VipMessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.GiftCouponActivity$initData$2$1$onSuccess$1
                        @Override // com.zjwh.android_wh_physicalfitness.view.dialog.VipMessageDialog.OnListener
                        public void onCancel(@Nullable BaseDialog dialog) {
                            GiftCouponActivity.this.finish();
                        }

                        @Override // com.zjwh.android_wh_physicalfitness.view.dialog.VipMessageDialog.OnListener
                        public void onConfirm(@Nullable BaseDialog baseDialog) {
                            VipMessageDialog.OnListener.DefaultImpls.onConfirm(this, baseDialog);
                        }
                    }).show();
                }
            }), LifecycleOwnerKt.getLifecycleScope(this.this$0));
        }
    }
}
