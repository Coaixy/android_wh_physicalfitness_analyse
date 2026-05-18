package com.zjwh.android_wh_physicalfitness.mvi.run;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract;
import com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1", f = "RunHistoryFragment.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $flag;
    final /* synthetic */ int $recordId;
    int label;
    final /* synthetic */ RunHistoryFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1(RunHistoryFragment runHistoryFragment, long j, int i, Continuation<? super RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1> continuation) {
        super(2, continuation);
        this.this$0 = runHistoryFragment;
        this.$flag = j;
        this.$recordId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1(this.this$0, this.$flag, this.$recordId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        UploadRecordContract.IPresenter iPresenter;
        Pair pair;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1$uploadFormatEntity$1 runHistoryFragment$initRecyclerView$1$1$uploadRecord$1$uploadFormatEntity$1 = new RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1$uploadFormatEntity$1(this.this$0, this.$recordId, null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, runHistoryFragment$initRecyclerView$1$1$uploadRecord$1$uploadFormatEntity$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        final Triple triple = (Triple) obj;
        if (triple == null || (pair = (Pair) triple.getSecond()) == null || ((Boolean) pair.getFirst()).booleanValue()) {
            iPresenter = this.this$0.mSavePresenter;
            if (iPresenter != null) {
                iPresenter.uploadRecord(triple != null ? (UploadFormatEntity) triple.getFirst() : null, this.$flag);
            }
        } else {
            FaceContractActivity.Companion companion = FaceContractActivity.INSTANCE;
            FragmentActivity requireActivity = this.this$0.requireActivity();
            Intrinsics.checkNotNull(requireActivity, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.common.BaseActivity<*>");
            BaseActivity<?> baseActivity = (BaseActivity) requireActivity;
            int intValue = ((Number) triple.getThird()).intValue();
            final RunHistoryFragment runHistoryFragment = this.this$0;
            final long j = this.$flag;
            companion.start(baseActivity, 3, intValue, false, false, new FaceContractActivity.OnFaceContractListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1.1
                @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                public void onContinue(@NotNull String str, boolean z, boolean z2, int i2, boolean z3, boolean z4, @Nullable String str2) {
                    FaceContractActivity.OnFaceContractListener.DefaultImpls.onContinue(this, str, z, z2, i2, z3, z4, str2);
                }

                @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                public void onError(boolean isContinue, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
                    UploadFormatEntity first;
                    UploadRecordContract.IPresenter iPresenter2;
                    UploadFormatEntity first2 = triple.getFirst();
                    Integer valueOf = first2 != null ? Integer.valueOf(first2.getFaceCheck()) : null;
                    if ((valueOf == null || valueOf.intValue() != 2) && (first = triple.getFirst()) != null) {
                        first.setFaceCheck(2);
                    }
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(runHistoryFragment), Dispatchers.getIO(), null, new RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1$1$onError$1(runHistoryFragment, j, triple, failureReason, serverCheckStatus, isAlipayFaceVerify, alipayUuid, null), 2, null);
                    AppExtendKt.log("数据上传");
                    iPresenter2 = runHistoryFragment.mSavePresenter;
                    if (iPresenter2 != null) {
                        iPresenter2.uploadRecord(triple.getFirst(), j);
                    }
                }

                @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                public void onNetworkError(int i2, boolean z, boolean z2, @Nullable String str) {
                    FaceContractActivity.OnFaceContractListener.DefaultImpls.onNetworkError(this, i2, z, z2, str);
                }

                @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                public void onSuccess(@NotNull String imageUrl, boolean checkStatus, boolean isFinish, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
                    UploadRecordContract.IPresenter iPresenter2;
                    UploadFormatEntity first;
                    Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                    UploadFormatEntity first2 = triple.getFirst();
                    AppExtendKt.log("查看数据是否存在 原始的faceCheck " + (first2 != null ? Integer.valueOf(first2.getFaceCheck()) : null) + PPSLabelView.Code + checkStatus);
                    int i2 = 1;
                    if (triple.getSecond().getSecond().booleanValue() && (first = triple.getFirst()) != null) {
                        first.setFaceCheck(checkStatus ? 1 : 2);
                    }
                    UploadFormatEntity first3 = triple.getFirst();
                    AppExtendKt.log("查看数据是否存在 修改后的faceCheck " + (first3 != null ? Integer.valueOf(first3.getFaceCheck()) : null) + PPSLabelView.Code + checkStatus);
                    UploadFormatEntity first4 = triple.getFirst();
                    Intrinsics.checkNotNull(first4);
                    UploadFormatEntity uploadFormatEntity = first4;
                    UploadFormatEntity first5 = triple.getFirst();
                    Intrinsics.checkNotNull(first5);
                    if (first5.getFaceCheck() != 2) {
                        UploadFormatEntity first6 = triple.getFirst();
                        Intrinsics.checkNotNull(first6);
                        i2 = first6.getStatus();
                    }
                    uploadFormatEntity.setStatus(i2);
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(runHistoryFragment), Dispatchers.getIO(), null, new RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1$1$onSuccess$1(runHistoryFragment, j, imageUrl, triple, checkStatus, failureReason, serverCheckStatus, isAlipayFaceVerify, alipayUuid, null), 2, null);
                    AppExtendKt.log("数据上传");
                    iPresenter2 = runHistoryFragment.mSavePresenter;
                    if (iPresenter2 != null) {
                        iPresenter2.uploadRecord(triple.getFirst(), j);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
