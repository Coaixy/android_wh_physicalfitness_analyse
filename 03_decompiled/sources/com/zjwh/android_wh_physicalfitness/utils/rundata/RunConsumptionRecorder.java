package com.zjwh.android_wh_physicalfitness.utils.rundata;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\nJ$\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0007J0\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0007J0\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0007¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunConsumptionRecorder;", "", "()V", "getLastConsumptionState", "Lkotlin/Pair;", "", "", "context", "Landroid/content/Context;", "sessionTimestamp", "(Landroid/content/Context;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLastConsumptionStateBlocking", "record", "", "segmentStartSec", "deltaKcal", "totalKcal", "recordBlocking", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunConsumptionRecorder {

    @NotNull
    public static final RunConsumptionRecorder INSTANCE = new RunConsumptionRecorder();

    private RunConsumptionRecorder() {
    }

    @JvmStatic
    @NotNull
    public static final Pair<Long, Integer> getLastConsumptionStateBlocking(@NotNull Context context, long sessionTimestamp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (Pair) BuildersKt.runBlocking(Dispatchers.getIO(), new RunConsumptionRecorder$getLastConsumptionStateBlocking$1(context, sessionTimestamp, null));
    }

    @JvmStatic
    public static final void record(@NotNull Context context, long sessionTimestamp, long segmentStartSec, int deltaKcal, int totalKcal) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (sessionTimestamp == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new RunConsumptionRecorder$record$1(context, sessionTimestamp, segmentStartSec, deltaKcal, totalKcal, null), 3, null);
    }

    @JvmStatic
    public static final void recordBlocking(@NotNull Context context, long sessionTimestamp, long segmentStartSec, int deltaKcal, int totalKcal) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (sessionTimestamp == 0) {
            return;
        }
        BuildersKt.runBlocking(Dispatchers.getIO(), new RunConsumptionRecorder$recordBlocking$1(context, sessionTimestamp, segmentStartSec, deltaKcal, totalKcal, null));
    }

    @Nullable
    public final Object getLastConsumptionState(@NotNull Context context, long j, @NotNull Continuation<? super Pair<Long, Integer>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new RunConsumptionRecorder$getLastConsumptionState$2(j, context, null), continuation);
    }
}
