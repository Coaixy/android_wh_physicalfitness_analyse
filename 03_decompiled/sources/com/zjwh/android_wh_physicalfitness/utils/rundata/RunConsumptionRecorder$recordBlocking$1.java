package com.zjwh.android_wh_physicalfitness.utils.rundata;

import android.content.Context;
import com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunConsumptionEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.rundata.RunConsumptionRecorder$recordBlocking$1", f = "RunConsumptionRecorder.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunConsumptionRecorder$recordBlocking$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $deltaKcal;
    final /* synthetic */ long $segmentStartSec;
    final /* synthetic */ long $sessionTimestamp;
    final /* synthetic */ int $totalKcal;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunConsumptionRecorder$recordBlocking$1(Context context, long j, long j2, int i, int i2, Continuation<? super RunConsumptionRecorder$recordBlocking$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$sessionTimestamp = j;
        this.$segmentStartSec = j2;
        this.$deltaKcal = i;
        this.$totalKcal = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunConsumptionRecorder$recordBlocking$1(this.$context, this.$sessionTimestamp, this.$segmentStartSec, this.$deltaKcal, this.$totalKcal, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RunConsumptionDao runConsumptionDao = RunDataDatabase.INSTANCE.getDatabase(this.$context).runConsumptionDao();
                RunConsumptionEntity runConsumptionEntity = new RunConsumptionEntity(this.$sessionTimestamp, this.$segmentStartSec, this.$deltaKcal, this.$totalKcal, 0L, 16, null);
                this.label = 1;
                if (runConsumptionDao.insert(runConsumptionEntity, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunConsumptionRecorder$recordBlocking$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
