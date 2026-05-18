package com.zjwh.android_wh_physicalfitness.statistics;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager$rejectPVIdleHandler$2", f = "EventTrackingManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nEventTrackingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventTrackingManager.kt\ncom/zjwh/android_wh_physicalfitness/statistics/EventTrackingManager$rejectPVIdleHandler$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,291:1\n1864#2,3:292\n*S KotlinDebug\n*F\n+ 1 EventTrackingManager.kt\ncom/zjwh/android_wh_physicalfitness/statistics/EventTrackingManager$rejectPVIdleHandler$2\n*L\n199#1:292,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class EventTrackingManager$rejectPVIdleHandler$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public EventTrackingManager$rejectPVIdleHandler$2(Continuation<? super EventTrackingManager$rejectPVIdleHandler$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new EventTrackingManager$rejectPVIdleHandler$2(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List localDataList;
        DailyActiveDao dailyActiveDao;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            localDataList = EventTrackingManager.INSTANCE.getLocalDataList();
            if (localDataList != null) {
                int i = 0;
                for (Object obj2 : localDataList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    TrackingModel trackingModel = (TrackingModel) obj2;
                    dailyActiveDao = EventTrackingManager.INSTANCE.getDailyActiveDao();
                    dailyActiveDao.addRecord(new TrackingModelData(0, trackingModel.getModule(), trackingModel.getItemId(), trackingModel.getCreateTime(), 1, null));
                    i = i2;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((EventTrackingManager$rejectPVIdleHandler$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
