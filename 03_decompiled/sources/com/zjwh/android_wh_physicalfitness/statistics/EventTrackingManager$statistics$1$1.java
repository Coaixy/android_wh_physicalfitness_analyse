package com.zjwh.android_wh_physicalfitness.statistics;

import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.onetrack.g.b;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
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
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager$statistics$1$1", f = "EventTrackingManager.kt", i = {}, l = {TbsListener.ErrorCode.TPATCH_FAIL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class EventTrackingManager$statistics$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ EventTrackingManager.ExposureModel $exModel;
    final /* synthetic */ String $itemId;
    final /* synthetic */ int $mode;
    int label;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EventTrackingManager.ExposureModel.values().length];
            try {
                iArr[EventTrackingManager.ExposureModel.HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventTrackingManager$statistics$1$1(EventTrackingManager.ExposureModel exposureModel, int i, String str, Continuation<? super EventTrackingManager$statistics$1$1> continuation) {
        super(2, continuation);
        this.$exModel = exposureModel;
        this.$mode = i;
        this.$itemId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new EventTrackingManager$statistics$1$1(this.$exModel, this.$mode, this.$itemId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ArrayList arrayList;
        long realLocalTime;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        long realLocalTime2;
        LinkedHashMap linkedHashMap3;
        long realLocalTime3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$exModel != EventTrackingManager.ExposureModel.NONE) {
                    String str = this.$mode + this.$itemId;
                    linkedHashMap = EventTrackingManager.trackingIdMap;
                    if (linkedHashMap.containsKey(str)) {
                        linkedHashMap3 = EventTrackingManager.trackingIdMap;
                        Long l = (Long) linkedHashMap3.get(str);
                        if (l != null) {
                            EventTrackingManager.ExposureModel exposureModel = this.$exModel;
                            long longValue = l.longValue();
                            realLocalTime3 = EventTrackingManager.INSTANCE.getRealLocalTime();
                            if (Math.abs(realLocalTime3 - longValue) < (WhenMappings.$EnumSwitchMapping$0[exposureModel.ordinal()] == 1 ? b.b : 3000)) {
                                return Unit.INSTANCE;
                            }
                        }
                    }
                    linkedHashMap2 = EventTrackingManager.trackingIdMap;
                    realLocalTime2 = EventTrackingManager.INSTANCE.getRealLocalTime();
                    linkedHashMap2.put(str, Boxing.boxLong(realLocalTime2));
                }
                arrayList = EventTrackingManager.trackingModelList;
                int i2 = this.$mode;
                String str2 = this.$itemId;
                EventTrackingManager eventTrackingManager = EventTrackingManager.INSTANCE;
                realLocalTime = eventTrackingManager.getRealLocalTime();
                arrayList.add(new TrackingModel(i2, str2, realLocalTime));
                int i3 = this.$mode;
                String str3 = this.$itemId;
                this.label = 1;
                if (EventTrackingManager.performInsertOperation$default(eventTrackingManager, i3, str3, 0L, this, 4, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((EventTrackingManager$statistics$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
