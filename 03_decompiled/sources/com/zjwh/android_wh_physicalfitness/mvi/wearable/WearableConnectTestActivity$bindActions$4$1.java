package com.zjwh.android_wh_physicalfitness.mvi.wearable;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.wearable.WearableConnectTestActivity$bindActions$4$1", f = "WearableConnectTestActivity.kt", i = {1}, l = {131, 132}, m = "invokeSuspend", n = {"steps"}, s = {"L$0"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class WearableConnectTestActivity$bindActions$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ WearableConnectTestActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WearableConnectTestActivity$bindActions$4$1(WearableConnectTestActivity wearableConnectTestActivity, Continuation<? super WearableConnectTestActivity$bindActions$4$1> continuation) {
        super(2, continuation);
        this.this$0 = wearableConnectTestActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new WearableConnectTestActivity$bindActions$4$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0070  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2f
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1d
            java.lang.Object r0 = r11.L$0
            java.lang.Long r0 = (java.lang.Long) r0
            kotlin.ResultKt.throwOnFailure(r12)
            kotlin.Result r12 = (kotlin.Result) r12
            java.lang.Object r12 = r12.getValue()
            goto L6a
        L1d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L25:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlin.Result r12 = (kotlin.Result) r12
            java.lang.Object r12 = r12.getValue()
            goto L41
        L2f:
            kotlin.ResultKt.throwOnFailure(r12)
            com.zjwh.android_wh_physicalfitness.mvi.wearable.WearableConnectTestActivity r12 = r11.this$0
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider r12 = r12.getHuaweiProvider()
            r11.label = r3
            java.lang.Object r12 = r12.m858readTodayStepsDeltaIoAF18A(r11)
            if (r12 != r0) goto L41
            return r0
        L41:
            boolean r1 = kotlin.Result.m869isFailureimpl(r12)
            if (r1 == 0) goto L48
            r12 = r4
        L48:
            java.lang.Long r12 = (java.lang.Long) r12
            com.zjwh.android_wh_physicalfitness.mvi.wearable.WearableConnectTestActivity r1 = r11.this$0
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider r5 = r1.getHuaweiProvider()
            long r6 = java.lang.System.currentTimeMillis()
            r8 = 1800000(0x1b7740, double:8.89318E-318)
            long r6 = r6 - r8
            long r8 = java.lang.System.currentTimeMillis()
            r11.L$0 = r12
            r11.label = r2
            r10 = r11
            java.lang.Object r1 = r5.m856readHeartRateSamples0E7RQCE(r6, r8, r10)
            if (r1 != r0) goto L68
            return r0
        L68:
            r0 = r12
            r12 = r1
        L6a:
            boolean r1 = kotlin.Result.m869isFailureimpl(r12)
            if (r1 == 0) goto L71
            r12 = r4
        L71:
            java.util.List r12 = (java.util.List) r12
            if (r12 == 0) goto L8c
            java.util.List r12 = kotlin.collections.CollectionsKt.takeLast(r12, r3)
            if (r12 == 0) goto L8c
            java.lang.Object r12 = kotlin.collections.CollectionsKt.firstOrNull(r12)
            com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample$HeartRate r12 = (com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample.HeartRate) r12
            if (r12 == 0) goto L8c
            int r12 = r12.getBpm()
            java.lang.Integer r12 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r12)
            goto L8d
        L8c:
            r12 = r4
        L8d:
            com.zjwh.android_wh_physicalfitness.mvi.wearable.WearableConnectTestActivity r1 = r11.this$0
            android.widget.TextView r1 = com.zjwh.android_wh_physicalfitness.mvi.wearable.WearableConnectTestActivity.access$getTvReadResult$p(r1)
            if (r1 != 0) goto L9b
            java.lang.String r1 = "tvReadResult"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            goto L9c
        L9b:
            r4 = r1
        L9c:
            java.lang.String r1 = "-"
            if (r0 != 0) goto La1
            r0 = r1
        La1:
            if (r12 != 0) goto La4
            r12 = r1
        La4:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "今日步数汇总(增量): "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = "\n最近心率(BPM): "
            r1.append(r0)
            r1.append(r12)
            java.lang.String r12 = r1.toString()
            r4.setText(r12)
            com.zjwh.android_wh_physicalfitness.mvi.wearable.WearableConnectTestActivity r12 = r11.this$0
            com.zjwh.android_wh_physicalfitness.mvi.wearable.WearableConnectTestActivity.access$renderStatus(r12)
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.wearable.WearableConnectTestActivity$bindActions$4$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((WearableConnectTestActivity$bindActions$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
