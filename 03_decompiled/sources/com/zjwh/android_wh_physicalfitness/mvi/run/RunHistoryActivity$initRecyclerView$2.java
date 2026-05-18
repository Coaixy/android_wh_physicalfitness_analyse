package com.zjwh.android_wh_physicalfitness.mvi.run;

import androidx.lifecycle.LifecycleOwnerKt;
import com.zjwh.android_wh_physicalfitness.adapter.RunHistoryAdapter;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryContract;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl;
import com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/run/RunHistoryActivity$initRecyclerView$2", "Lcom/zjwh/android_wh_physicalfitness/adapter/RunHistoryAdapter$OnUploadListener;", "uploadRecord", "", "recordId", "", "flag", "", "position", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryActivity$initRecyclerView$2 implements RunHistoryAdapter.OnUploadListener {
    final /* synthetic */ RunHistoryActivity this$0;

    public RunHistoryActivity$initRecyclerView$2(RunHistoryActivity runHistoryActivity) {
        this.this$0 = runHistoryActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.adapter.RunHistoryAdapter.OnUploadListener
    public void uploadRecord(int recordId, final long flag, int position) {
        UploadRecordContract.IPresenter iPresenter;
        RunHistoryContract.IPresenter iPresenter2;
        UploadRecordContract.IPresenter iPresenter3;
        Pair<Boolean, Boolean> second;
        this.this$0.mUploadPosition = position;
        iPresenter = this.this$0.mSavePresenter;
        if (iPresenter == null) {
            RunHistoryActivity runHistoryActivity = this.this$0;
            runHistoryActivity.mSavePresenter = new UploadRecordPImpl(runHistoryActivity, runHistoryActivity);
        }
        iPresenter2 = this.this$0.mPresenter;
        if (iPresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            iPresenter2 = null;
        }
        final Triple<UploadFormatEntity, Pair<Boolean, Boolean>, Integer> sportRecord = iPresenter2.getSportRecord(recordId);
        if (sportRecord != null && (second = sportRecord.getSecond()) != null && !second.getFirst().booleanValue()) {
            FaceContractActivity.Companion companion = FaceContractActivity.INSTANCE;
            final RunHistoryActivity runHistoryActivity2 = this.this$0;
            companion.start(runHistoryActivity2, 3, 0, true, true, new FaceContractActivity.OnFaceContractListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryActivity$initRecyclerView$2$uploadRecord$1
                @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                public void onContinue(@NotNull String str, boolean z, boolean z2, int i, boolean z3, boolean z4, @Nullable String str2) {
                    FaceContractActivity.OnFaceContractListener.DefaultImpls.onContinue(this, str, z, z2, i, z3, z4, str2);
                }

                @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                public void onError(boolean z, int i, boolean z2, boolean z3, @Nullable String str) {
                    FaceContractActivity.OnFaceContractListener.DefaultImpls.onError(this, z, i, z2, z3, str);
                }

                @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                public void onNetworkError(int i, boolean z, boolean z2, @Nullable String str) {
                    FaceContractActivity.OnFaceContractListener.DefaultImpls.onNetworkError(this, i, z, z2, str);
                }

                @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                public void onSuccess(@NotNull String imageUrl, boolean checkStatus, boolean isFinish, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
                    UploadRecordContract.IPresenter iPresenter4;
                    UploadFormatEntity first;
                    Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                    int i = 1;
                    if (sportRecord.getSecond().getSecond().booleanValue() && (first = sportRecord.getFirst()) != null) {
                        first.setFaceCheck(checkStatus ? 1 : 2);
                    }
                    UploadFormatEntity first2 = sportRecord.getFirst();
                    Intrinsics.checkNotNull(first2);
                    UploadFormatEntity uploadFormatEntity = first2;
                    UploadFormatEntity first3 = sportRecord.getFirst();
                    Intrinsics.checkNotNull(first3);
                    if (first3.getFaceCheck() != 2) {
                        UploadFormatEntity first4 = sportRecord.getFirst();
                        Intrinsics.checkNotNull(first4);
                        i = first4.getStatus();
                    }
                    uploadFormatEntity.setStatus(i);
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(runHistoryActivity2), Dispatchers.getIO(), null, new RunHistoryActivity$initRecyclerView$2$uploadRecord$1$onSuccess$1(runHistoryActivity2, flag, imageUrl, sportRecord, checkStatus, failureReason, serverCheckStatus, isAlipayFaceVerify, alipayUuid, null), 2, null);
                    iPresenter4 = runHistoryActivity2.mSavePresenter;
                    if (iPresenter4 != null) {
                        iPresenter4.uploadRecord(sportRecord.getFirst(), flag);
                    }
                }
            });
        } else {
            iPresenter3 = this.this$0.mSavePresenter;
            if (iPresenter3 != null) {
                iPresenter3.uploadRecord(sportRecord != null ? sportRecord.getFirst() : null, flag);
            }
        }
    }
}
