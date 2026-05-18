package com.zjwh.android_wh_physicalfitness.utils.rundata;

import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecord;
import com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunFaceCheckEntity;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.DbManager;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$addFaceCheckDataAndUpload$1", f = "RunSportUploadManger.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nRunSportUploadManger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunSportUploadManger.kt\ncom/zjwh/android_wh_physicalfitness/utils/rundata/RunSportUploadManger$addFaceCheckDataAndUpload$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,812:1\n350#2,7:813\n*S KotlinDebug\n*F\n+ 1 RunSportUploadManger.kt\ncom/zjwh/android_wh_physicalfitness/utils/rundata/RunSportUploadManger$addFaceCheckDataAndUpload$1\n*L\n150#1:813,7\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunSportUploadManger$addFaceCheckDataAndUpload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RunFaceCheckEntity $faceCheckData;
    final /* synthetic */ Function0<Unit> $onUploadComplete;
    final /* synthetic */ SportRecord $sportRecord;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunSportUploadManger$addFaceCheckDataAndUpload$1(SportRecord sportRecord, RunFaceCheckEntity runFaceCheckEntity, Function0<Unit> function0, Continuation<? super RunSportUploadManger$addFaceCheckDataAndUpload$1> continuation) {
        super(2, continuation);
        this.$sportRecord = sportRecord;
        this.$faceCheckData = runFaceCheckEntity;
        this.$onUploadComplete = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunSportUploadManger$addFaceCheckDataAndUpload$1(this.$sportRecord, this.$faceCheckData, this.$onUploadComplete, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        DbManager dbManager;
        ArrayList arrayList;
        Object upload;
        ArrayList arrayList2;
        RunFaceCheckEntity copy;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SportRecord sportRecord = this.$sportRecord;
                dbManager = RunSportUploadManger.dbManger;
                List<MyLocation> locList = sportRecord.getLocList(dbManager);
                if (locList != null && locList.size() > 0) {
                    MyLocation myLocation = locList.get(locList.size() - 1);
                    Intrinsics.checkNotNullExpressionValue(myLocation, "get(...)");
                    RunFaceCheckDao runFaceCheckDao = RunFaceCheckDatabase.INSTANCE.getDatabase(MyApplication.INSTANCE.getMInstance()).runFaceCheckDao();
                    copy = r5.copy((r32 & 1) != 0 ? r5.runRecordId : 0, (r32 & 2) != 0 ? r5.flag : 0L, (r32 & 4) != 0 ? r5.imageUrl : null, (r32 & 8) != 0 ? r5.timestamp : 0L, (r32 & 16) != 0 ? r5.distance : (float) myLocation.getTotalDis(), (r32 & 32) != 0 ? r5.message : null, (r32 & 64) != 0 ? r5.checkStatus : false, (r32 & 128) != 0 ? r5.userId : 0, (r32 & 256) != 0 ? r5.type : 0, (r32 & 512) != 0 ? r5.failureReason : 0, (r32 & 1024) != 0 ? r5.serverCheckStatus : false, (r32 & 2048) != 0 ? r5.verifyType : 0, (r32 & 4096) != 0 ? this.$faceCheckData.uuid : null);
                    runFaceCheckDao.addRecord(copy);
                }
                arrayList = RunSportUploadManger.sportRecordList;
                SportRecord sportRecord2 = this.$sportRecord;
                Iterator it = arrayList.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    if (((SportRecord) ((Pair) it.next()).getFirst()).getId() == sportRecord2.getId()) {
                        break;
                    }
                    i2++;
                }
                if (i2 != -1) {
                    arrayList2 = RunSportUploadManger.sportRecordList;
                    arrayList2.set(i2, new Pair(this.$sportRecord, Boxing.boxBoolean(false)));
                }
                RunSportUploadManger runSportUploadManger = RunSportUploadManger.INSTANCE;
                this.label = 1;
                upload = runSportUploadManger.getUpload(this);
                if (upload == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Function0<Unit> function0 = this.$onUploadComplete;
            if (function0 != null) {
                function0.invoke();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("RunSportUploadManger", "添加扫脸数据失败: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunSportUploadManger$addFaceCheckDataAndUpload$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
