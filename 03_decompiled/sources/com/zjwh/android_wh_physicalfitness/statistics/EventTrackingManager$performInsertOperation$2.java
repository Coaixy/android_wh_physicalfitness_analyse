package com.zjwh.android_wh_physicalfitness.statistics;

import com.huawei.openalliance.ad.views.PPSLabelView;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager$performInsertOperation$2", f = "EventTrackingManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class EventTrackingManager$performInsertOperation$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $createTime;
    final /* synthetic */ String $itemId;
    final /* synthetic */ int $mode;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventTrackingManager$performInsertOperation$2(int i, String str, long j, Continuation<? super EventTrackingManager$performInsertOperation$2> continuation) {
        super(2, continuation);
        this.$mode = i;
        this.$itemId = str;
        this.$createTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new EventTrackingManager$performInsertOperation$2(this.$mode, this.$itemId, this.$createTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ReentrantLock reentrantLock;
        ReentrantLock reentrantLock2;
        DailyActiveDao dailyActiveDao;
        ReentrantLock reentrantLock3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        reentrantLock = EventTrackingManager.databaseMutex;
        reentrantLock.lock();
        try {
            EventTrackingManager eventTrackingManager = EventTrackingManager.INSTANCE;
            dailyActiveDao = eventTrackingManager.getDailyActiveDao();
            int i = this.$mode;
            String str = this.$itemId;
            long j = this.$createTime;
            if (j == 0) {
                j = eventTrackingManager.getRealLocalTime();
            }
            long addRecord = dailyActiveDao.addRecord(new TrackingModelData(0, i, str, j, 1, null));
            Log.d("javaClass", "打点加入数据成功  mode：" + this.$mode + PPSLabelView.Code + addRecord + " itemId:" + this.$itemId);
            reentrantLock3 = EventTrackingManager.databaseMutex;
            reentrantLock3.unlock();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            reentrantLock2 = EventTrackingManager.databaseMutex;
            reentrantLock2.unlock();
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((EventTrackingManager$performInsertOperation$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
