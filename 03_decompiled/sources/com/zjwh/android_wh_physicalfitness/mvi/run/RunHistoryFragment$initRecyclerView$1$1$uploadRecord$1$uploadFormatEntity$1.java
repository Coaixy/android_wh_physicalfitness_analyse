package com.zjwh.android_wh_physicalfitness.mvi.run;

import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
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
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a$\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0001*\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Triple;", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "Lkotlin/Pair;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1$uploadFormatEntity$1", f = "RunHistoryFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1$uploadFormatEntity$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Triple<? extends UploadFormatEntity, ? extends Pair<? extends Boolean, ? extends Boolean>, ? extends Integer>>, Object> {
    final /* synthetic */ int $recordId;
    int label;
    final /* synthetic */ RunHistoryFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1$uploadFormatEntity$1(RunHistoryFragment runHistoryFragment, int i, Continuation<? super RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1$uploadFormatEntity$1> continuation) {
        super(2, continuation);
        this.this$0 = runHistoryFragment;
        this.$recordId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1$uploadFormatEntity$1(this.this$0, this.$recordId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Triple<? extends UploadFormatEntity, ? extends Pair<? extends Boolean, ? extends Boolean>, ? extends Integer>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Triple<? extends UploadFormatEntity, Pair<Boolean, Boolean>, Integer>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.getMPresenter().getSportRecord(this.$recordId);
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Triple<? extends UploadFormatEntity, Pair<Boolean, Boolean>, Integer>> continuation) {
        return ((RunHistoryFragment$initRecyclerView$1$1$uploadRecord$1$uploadFormatEntity$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
