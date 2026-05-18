package com.zjwh.android_wh_physicalfitness.statistics;

import android.content.SharedPreferences;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager$uploadTracking$1", f = "EventTrackingManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nEventTrackingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventTrackingManager.kt\ncom/zjwh/android_wh_physicalfitness/statistics/EventTrackingManager$uploadTracking$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,291:1\n1549#2:292\n1620#2,3:293\n*S KotlinDebug\n*F\n+ 1 EventTrackingManager.kt\ncom/zjwh/android_wh_physicalfitness/statistics/EventTrackingManager$uploadTracking$1\n*L\n92#1:292\n92#1:293,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class EventTrackingManager$uploadTracking$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<TrackingModel> $dataList;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventTrackingManager$uploadTracking$1(List<TrackingModel> list, Continuation<? super EventTrackingManager$uploadTracking$1> continuation) {
        super(2, continuation);
        this.$dataList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        EventTrackingManager$uploadTracking$1 eventTrackingManager$uploadTracking$1 = new EventTrackingManager$uploadTracking$1(this.$dataList, continuation);
        eventTrackingManager$uploadTracking$1.L$0 = obj;
        return eventTrackingManager$uploadTracking$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        DailyActiveDao dailyActiveDao;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        List localDataList;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        dailyActiveDao = EventTrackingManager.INSTANCE.getDailyActiveDao();
        List<TrackingModelData> queryAllDailyActive = dailyActiveDao.queryAllDailyActive();
        if (queryAllDailyActive != null) {
            List<TrackingModelData> list = queryAllDailyActive;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (TrackingModelData trackingModelData : list) {
                arrayList.add(new TrackingModel(trackingModelData.getModule(), trackingModelData.getItemId(), trackingModelData.getCreateTime()));
            }
        } else {
            arrayList = null;
        }
        Log.d("tag", "------->>end 上报打点数据" + arrayList);
        List<TrackingModel> list2 = this.$dataList;
        if (list2 == null) {
            EventTrackingManager eventTrackingManager = EventTrackingManager.INSTANCE;
            arrayList4 = EventTrackingManager.trackingModelList;
            Log.d("javaClass", "trackingModelList " + arrayList4);
            Log.d("tag", "------->> stater上报打点数据" + list2);
            localDataList = eventTrackingManager.getLocalDataList();
            Log.d("tag", "------->>end 上报打点数据" + localDataList);
        }
        if (arrayList == null || arrayList.isEmpty()) {
            arrayList2 = EventTrackingManager.trackingModelList;
            if (arrayList2.size() > 0) {
                EventTrackingManager eventTrackingManager2 = EventTrackingManager.INSTANCE;
                arrayList3 = EventTrackingManager.trackingModelList;
                eventTrackingManager2.saveTracking(arrayList3);
            }
            return Unit.INSTANCE;
        }
        if (UserManager.getInstance().getUserInfo() == null) {
            return Unit.INSTANCE;
        }
        Log.d("tag", "------->> 上报打点数据" + arrayList);
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.pvDataV51(arrayList, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager$uploadTracking$1.1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                SharedPreferences spf;
                EventTrackingManager eventTrackingManager3 = EventTrackingManager.INSTANCE;
                spf = eventTrackingManager3.getSpf();
                spf.edit().clear().apply();
                eventTrackingManager3.deleteJob();
            }
        }), coroutineScope);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((EventTrackingManager$uploadTracking$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
