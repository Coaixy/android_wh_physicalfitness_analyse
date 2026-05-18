package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.content.Intent;
import android.os.SystemClock;
import androidx.lifecycle.LifecycleOwnerKt;
import com.zjwh.android_wh_physicalfitness.entity.run.CertifyResultModel;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.view.dialog.AlipayFaceCertifyQueryDialog;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/sport/FaceContractActivity$launchRunAlipayCertifyRequest$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/run/CertifyResultModel;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceContractActivity$launchRunAlipayCertifyRequest$1 implements HttpCallback<CertifyResultModel> {
    final /* synthetic */ FaceContractActivity this$0;

    public FaceContractActivity$launchRunAlipayCertifyRequest$1(FaceContractActivity faceContractActivity) {
        this.this$0 = faceContractActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        boolean z;
        long j;
        Job job;
        Job launch$default;
        Job job2;
        AlipayFaceCertifyQueryDialog.Builder builder;
        boolean z2;
        String str;
        z = this.this$0.runAlipayCertifySessionActive;
        if (!z || this.this$0.isFinishing() || this.this$0.isDestroyed()) {
            return;
        }
        if (code != 11307) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            j = this.this$0.alipayRunCertifyDeadlineElapsed;
            if (elapsedRealtime >= j) {
                this.this$0.runCertifyEndWithPhotoFallback();
                return;
            }
            job = this.this$0.alipayCertifyPollJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            FaceContractActivity faceContractActivity = this.this$0;
            launch$default = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(faceContractActivity), null, null, new FaceContractActivity$launchRunAlipayCertifyRequest$1$onError$1(this.this$0, elapsedRealtime, null), 3, null);
            faceContractActivity.alipayCertifyPollJob = launch$default;
            return;
        }
        this.this$0.runAlipayCertifySessionActive = false;
        this.this$0.runAlipayCertifySuccessScheduled = false;
        job2 = this.this$0.alipayCertifyPollJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.this$0.alipayCertifyPollJob = null;
        builder = this.this$0.alipayCertifyQueryDialogBuilder;
        if (builder != null) {
            builder.stopQueryCountDown();
        }
        this.this$0.dismissAlipayCertifyQueryDialog();
        FaceContractActivity faceContractActivity2 = this.this$0;
        Intent putExtra = new Intent().putExtra("checkStatus", false).putExtra("is_finish", true).putExtra("serverCheckStatus", false).putExtra("failureReason", FaceContractFailureReason.PARAMETER_VALIDATION_FAILED.getCode());
        z2 = this.this$0.isUsingAlipayFace;
        Intent putExtra2 = putExtra.putExtra("isAlipayFaceVerify", z2);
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
        boolean z;
        long j;
        Job job;
        Job launch$default;
        z = this.this$0.runAlipayCertifySessionActive;
        if (!z || this.this$0.isFinishing() || this.this$0.isDestroyed()) {
            return;
        }
        Integer valueOf = result != null ? Integer.valueOf(result.getCertifyStatus()) : null;
        if (valueOf != null && valueOf.intValue() == 2) {
            this.this$0.runCertifySuccessDismissAndContinue();
            return;
        }
        if (valueOf == null || valueOf.intValue() != 1) {
            this.this$0.runCertifyEndWithPhotoFallback();
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        j = this.this$0.alipayRunCertifyDeadlineElapsed;
        if (elapsedRealtime >= j) {
            this.this$0.runCertifyEndWithPhotoFallback();
            return;
        }
        job = this.this$0.alipayCertifyPollJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        FaceContractActivity faceContractActivity = this.this$0;
        launch$default = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(faceContractActivity), null, null, new FaceContractActivity$launchRunAlipayCertifyRequest$1$onSuccess$1(this.this$0, elapsedRealtime, null), 3, null);
        faceContractActivity.alipayCertifyPollJob = launch$default;
    }
}
