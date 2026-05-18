package com.zjwh.android_wh_physicalfitness.statistics;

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
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager$performDeleteOperation$2", f = "EventTrackingManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class EventTrackingManager$performDeleteOperation$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public EventTrackingManager$performDeleteOperation$2(Continuation<? super EventTrackingManager$performDeleteOperation$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new EventTrackingManager$performDeleteOperation$2(continuation);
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
            dailyActiveDao = EventTrackingManager.INSTANCE.getDailyActiveDao();
            dailyActiveDao.deleteAllAndRecreate();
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
        return ((EventTrackingManager$performDeleteOperation$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
