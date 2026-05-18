package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.content.Intent;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/sport/FaceContractActivity$handleMaxFailuresReached$2", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$OnListener;", "onCancel", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "onConfirm", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceContractActivity$handleMaxFailuresReached$2 implements MessageDialog.OnListener {
    final /* synthetic */ FaceContractActivity this$0;

    public FaceContractActivity$handleMaxFailuresReached$2(FaceContractActivity faceContractActivity) {
        this.this$0 = faceContractActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
    public void onCancel(@Nullable BaseDialog dialog) {
        String str;
        int i;
        boolean z;
        String str2;
        FaceContractActivity faceContractActivity = this.this$0;
        Intent putExtra = new Intent().putExtra("LeftClick", true).putExtra("checkStatus", false).putExtra("isContinue", false).putExtra("serverCheckStatus", false);
        str = this.this$0.lastFailureUrl;
        Intent putExtra2 = putExtra.putExtra("face_image_url", str);
        i = this.this$0.lastFailureReason;
        Intent putExtra3 = putExtra2.putExtra("failureReason", i);
        z = this.this$0.isUsingAlipayFace;
        Intent putExtra4 = putExtra3.putExtra("isAlipayFaceVerify", z);
        str2 = this.this$0.alipayUuid;
        faceContractActivity.setResult(-1, putExtra4.putExtra("alipayUuid", str2));
        this.this$0.finish();
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
    public void onConfirm(@Nullable BaseDialog dialog) {
        String str;
        int i;
        boolean z;
        String str2;
        FaceContractActivity faceContractActivity = this.this$0;
        Intent putExtra = new Intent().putExtra("checkStatus", false).putExtra("is_finish", true).putExtra("isContinue", true).putExtra("serverCheckStatus", false);
        str = this.this$0.lastFailureUrl;
        Intent putExtra2 = putExtra.putExtra("face_image_url", str);
        i = this.this$0.lastFailureReason;
        Intent putExtra3 = putExtra2.putExtra("failureReason", i);
        z = this.this$0.isUsingAlipayFace;
        Intent putExtra4 = putExtra3.putExtra("isAlipayFaceVerify", z);
        str2 = this.this$0.alipayUuid;
        faceContractActivity.setResult(-1, putExtra4.putExtra("alipayUuid", str2));
        this.this$0.finish();
    }
}
