package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.content.Intent;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$scheduleAlipayPreRunPollTimeoutIfNeeded$1", f = "FaceContractActivity.kt", i = {}, l = {483}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceContractActivity$scheduleAlipayPreRunPollTimeoutIfNeeded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ FaceContractActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceContractActivity$scheduleAlipayPreRunPollTimeoutIfNeeded$1(FaceContractActivity faceContractActivity, Continuation<? super FaceContractActivity$scheduleAlipayPreRunPollTimeoutIfNeeded$1> continuation) {
        super(2, continuation);
        this.this$0 = faceContractActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FaceContractActivity$scheduleAlipayPreRunPollTimeoutIfNeeded$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Job job;
        boolean z;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(30000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
            return Unit.INSTANCE;
        }
        job = this.this$0.alipayCertifyPollJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.this$0.alipayCertifyPollJob = null;
        this.this$0.dismissLoadingDialog();
        FaceContractActivity faceContractActivity = this.this$0;
        Intent putExtra = new Intent().putExtra("checkStatus", false).putExtra("is_finish", true).putExtra("serverCheckStatus", false).putExtra("failureReason", FaceContractFailureReason.PRE_RUN_ALIPAY_CERTIFY_POLL_TIMEOUT.getCode());
        z = this.this$0.isUsingAlipayFace;
        Intent putExtra2 = putExtra.putExtra("isAlipayFaceVerify", z);
        str = this.this$0.alipayUuid;
        faceContractActivity.setResult(-1, putExtra2.putExtra("alipayUuid", str));
        this.this$0.finish();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((FaceContractActivity$scheduleAlipayPreRunPollTimeoutIfNeeded$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
