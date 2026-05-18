package com.zjwh.android_wh_physicalfitness.utils.rundata;

import androidx.lifecycle.MutableLiveData;
import com.amap.api.col.p0003nsl.nt;
import com.cdo.oaps.ad.Launcher;
import com.huawei.hms.actions.SearchIntents;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u001bH\u0002J\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u0019J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0019J\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010\u001fJ$\u0010 \u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0014\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00150\"J\u0016\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0086@¢\u0006\u0002\u0010$J\u0018\u0010%\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010&J \u0010%\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010'J$\u0010(\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u001b2\u0014\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00150\"J\u000e\u0010)\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005J\u0016\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0019J\u0016\u0010,\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020\u0019J\u001e\u0010.\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020\u0019Jl\u00100\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00192\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00150\"28\u00102\u001a4\u0012\u0013\u0012\u001104¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u001503J\u0018\u00109\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\"\u0010:\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u00072\b\b\u0002\u0010<\u001a\u00020\u0007H\u0002J\u0016\u0010=\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0005JM\u0010>\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00052\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00150\"2!\u00102\u001a\u001d\u0012\u0013\u0012\u001104¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020\u00150\"R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006?"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunDataUploadManger;", "", "()V", "allTask", "", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "isUploading", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "uploadSuccessListener", "Landroidx/lifecycle/MutableLiveData;", "getUploadSuccessListener", "()Landroidx/lifecycle/MutableLiveData;", "videoDao", "Lcom/zjwh/android_wh_physicalfitness/entity/room/RunDataDao;", "getVideoDao", "()Lcom/zjwh/android_wh_physicalfitness/entity/room/RunDataDao;", "videoDao$delegate", "Lkotlin/Lazy;", "addUUID", "", "recordEntity", Launcher.Method.DELETE_CALLBACK, "recordId", "", "delete2", "", "getSpecificPageData", "uid", SearchIntents.EXTRA_QUERY, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "query2", "rundata", "Lkotlin/Function1;", "queryAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryUUID", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryUUID2", "update", "flag", Constant.MAP_KEY_UUID, "updateRRid", "rrid", "updateUUid", "startTime", "updateUUidV2", "success", "failure", "Lkotlin/Function2;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult$Error;", "Lkotlin/ParameterName;", "name", nt.h, "run", "uploadAliOSS", "uploadComplete", "isUploadSuccess", "isDelete", "uploadRecord", "uploadUUID", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunDataUploadManger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunDataUploadManger.kt\ncom/zjwh/android_wh_physicalfitness/utils/rundata/RunDataUploadManger\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,334:1\n1747#2,3:335\n*S KotlinDebug\n*F\n+ 1 RunDataUploadManger.kt\ncom/zjwh/android_wh_physicalfitness/utils/rundata/RunDataUploadManger\n*L\n49#1:335,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunDataUploadManger {

    @Nullable
    private static List<RunDataEntity> allTask;
    private static boolean isUploading;

    @NotNull
    public static final RunDataUploadManger INSTANCE = new RunDataUploadManger();

    @NotNull
    private static final MutableLiveData<RunDataEntity> uploadSuccessListener = new MutableLiveData<>();

    /* renamed from: videoDao$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy videoDao = LazyKt.lazy(new Function0<RunDataDao>() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$videoDao$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RunDataDao invoke() {
            return RunDataDatabase.INSTANCE.getDatabase(MyApplication.INSTANCE.getMInstance()).videoRecordDao();
        }
    });

    @NotNull
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));

    private RunDataUploadManger() {
    }

    private final void delete(String recordId) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new RunDataUploadManger$delete$1(recordId, null), 3, null);
    }

    private final void delete2(long recordId) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new RunDataUploadManger$delete2$1(recordId, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RunDataDao getVideoDao() {
        return (RunDataDao) videoDao.getValue();
    }

    private final void uploadAliOSS(String startTime, RunDataEntity recordEntity) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new RunDataUploadManger$uploadAliOSS$1(startTime, recordEntity, null), 3, null);
    }

    private final void uploadComplete(RunDataEntity recordEntity, boolean isUploadSuccess, boolean isDelete) {
        if (isDelete) {
            delete(recordEntity.getRrid());
        } else if (!isUploadSuccess) {
            update(recordEntity);
        } else if (StringsKt.contains$default((CharSequence) recordEntity.getType(), (CharSequence) "run", false, 2, (Object) null)) {
            delete(recordEntity.getRrid());
        } else {
            delete2(recordEntity.getTimestamp());
        }
        recordEntity.setUploadSuccess(!isDelete && isUploadSuccess);
        uploadSuccessListener.postValue(recordEntity);
        isUploading = false;
    }

    public static /* synthetic */ void uploadComplete$default(RunDataUploadManger runDataUploadManger, RunDataEntity runDataEntity, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        runDataUploadManger.uploadComplete(runDataEntity, z, z2);
    }

    public final void addUUID(@NotNull RunDataEntity recordEntity) {
        Intrinsics.checkNotNullParameter(recordEntity, "recordEntity");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new RunDataUploadManger$addUUID$1(recordEntity, null), 3, null);
    }

    @Nullable
    public final List<RunDataEntity> getSpecificPageData(@NotNull String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return RunDataDao.DefaultImpls.getSpecificPageData$default(getVideoDao(), uid, 2, 0, false, 8, null);
    }

    @NotNull
    public final MutableLiveData<RunDataEntity> getUploadSuccessListener() {
        return uploadSuccessListener;
    }

    public final boolean isUploading(@NotNull String recordId) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        List<RunDataEntity> list = allTask;
        if (list == null) {
            return false;
        }
        List<RunDataEntity> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((RunDataEntity) it.next()).getRrid(), recordId)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final Object query(@NotNull String str, @NotNull Continuation<? super RunDataEntity> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new RunDataUploadManger$query$2(str, null), continuation);
    }

    public final void query2(@NotNull String recordId, @NotNull final Function1<? super RunDataEntity, Unit> rundata) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        Intrinsics.checkNotNullParameter(rundata, "rundata");
        AppExtendKt.collectEx(FlowKt.flow(new RunDataUploadManger$query2$1(recordId, null)), new Function1<RunDataEntity, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$query2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RunDataEntity runDataEntity) {
                invoke2(runDataEntity);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable RunDataEntity runDataEntity) {
                rundata.invoke(runDataEntity);
            }
        });
    }

    @Nullable
    public final Object queryAll(@NotNull Continuation<? super List<RunDataEntity>> continuation) {
        return getVideoDao().queryAllRecorder(continuation);
    }

    @Nullable
    public final Object queryUUID(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super RunDataEntity> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new RunDataUploadManger$queryUUID$2(str, str2, new Ref.ObjectRef(), null), continuation);
    }

    public final void queryUUID2(long recordId, @NotNull final Function1<? super RunDataEntity, Unit> rundata) {
        Intrinsics.checkNotNullParameter(rundata, "rundata");
        AppExtendKt.collectEx(FlowKt.flow(new RunDataUploadManger$queryUUID2$1(recordId, null)), new Function1<RunDataEntity, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$queryUUID2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RunDataEntity runDataEntity) {
                invoke2(runDataEntity);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable RunDataEntity runDataEntity) {
                rundata.invoke(runDataEntity);
            }
        });
    }

    public final void update(@NotNull RunDataEntity recordEntity) {
        Intrinsics.checkNotNullParameter(recordEntity, "recordEntity");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new RunDataUploadManger$update$1(recordEntity, null), 3, null);
    }

    public final void updateRRid(long flag, @NotNull String rrid) {
        Intrinsics.checkNotNullParameter(rrid, "rrid");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new RunDataUploadManger$updateRRid$1(flag, rrid, null), 3, null);
    }

    public final void updateUUid(@NotNull String startTime, long flag, @NotNull String rrid) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(rrid, "rrid");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new RunDataUploadManger$updateUUid$1(flag, rrid, startTime, null), 3, null);
    }

    public final void updateUUidV2(@NotNull String startTime, @NotNull String uuid, @NotNull String uid, @NotNull Function1<? super String, Unit> success, @NotNull Function2<? super HttpResult.Error, ? super RunDataEntity, Unit> failure) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(failure, "failure");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new RunDataUploadManger$updateUUidV2$1(uuid, uid, failure, success, startTime, null), 3, null);
    }

    public final void uploadRecord(@NotNull String startTime, @NotNull RunDataEntity recordEntity) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(recordEntity, "recordEntity");
        if (recordEntity.getUpload_success()) {
            return;
        }
        uploadAliOSS(startTime, recordEntity);
    }

    public final void uploadUUID(@NotNull String startTime, @NotNull RunDataEntity recordEntity, @NotNull Function1<? super String, Unit> success, @NotNull Function1<? super HttpResult.Error, Unit> failure) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(recordEntity, "recordEntity");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(failure, "failure");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new RunDataUploadManger$uploadUUID$1(recordEntity, success, startTime, failure, null), 3, null);
    }

    public final void update(long flag, @NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new RunDataUploadManger$update$2(flag, uuid, null), 3, null);
    }

    @Nullable
    public final Object queryUUID(long j, @NotNull Continuation<? super RunDataEntity> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new RunDataUploadManger$queryUUID$4(j, null), continuation);
    }
}
