package com.zjwh.android_wh_physicalfitness.utils.rundata;

import android.content.Context;
import com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunConsumptionEntity;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.rundata.RunConsumptionRecorder$getLastConsumptionState$2", f = "RunConsumptionRecorder.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunConsumptionRecorder$getLastConsumptionState$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Long, ? extends Integer>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ long $sessionTimestamp;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunConsumptionRecorder$getLastConsumptionState$2(long j, Context context, Continuation<? super RunConsumptionRecorder$getLastConsumptionState$2> continuation) {
        super(2, continuation);
        this.$sessionTimestamp = j;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunConsumptionRecorder$getLastConsumptionState$2(this.$sessionTimestamp, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Long, ? extends Integer>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<Long, Integer>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Pair pair;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$sessionTimestamp == 0) {
                return TuplesKt.to(Boxing.boxLong(0L), Boxing.boxInt(0));
            }
            RunConsumptionDao runConsumptionDao = RunDataDatabase.INSTANCE.getDatabase(this.$context).runConsumptionDao();
            long j = this.$sessionTimestamp;
            this.label = 1;
            obj = runConsumptionDao.getLastSegment(j, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        RunConsumptionEntity runConsumptionEntity = (RunConsumptionEntity) obj;
        return (runConsumptionEntity == null || (pair = TuplesKt.to(Boxing.boxLong(runConsumptionEntity.getSegmentStartSec() + ((long) 10)), Boxing.boxInt(runConsumptionEntity.getTotalKcal()))) == null) ? TuplesKt.to(Boxing.boxLong(0L), Boxing.boxInt(0)) : pair;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Pair<Long, Integer>> continuation) {
        return ((RunConsumptionRecorder$getLastConsumptionState$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
