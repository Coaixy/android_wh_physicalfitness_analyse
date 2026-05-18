package com.zjwh.android_wh_physicalfitness.wearable.provider.huawei;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider", f = "HuaweiWearableProvider.kt", i = {}, l = {130}, m = "readTodayStepsDelta-IoAF18A", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HuaweiWearableProvider$readTodayStepsDelta$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HuaweiWearableProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HuaweiWearableProvider$readTodayStepsDelta$1(HuaweiWearableProvider huaweiWearableProvider, Continuation<? super HuaweiWearableProvider$readTodayStepsDelta$1> continuation) {
        super(continuation);
        this.this$0 = huaweiWearableProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m858readTodayStepsDeltaIoAF18A = this.this$0.m858readTodayStepsDeltaIoAF18A(this);
        return m858readTodayStepsDeltaIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? m858readTodayStepsDeltaIoAF18A : Result.m862boximpl(m858readTodayStepsDeltaIoAF18A);
    }
}
