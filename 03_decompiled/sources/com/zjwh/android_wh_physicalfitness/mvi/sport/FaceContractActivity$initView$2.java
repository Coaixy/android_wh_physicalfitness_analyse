package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.content.Intent;
import com.baidu.oauth.sdkbqt.result.OauthResult;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityMineFaceBinding;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceContractActivity$initView$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ FaceContractActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceContractActivity$initView$2(FaceContractActivity faceContractActivity) {
        super(0);
        this.this$0 = faceContractActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(FaceContractActivity this$0) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intent putExtra = new Intent().putExtra("isNetworkAvailable", false).putExtra("failureReason", FaceContractFailureReason.NETWORK_ERROR.getCode()).putExtra("serverCheckStatus", false);
        z = this$0.isUsingAlipayFace;
        Intent putExtra2 = putExtra.putExtra("isAlipayFaceVerify", z);
        str = this$0.alipayUuid;
        this$0.setResult(-1, putExtra2.putExtra("alipayUuid", str));
        this$0.finish();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        boolean z;
        ActivityMineFaceBinding binding;
        Job job;
        if (!Utils.isNetworkConnected(this.this$0)) {
            AppExtendKt.toast(OauthResult.RESULT_MSG_NETWORK_EXCEPTION);
            final FaceContractActivity faceContractActivity = this.this$0;
            faceContractActivity.postDelayed(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.OooO0O0
                @Override // java.lang.Runnable
                public final void run() {
                    FaceContractActivity$initView$2.invoke$lambda$0(FaceContractActivity.this);
                }
            }, 3000L);
            return;
        }
        z = this.this$0.isCheckStatus;
        if (!z) {
            binding = this.this$0.getBinding();
            binding.faceCapture.setEnabled(false);
            this.this$0.startCamera();
        } else {
            job = this.this$0.finishTimeJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.this$0.finishTimeJob = null;
            this.this$0.finish();
        }
    }
}
