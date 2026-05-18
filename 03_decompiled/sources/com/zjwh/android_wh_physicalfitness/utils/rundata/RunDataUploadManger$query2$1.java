package com.zjwh.android_wh_physicalfitness.utils.rundata;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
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
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$query2$1", f = "RunDataUploadManger.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_OUTLET_DROP_FRAME_TYPE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunDataUploadManger$query2$1 extends SuspendLambda implements Function2<FlowCollector<? super RunDataEntity>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $recordId;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunDataUploadManger$query2$1(String str, Continuation<? super RunDataUploadManger$query2$1> continuation) {
        super(2, continuation);
        this.$recordId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        RunDataUploadManger$query2$1 runDataUploadManger$query2$1 = new RunDataUploadManger$query2$1(this.$recordId, continuation);
        runDataUploadManger$query2$1.L$0 = obj;
        return runDataUploadManger$query2$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        RunDataDao videoDao;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            videoDao = RunDataUploadManger.INSTANCE.getVideoDao();
            RunDataEntity queryRecord = videoDao.queryRecord(this.$recordId);
            this.label = 1;
            if (flowCollector.emit(queryRecord, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull FlowCollector<? super RunDataEntity> flowCollector, @Nullable Continuation<? super Unit> continuation) {
        return ((RunDataUploadManger$query2$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
