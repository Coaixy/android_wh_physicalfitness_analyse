package com.zjwh.android_wh_physicalfitness.statistics;

import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager$saveTracking$1", f = "EventTrackingManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class EventTrackingManager$saveTracking$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ArrayList<TrackingModel> $trackingModels;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventTrackingManager$saveTracking$1(ArrayList<TrackingModel> arrayList, Continuation<? super EventTrackingManager$saveTracking$1> continuation) {
        super(2, continuation);
        this.$trackingModels = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new EventTrackingManager$saveTracking$1(this.$trackingModels, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List localDataList;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.$trackingModels);
            this.$trackingModels.clear();
            EventTrackingManager eventTrackingManager = EventTrackingManager.INSTANCE;
            localDataList = eventTrackingManager.getLocalDataList();
            if (localDataList != null) {
                Boxing.boxBoolean(localDataList.size() + arrayList.size() <= 150 ? arrayList.addAll(localDataList) : arrayList.addAll(localDataList.subList(0, 150 - arrayList.size())));
            }
            int size = localDataList != null ? localDataList.size() : 0;
            Log.d("tag", "---->> 保存当前打点 保存前:" + size + " 新增条数：" + (arrayList.size() - (localDataList != null ? localDataList.size() : 0)) + " 总条数:" + arrayList.size());
            if (arrayList.size() > 150) {
                arrayList.subList(150, arrayList.size()).clear();
            }
            if (arrayList.size() >= 150) {
                eventTrackingManager.uploadTracking(arrayList);
            }
        } catch (Exception e) {
            Log.e("EventTrackingManager", "saveTracking error: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((EventTrackingManager$saveTracking$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
