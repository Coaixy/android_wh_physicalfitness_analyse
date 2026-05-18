package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.baiduFace.enetiy.FaceEntity;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/FaceEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.FaceViewModel$getFace$3", f = "FaceViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceViewModel$getFace$3 extends SuspendLambda implements Function2<FaceEntity, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<String> $imageBase64;
    final /* synthetic */ Function1<Pair<Boolean, String>, Unit> $onSuccess;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FaceViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FaceViewModel$getFace$3(Function1<? super Pair<Boolean, String>, Unit> function1, FaceViewModel faceViewModel, Ref.ObjectRef<String> objectRef, Continuation<? super FaceViewModel$getFace$3> continuation) {
        super(2, continuation);
        this.$onSuccess = function1;
        this.this$0 = faceViewModel;
        this.$imageBase64 = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        FaceViewModel$getFace$3 faceViewModel$getFace$3 = new FaceViewModel$getFace$3(this.$onSuccess, this.this$0, this.$imageBase64, continuation);
        faceViewModel$getFace$3.L$0 = obj;
        return faceViewModel$getFace$3;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@Nullable FaceEntity faceEntity, @Nullable Continuation<? super Unit> continuation) {
        return ((FaceViewModel$getFace$3) create(faceEntity, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Pair<Boolean, String> handleFacialInfo;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        FaceEntity faceEntity = (FaceEntity) this.L$0;
        Function1<Pair<Boolean, String>, Unit> function1 = this.$onSuccess;
        handleFacialInfo = this.this$0.handleFacialInfo(faceEntity, this.$imageBase64.element);
        function1.invoke(handleFacialInfo);
        return Unit.INSTANCE;
    }
}
