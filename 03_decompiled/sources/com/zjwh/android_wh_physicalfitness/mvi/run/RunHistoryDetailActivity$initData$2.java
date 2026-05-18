package com.zjwh.android_wh_physicalfitness.mvi.run;

import androidx.lifecycle.LifecycleOwnerKt;
import com.cdo.oaps.ad.Launcher;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailActivity$initData$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ RunHistoryDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunHistoryDetailActivity$initData$2(RunHistoryDetailActivity runHistoryDetailActivity) {
        super(0);
        this.this$0 = runHistoryDetailActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        if (this.this$0.getPresenter().hasUploadRecord()) {
            this.this$0.share();
            return;
        }
        if (this.this$0.getPresenter().getIsCheckStatus()) {
            this.this$0.getPresenter().uploadRecord();
            return;
        }
        FaceContractActivity.Companion companion = FaceContractActivity.INSTANCE;
        RunHistoryDetailActivity runHistoryDetailActivity = this.this$0;
        int faceTime = runHistoryDetailActivity.getPresenter().getFaceTime();
        final RunHistoryDetailActivity runHistoryDetailActivity2 = this.this$0;
        companion.start(runHistoryDetailActivity, 3, faceTime, false, false, new FaceContractActivity.OnFaceContractListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$initData$2.1
            @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
            public void onContinue(@NotNull String str, boolean z, boolean z2, int i, boolean z3, boolean z4, @Nullable String str2) {
                FaceContractActivity.OnFaceContractListener.DefaultImpls.onContinue(this, str, z, z2, i, z3, z4, str2);
            }

            @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
            public void onError(boolean isContinue, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
                if (RunHistoryDetailActivity.this.getPresenter().getRunHistoryDetailBean().getFaceCheck() != 2) {
                    RunHistoryDetailActivity.this.getPresenter().getRunHistoryDetailBean().setFaceCheck(2);
                }
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(RunHistoryDetailActivity.this), Dispatchers.getIO(), null, new RunHistoryDetailActivity$initData$2$1$onError$2(RunHistoryDetailActivity.this, failureReason, serverCheckStatus, isAlipayFaceVerify, alipayUuid, null), 2, null);
                RunHistoryDetailActivity.this.getPresenter().uploadRecord();
            }

            @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
            public void onNetworkError(int i, boolean z, boolean z2, @Nullable String str) {
                FaceContractActivity.OnFaceContractListener.DefaultImpls.onNetworkError(this, i, z, z2, str);
            }

            @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
            public void onSuccess(@NotNull String imageUrl, boolean checkStatus, boolean isFinish, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
                Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                AppExtendKt.log("查看数据是否存在 原始的faceCheck " + RunHistoryDetailActivity.this.getPresenter().getRunHistoryDetailBean().getFaceCheck() + PPSLabelView.Code + checkStatus);
                if (RunHistoryDetailActivity.this.getPresenter().getIsRunFaceCheck()) {
                    RunHistoryDetailActivity.this.getPresenter().getRunHistoryDetailBean().setFaceCheck(checkStatus ? 1 : 2);
                    AppExtendKt.log("查看数据是否存在 修改后的faceCheck " + RunHistoryDetailActivity.this.getPresenter().getRunHistoryDetailBean() + PPSLabelView.Code + checkStatus);
                }
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(RunHistoryDetailActivity.this), Dispatchers.getIO(), null, new RunHistoryDetailActivity$initData$2$1$onSuccess$2(RunHistoryDetailActivity.this, imageUrl, checkStatus, failureReason, serverCheckStatus, isAlipayFaceVerify, alipayUuid, null), 2, null);
                AppExtendKt.log("数据上传");
                RunHistoryDetailActivity.this.getPresenter().uploadRecord();
            }
        });
    }
}
