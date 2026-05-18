package com.zjwh.android_wh_physicalfitness.mvi.run.mode;

import android.content.Context;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecord;
import com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunFaceCheckDatabase;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryPImpl$loadData$1$call$1", f = "RunHistoryPImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryPImpl$loadData$1$call$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.BooleanRef $checkStatus;
    final /* synthetic */ Context $context;
    final /* synthetic */ SportRecord $record;
    int label;
    final /* synthetic */ RunHistoryPImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunHistoryPImpl$loadData$1$call$1(Context context, SportRecord sportRecord, Ref.BooleanRef booleanRef, RunHistoryPImpl runHistoryPImpl, Continuation<? super RunHistoryPImpl$loadData$1$call$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$record = sportRecord;
        this.$checkStatus = booleanRef;
        this.this$0 = runHistoryPImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunHistoryPImpl$loadData$1$call$1(this.$context, this.$record, this.$checkStatus, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List queryRecord$default = RunFaceCheckDao.DefaultImpls.queryRecord$default(RunFaceCheckDatabase.INSTANCE.getDatabase(this.$context).runFaceCheckDao(), 0, this.$record.getTimestamp(), 1, null);
        this.$checkStatus.element = this.$record.getFaceCheck() != 0;
        List list = queryRecord$default;
        this.this$0.getRunHistoryDataEntity().setRunFaceCheck((list == null || list.isEmpty()) ? "" : GsonUtil.getInstance().toJson(queryRecord$default));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunHistoryPImpl$loadData$1$call$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
