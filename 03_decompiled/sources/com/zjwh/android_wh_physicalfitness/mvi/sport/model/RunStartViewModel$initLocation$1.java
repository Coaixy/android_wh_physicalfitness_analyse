package com.zjwh.android_wh_physicalfitness.mvi.sport.model;

import com.zjwh.android_wh_physicalfitness.utils.location.LocationData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "locationData", "Lcom/zjwh/android_wh_physicalfitness/utils/location/LocationData;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartViewModel$initLocation$1", f = "RunStartViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunStartViewModel$initLocation$1 extends SuspendLambda implements Function2<LocationData, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RunStartViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunStartViewModel$initLocation$1(RunStartViewModel runStartViewModel, Continuation<? super RunStartViewModel$initLocation$1> continuation) {
        super(2, continuation);
        this.this$0 = runStartViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        RunStartViewModel$initLocation$1 runStartViewModel$initLocation$1 = new RunStartViewModel$initLocation$1(this.this$0, continuation);
        runStartViewModel$initLocation$1.L$0 = obj;
        return runStartViewModel$initLocation$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull LocationData locationData, @Nullable Continuation<? super Unit> continuation) {
        return ((RunStartViewModel$initLocation$1) create(locationData, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LocationData locationData = (LocationData) this.L$0;
        if (locationData != null) {
            this.this$0.handleLocationData(locationData);
        }
        return Unit.INSTANCE;
    }
}
