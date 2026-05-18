package com.zjwh.android_wh_physicalfitness.mvi.me;

import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.PaySelectDialog;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/VipPayActivity$registerHandler$1$4$1", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/PaySelectDialog$OnPayListener;", "onSelected", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "type", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VipPayActivity$registerHandler$1$4$1 implements PaySelectDialog.OnPayListener {
    final /* synthetic */ int $goodId;
    final /* synthetic */ float $totalAmount;
    final /* synthetic */ VipPayActivity this$0;

    public VipPayActivity$registerHandler$1$4$1(VipPayActivity vipPayActivity, float f, int i) {
        this.this$0 = vipPayActivity;
        this.$totalAmount = f;
        this.$goodId = i;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.PaySelectDialog.OnPayListener
    public void onSelected(@Nullable BaseDialog dialog, int type) {
        this.this$0.getVipPay(String.valueOf(this.$totalAmount), type, this.$goodId);
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}
