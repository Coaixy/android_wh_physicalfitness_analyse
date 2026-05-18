package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.content.Intent;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityMineFaceBinding;
import com.zjwh.android_wh_physicalfitness.entity.run.CertifyResultModel;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/sport/FaceContractActivity$queryAlipayFaceResultLegacy$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/run/CertifyResultModel;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFaceContractActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaceContractActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/FaceContractActivity$queryAlipayFaceResultLegacy$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1457:1\n256#2,2:1458\n256#2,2:1460\n256#2,2:1462\n*S KotlinDebug\n*F\n+ 1 FaceContractActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/FaceContractActivity$queryAlipayFaceResultLegacy$1\n*L\n564#1:1458,2\n565#1:1460,2\n575#1:1462,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceContractActivity$queryAlipayFaceResultLegacy$1 implements HttpCallback<CertifyResultModel> {
    final /* synthetic */ FaceContractActivity this$0;

    public FaceContractActivity$queryAlipayFaceResultLegacy$1(FaceContractActivity faceContractActivity) {
        this.this$0 = faceContractActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        Job job;
        Job launch$default;
        Job job2;
        boolean z;
        String str;
        if (code != 11307) {
            job = this.this$0.alipayCertifyPollJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            FaceContractActivity faceContractActivity = this.this$0;
            launch$default = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(faceContractActivity), null, null, new FaceContractActivity$queryAlipayFaceResultLegacy$1$onError$1(this.this$0, null), 3, null);
            faceContractActivity.alipayCertifyPollJob = launch$default;
            return;
        }
        job2 = this.this$0.alipayCertifyPollJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.this$0.alipayCertifyPollJob = null;
        this.this$0.cancelAlipayPreRunPollTimeout();
        this.this$0.dismissLoadingDialog();
        FaceContractActivity faceContractActivity2 = this.this$0;
        Intent putExtra = new Intent().putExtra("checkStatus", false).putExtra("is_finish", true).putExtra("serverCheckStatus", false).putExtra("failureReason", FaceContractFailureReason.PARAMETER_VALIDATION_FAILED.getCode());
        z = this.this$0.isUsingAlipayFace;
        Intent putExtra2 = putExtra.putExtra("isAlipayFaceVerify", z);
        str = this.this$0.alipayUuid;
        faceContractActivity2.setResult(-1, putExtra2.putExtra("alipayUuid", str));
        this.this$0.finish();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable CertifyResultModel result) {
        Job job;
        boolean z;
        String str;
        Job job2;
        Job launch$default;
        Job job3;
        ActivityMineFaceBinding binding;
        ActivityMineFaceBinding binding2;
        ActivityMineFaceBinding binding3;
        ActivityMineFaceBinding binding4;
        ActivityMineFaceBinding binding5;
        ActivityMineFaceBinding binding6;
        boolean z2;
        String str2;
        Integer valueOf = result != null ? Integer.valueOf(result.getCertifyStatus()) : null;
        if (valueOf == null || valueOf.intValue() != 2) {
            if (valueOf != null && valueOf.intValue() == 1) {
                job2 = this.this$0.alipayCertifyPollJob;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
                FaceContractActivity faceContractActivity = this.this$0;
                launch$default = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(faceContractActivity), null, null, new FaceContractActivity$queryAlipayFaceResultLegacy$1$onSuccess$1(this.this$0, null), 3, null);
                faceContractActivity.alipayCertifyPollJob = launch$default;
                return;
            }
            job = this.this$0.alipayCertifyPollJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.this$0.alipayCertifyPollJob = null;
            this.this$0.cancelAlipayPreRunPollTimeout();
            this.this$0.dismissLoadingDialog();
            FaceContractActivity faceContractActivity2 = this.this$0;
            Intent putExtra = new Intent().putExtra("checkStatus", false).putExtra("is_finish", true).putExtra("serverCheckStatus", false).putExtra("failureReason", FaceContractFailureReason.FACE_VERIFICATION_FAILED.getCode());
            z = this.this$0.isUsingAlipayFace;
            Intent putExtra2 = putExtra.putExtra("isAlipayFaceVerify", z);
            str = this.this$0.alipayUuid;
            faceContractActivity2.setResult(-1, putExtra2.putExtra("alipayUuid", str));
            this.this$0.finish();
            return;
        }
        job3 = this.this$0.alipayCertifyPollJob;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.this$0.alipayCertifyPollJob = null;
        this.this$0.cancelAlipayPreRunPollTimeout();
        this.this$0.dismissLoadingDialog();
        this.this$0.stopFaceTimer();
        binding = this.this$0.getBinding();
        TextView faceStart = binding.faceStart;
        Intrinsics.checkNotNullExpressionValue(faceStart, "faceStart");
        faceStart.setVisibility(8);
        binding2 = this.this$0.getBinding();
        TextView faceCapture = binding2.faceCapture;
        Intrinsics.checkNotNullExpressionValue(faceCapture, "faceCapture");
        faceCapture.setVisibility(0);
        this.this$0.isCheckStatus = true;
        binding3 = this.this$0.getBinding();
        binding3.faceName.setText("验证成功");
        binding4 = this.this$0.getBinding();
        binding4.faceName.setTextColor(ContextCompat.getColor(this.this$0, R.color.color_primary));
        binding5 = this.this$0.getBinding();
        binding5.faceOval.setImageResource(R.drawable.mine_shape_blue_face);
        binding6 = this.this$0.getBinding();
        TextView faceStart2 = binding6.faceStart;
        Intrinsics.checkNotNullExpressionValue(faceStart2, "faceStart");
        faceStart2.setVisibility(8);
        FaceContractActivity faceContractActivity3 = this.this$0;
        Intent putExtra3 = new Intent().putExtra("checkStatus", true).putExtra("is_finish", true).putExtra("serverCheckStatus", true).putExtra("failureReason", 0);
        z2 = this.this$0.isUsingAlipayFace;
        Intent putExtra4 = putExtra3.putExtra("isAlipayFaceVerify", z2);
        str2 = this.this$0.alipayUuid;
        faceContractActivity3.setResult(-1, putExtra4.putExtra("alipayUuid", str2));
        this.this$0.startFinishTime();
    }
}
