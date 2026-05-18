package com.zjwh.android_wh_physicalfitness.utils.rundata;

import com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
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
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$addUUID$1", f = "RunDataUploadManger.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunDataUploadManger$addUUID$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RunDataEntity $recordEntity;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunDataUploadManger$addUUID$1(RunDataEntity runDataEntity, Continuation<? super RunDataUploadManger$addUUID$1> continuation) {
        super(2, continuation);
        this.$recordEntity = runDataEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunDataUploadManger$addUUID$1(this.$recordEntity, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        RunDataDao videoDao;
        RunDataDao videoDao2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RunDataUploadManger runDataUploadManger = RunDataUploadManger.INSTANCE;
            videoDao = runDataUploadManger.getVideoDao();
            if (videoDao.queryTime(this.$recordEntity.getTimestamp()) != null) {
                return Unit.INSTANCE;
            }
            videoDao2 = runDataUploadManger.getVideoDao();
            videoDao2.addRecord(this.$recordEntity);
            long timestamp = this.$recordEntity.getTimestamp();
            this.label = 1;
            obj = runDataUploadManger.queryUUID(timestamp, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        RunDataEntity runDataEntity = (RunDataEntity) obj;
        AppExtendKt.log("-------查询记录 " + (runDataEntity != null ? runDataEntity.getFixed_point_json() : null) + "------");
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunDataUploadManger$addUUID$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
