package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.content.Context;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecord;
import com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunFaceCheckDatabase;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import java.util.List;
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
import org.xutils.ex.DbException;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.RunFreePImpl$addEntity$1", f = "RunFreePImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunFreePImpl$addEntity$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SportRecord $sportRecord;
    int label;
    final /* synthetic */ RunFreePImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunFreePImpl$addEntity$1(RunFreePImpl runFreePImpl, SportRecord sportRecord, Continuation<? super RunFreePImpl$addEntity$1> continuation) {
        super(2, continuation);
        this.this$0 = runFreePImpl;
        this.$sportRecord = sportRecord;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunFreePImpl$addEntity$1(this.this$0, this.$sportRecord, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        RunFaceCheckDatabase.Companion companion = RunFaceCheckDatabase.INSTANCE;
        Context context = this.this$0.getMContext().get();
        Intrinsics.checkNotNull(context);
        List queryRecord$default = RunFaceCheckDao.DefaultImpls.queryRecord$default(companion.getDatabase(context).runFaceCheckDao(), 0, SportRecordManager.getInstance().getTimestamp(), 1, null);
        List list = queryRecord$default;
        String str = "";
        this.this$0.runDataEntity.setRunFaceCheck((list == null || list.isEmpty()) ? "" : GsonUtil.getInstance().toJson(queryRecord$default));
        RunDataEntity runDataEntity = this.this$0.runDataEntity;
        try {
            str = GsonUtil.getInstance().toJson(this.$sportRecord.getLapsList(Utils.getDb()));
        } catch (DbException unused) {
        }
        runDataEntity.setLaps_json(str);
        RunDataUploadManger.INSTANCE.addUUID(this.this$0.runDataEntity);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunFreePImpl$addEntity$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
