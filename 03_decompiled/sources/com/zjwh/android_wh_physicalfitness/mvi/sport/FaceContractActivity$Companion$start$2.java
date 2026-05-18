package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.content.Intent;
import com.gtups.sdk.core.ErrorCode;
import com.zjwh.android_wh_physicalfitness.listener.OnActivityCallback;
import com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/sport/FaceContractActivity$Companion$start$2", "Lcom/zjwh/android_wh_physicalfitness/listener/OnActivityCallback;", "onActivityResult", "", ErrorCode.RESULT_CODE, "", "data", "Landroid/content/Intent;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceContractActivity$Companion$start$2 implements OnActivityCallback {
    final /* synthetic */ boolean $isShowDialog;
    final /* synthetic */ FaceContractActivity.OnFaceContractListener $listener;
    final /* synthetic */ int $status;

    public FaceContractActivity$Companion$start$2(FaceContractActivity.OnFaceContractListener onFaceContractListener, boolean z, int i) {
        this.$listener = onFaceContractListener;
        this.$isShowDialog = z;
        this.$status = i;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.OnActivityCallback
    public void onActivityResult(int resultCode, @Nullable Intent data) {
        FaceContractActivity.OnFaceContractListener onFaceContractListener = this.$listener;
        if (onFaceContractListener == null) {
            return;
        }
        if (data == null) {
            FaceContractActivity.OnFaceContractListener.DefaultImpls.onError$default(onFaceContractListener, false, FaceContractFailureReason.FACE_VERIFICATION_FAILED.getCode(), false, false, null, 16, null);
            return;
        }
        int intExtra = data.getIntExtra("failureReason", 0);
        boolean booleanExtra = data.getBooleanExtra("serverCheckStatus", false);
        String stringExtra = data.getStringExtra("face_image_url");
        boolean booleanExtra2 = data.getBooleanExtra("checkStatus", false);
        boolean booleanExtra3 = data.getBooleanExtra("isContinue", true);
        boolean booleanExtra4 = data.getBooleanExtra("isAlipayFaceVerify", false);
        String stringExtra2 = data.getStringExtra("alipayUuid");
        if (this.$isShowDialog && this.$status == 2) {
            this.$listener.onContinue(stringExtra == null ? "" : stringExtra, booleanExtra2, booleanExtra3, intExtra, booleanExtra, booleanExtra4, stringExtra2);
            return;
        }
        if (data.getBooleanExtra("LeftClick", false)) {
            this.$listener.onError(booleanExtra3, intExtra, booleanExtra, booleanExtra4, stringExtra2);
        } else if (!data.getBooleanExtra("isNetworkAvailable", true)) {
            this.$listener.onNetworkError(intExtra, booleanExtra, booleanExtra4, stringExtra2);
        } else {
            this.$listener.onSuccess(stringExtra == null ? "" : stringExtra, booleanExtra2, data.getBooleanExtra("is_finish", false), intExtra, booleanExtra, booleanExtra4, stringExtra2);
        }
    }
}
