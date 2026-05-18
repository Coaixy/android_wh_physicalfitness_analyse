package com.zjwh.android_wh_physicalfitness.utils.rundata;

import com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$queryUUID$4", f = "RunDataUploadManger.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunDataUploadManger$queryUUID$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RunDataEntity>, Object> {
    final /* synthetic */ long $recordId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunDataUploadManger$queryUUID$4(long j, Continuation<? super RunDataUploadManger$queryUUID$4> continuation) {
        super(2, continuation);
        this.$recordId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunDataUploadManger$queryUUID$4(this.$recordId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        RunDataDao videoDao;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        videoDao = RunDataUploadManger.INSTANCE.getVideoDao();
        return videoDao.queryTime(this.$recordId);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super RunDataEntity> continuation) {
        return ((RunDataUploadManger$queryUUID$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
