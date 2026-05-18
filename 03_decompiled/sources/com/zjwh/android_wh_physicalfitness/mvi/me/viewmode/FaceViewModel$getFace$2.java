package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.baiduFace.enetiy.FaceEntity;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/FaceEntity;", q.f, ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.FaceViewModel$getFace$2", f = "FaceViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceViewModel$getFace$2 extends SuspendLambda implements Function3<FlowCollector<? super FaceEntity>, Throwable, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Pair<Boolean, String>, Unit> $onSuccess;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FaceViewModel$getFace$2(Function1<? super Pair<Boolean, String>, Unit> function1, Continuation<? super FaceViewModel$getFace$2> continuation) {
        super(3, continuation);
        this.$onSuccess = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$onSuccess.invoke(new Pair<>(Boxing.boxBoolean(false), "网络请求错误"));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    @Nullable
    public final Object invoke(@NotNull FlowCollector<? super FaceEntity> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
        return new FaceViewModel$getFace$2(this.$onSuccess, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
