package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.zjwh.android_wh_physicalfitness.entity.PointJsonEntity;
import com.zjwh.android_wh_physicalfitness.entity.database.AnalysisStateDB;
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

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/zjwh/android_wh_physicalfitness/mvi/run/CreditRunContract$IView;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml$addEntity$2", f = "CreditRunPIml.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CreditRunPIml$addEntity$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<AnalysisStateDB> $list;
    final /* synthetic */ PointJsonEntity $pointJsonEntity;
    final /* synthetic */ SportRecord $sportRecord;
    int label;
    final /* synthetic */ CreditRunPIml<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreditRunPIml$addEntity$2(CreditRunPIml<T> creditRunPIml, PointJsonEntity pointJsonEntity, List<AnalysisStateDB> list, SportRecord sportRecord, Continuation<? super CreditRunPIml$addEntity$2> continuation) {
        super(2, continuation);
        this.this$0 = creditRunPIml;
        this.$pointJsonEntity = pointJsonEntity;
        this.$list = list;
        this.$sportRecord = sportRecord;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CreditRunPIml$addEntity$2(this.this$0, this.$pointJsonEntity, this.$list, this.$sportRecord, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String str;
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
        String str2 = "";
        this.this$0.runDataEntity.setRunFaceCheck((list == null || list.isEmpty()) ? "" : GsonUtil.getInstance().toJson(queryRecord$default));
        RunDataEntity runDataEntity = this.this$0.runDataEntity;
        String json = GsonUtil.getInstance().toJson(this.$pointJsonEntity);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        runDataEntity.setFixed_point_json(json);
        RunDataEntity runDataEntity2 = this.this$0.runDataEntity;
        List<AnalysisStateDB> list2 = this.$list;
        if (list2 == null || list2.isEmpty()) {
            str = "";
        } else {
            str = GsonUtil.getInstance().toJson(this.$list);
            Intrinsics.checkNotNullExpressionValue(str, "toJson(...)");
        }
        runDataEntity2.setSegment_json(str);
        RunDataEntity runDataEntity3 = this.this$0.runDataEntity;
        try {
            str2 = GsonUtil.getInstance().toJson(this.$sportRecord.getLapsList(Utils.getDb()));
        } catch (DbException unused) {
        }
        runDataEntity3.setLaps_json(str2);
        RunDataUploadManger.INSTANCE.addUUID(this.this$0.runDataEntity);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((CreditRunPIml$addEntity$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
