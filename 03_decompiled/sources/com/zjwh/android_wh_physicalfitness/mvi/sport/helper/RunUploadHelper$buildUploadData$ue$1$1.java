package com.zjwh.android_wh_physicalfitness.mvi.sport.helper;

import android.content.Context;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecord;
import com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataDatabase;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.helper.RunUploadHelper$buildUploadData$ue$1$1", f = "RunUploadHelper.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunUploadHelper$buildUploadData$ue$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ SportRecord $sportRecord;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunUploadHelper$buildUploadData$ue$1$1(Context context, SportRecord sportRecord, Continuation<? super RunUploadHelper$buildUploadData$ue$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$sportRecord = sportRecord;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunUploadHelper$buildUploadData$ue$1$1(this.$context, this.$sportRecord, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RunConsumptionDao runConsumptionDao = RunDataDatabase.INSTANCE.getDatabase(this.$context).runConsumptionDao();
            long timestamp = this.$sportRecord.getTimestamp();
            this.label = 1;
            obj = runConsumptionDao.queryTotalKcal(timestamp, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Integer> continuation) {
        return ((RunUploadHelper$buildUploadData$ue$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
