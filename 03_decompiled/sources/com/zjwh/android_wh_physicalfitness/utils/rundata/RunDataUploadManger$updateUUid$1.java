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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$updateUUid$1", f = "RunDataUploadManger.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunDataUploadManger$updateUUid$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $flag;
    final /* synthetic */ String $rrid;
    final /* synthetic */ String $startTime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunDataUploadManger$updateUUid$1(long j, String str, String str2, Continuation<? super RunDataUploadManger$updateUUid$1> continuation) {
        super(2, continuation);
        this.$flag = j;
        this.$rrid = str;
        this.$startTime = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunDataUploadManger$updateUUid$1(this.$flag, this.$rrid, this.$startTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        RunDataDao videoDao;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RunDataUploadManger runDataUploadManger = RunDataUploadManger.INSTANCE;
            long j = this.$flag;
            this.label = 1;
            obj = runDataUploadManger.queryUUID(j, this);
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
        AppExtendKt.log(String.valueOf(runDataEntity));
        if (Intrinsics.areEqual(this.$rrid, "0")) {
            return Unit.INSTANCE;
        }
        if (runDataEntity != null) {
            String str = this.$rrid;
            String str2 = this.$startTime;
            runDataEntity.setRrid(str);
            RunDataUploadManger runDataUploadManger2 = RunDataUploadManger.INSTANCE;
            videoDao = runDataUploadManger2.getVideoDao();
            videoDao.update(runDataEntity);
            AppExtendKt.log(runDataEntity.toString());
            runDataUploadManger2.uploadRecord(str2, runDataEntity);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunDataUploadManger$updateUUid$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
