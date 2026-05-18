package com.zjwh.android_wh_physicalfitness.wearable.provider.huawei;

import com.huawei.hms.hihealth.DataController;
import com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000bJ,\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000bJ,\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiHealthDataReader;", "", "()V", "readHeartRateSamples", "", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample$HeartRate;", "dataController", "Lcom/huawei/hms/hihealth/DataController;", "startTimeMs", "", "endTimeMs", "(Lcom/huawei/hms/hihealth/DataController;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readRunningPostureSamples", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample;", "readStepSamples", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample$Steps;", "readTodayStepsDelta", "(Lcom/huawei/hms/hihealth/DataController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHuaweiHealthDataReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HuaweiHealthDataReader.kt\ncom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiHealthDataReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HuaweiHealthDataReader {

    @NotNull
    public static final HuaweiHealthDataReader INSTANCE = new HuaweiHealthDataReader();

    private HuaweiHealthDataReader() {
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object readHeartRateSamples(@org.jetbrains.annotations.NotNull com.huawei.hms.hihealth.DataController r13, long r14, long r16, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample.HeartRate>> r18) {
        /*
            r12 = this;
            r0 = r18
            boolean r1 = r0 instanceof com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader$readHeartRateSamples$1
            if (r1 == 0) goto L16
            r1 = r0
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader$readHeartRateSamples$1 r1 = (com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader$readHeartRateSamples$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
            r2 = r12
            goto L1c
        L16:
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader$readHeartRateSamples$1 r1 = new com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader$readHeartRateSamples$1
            r2 = r12
            r1.<init>(r12, r0)
        L1c:
            java.lang.Object r0 = r1.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r1.label
            r5 = 1
            if (r4 == 0) goto L35
            if (r4 != r5) goto L2d
            kotlin.ResultKt.throwOnFailure(r0)
            goto L63
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L35:
            kotlin.ResultKt.throwOnFailure(r0)
            com.huawei.hms.hihealth.options.ReadOptions$Builder r0 = new com.huawei.hms.hihealth.options.ReadOptions$Builder
            r0.<init>()
            com.huawei.hms.hihealth.data.DataType r4 = com.huawei.hms.hihealth.data.DataType.DT_INSTANTANEOUS_HEART_RATE
            com.huawei.hms.hihealth.options.ReadOptions$Builder r6 = r0.read(r4)
            java.util.concurrent.TimeUnit r11 = java.util.concurrent.TimeUnit.MILLISECONDS
            r7 = r14
            r9 = r16
            com.huawei.hms.hihealth.options.ReadOptions$Builder r0 = r6.setTimeRange(r7, r9, r11)
            com.huawei.hms.hihealth.options.ReadOptions r0 = r0.build()
            r4 = r13
            com.huawei.hmf.tasks.Task r0 = r13.read(r0)
            java.lang.String r4 = "read(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            r1.label = r5
            java.lang.Object r0 = com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHmfTaskKt.await(r0, r1)
            if (r0 != r3) goto L63
            return r3
        L63:
            com.huawei.hms.hihealth.result.ReadReply r0 = (com.huawei.hms.hihealth.result.ReadReply) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r0 = r0.getSampleSets()
            java.util.Iterator r0 = r0.iterator()
        L72:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto La5
            java.lang.Object r3 = r0.next()
            com.huawei.hms.hihealth.data.SampleSet r3 = (com.huawei.hms.hihealth.data.SampleSet) r3
            java.util.List r3 = r3.getSamplePoints()
            java.util.Iterator r3 = r3.iterator()
        L86:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L72
            java.lang.Object r4 = r3.next()
            com.huawei.hms.hihealth.data.SamplePoint r4 = (com.huawei.hms.hihealth.data.SamplePoint) r4
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiFitnessMapper r5 = com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiFitnessMapper.INSTANCE
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample$HeartRate r4 = r5.mapHeartRatePoint(r4)
            if (r4 == 0) goto L86
            boolean r4 = r1.add(r4)
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            goto L86
        La5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader.readHeartRateSamples(com.huawei.hms.hihealth.DataController, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final Object readRunningPostureSamples(@NotNull DataController dataController, long j, long j2, @NotNull Continuation<? super List<? extends MetricSample>> continuation) {
        Boxing.boxLong(j);
        Boxing.boxLong(j2);
        return CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object readStepSamples(@org.jetbrains.annotations.NotNull com.huawei.hms.hihealth.DataController r13, long r14, long r16, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample.Steps>> r18) {
        /*
            r12 = this;
            r0 = r18
            boolean r1 = r0 instanceof com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader$readStepSamples$1
            if (r1 == 0) goto L16
            r1 = r0
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader$readStepSamples$1 r1 = (com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader$readStepSamples$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
            r2 = r12
            goto L1c
        L16:
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader$readStepSamples$1 r1 = new com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader$readStepSamples$1
            r2 = r12
            r1.<init>(r12, r0)
        L1c:
            java.lang.Object r0 = r1.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r1.label
            r5 = 1
            if (r4 == 0) goto L35
            if (r4 != r5) goto L2d
            kotlin.ResultKt.throwOnFailure(r0)
            goto L63
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L35:
            kotlin.ResultKt.throwOnFailure(r0)
            com.huawei.hms.hihealth.options.ReadOptions$Builder r0 = new com.huawei.hms.hihealth.options.ReadOptions$Builder
            r0.<init>()
            com.huawei.hms.hihealth.data.DataType r4 = com.huawei.hms.hihealth.data.DataType.DT_CONTINUOUS_STEPS_DELTA
            com.huawei.hms.hihealth.options.ReadOptions$Builder r6 = r0.read(r4)
            java.util.concurrent.TimeUnit r11 = java.util.concurrent.TimeUnit.MILLISECONDS
            r7 = r14
            r9 = r16
            com.huawei.hms.hihealth.options.ReadOptions$Builder r0 = r6.setTimeRange(r7, r9, r11)
            com.huawei.hms.hihealth.options.ReadOptions r0 = r0.build()
            r4 = r13
            com.huawei.hmf.tasks.Task r0 = r13.read(r0)
            java.lang.String r4 = "read(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            r1.label = r5
            java.lang.Object r0 = com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHmfTaskKt.await(r0, r1)
            if (r0 != r3) goto L63
            return r3
        L63:
            com.huawei.hms.hihealth.result.ReadReply r0 = (com.huawei.hms.hihealth.result.ReadReply) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r0 = r0.getSampleSets()
            java.util.Iterator r0 = r0.iterator()
        L72:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto La5
            java.lang.Object r3 = r0.next()
            com.huawei.hms.hihealth.data.SampleSet r3 = (com.huawei.hms.hihealth.data.SampleSet) r3
            java.util.List r3 = r3.getSamplePoints()
            java.util.Iterator r3 = r3.iterator()
        L86:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L72
            java.lang.Object r4 = r3.next()
            com.huawei.hms.hihealth.data.SamplePoint r4 = (com.huawei.hms.hihealth.data.SamplePoint) r4
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiFitnessMapper r5 = com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiFitnessMapper.INSTANCE
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample$Steps r4 = r5.mapStepsDeltaPoint(r4)
            if (r4 == 0) goto L86
            boolean r4 = r1.add(r4)
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            goto L86
        La5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader.readStepSamples(com.huawei.hms.hihealth.DataController, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object readTodayStepsDelta(@org.jetbrains.annotations.NotNull com.huawei.hms.hihealth.DataController r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Long> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader$readTodayStepsDelta$1
            if (r0 == 0) goto L13
            r0 = r6
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader$readTodayStepsDelta$1 r0 = (com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader$readTodayStepsDelta$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader$readTodayStepsDelta$1 r0 = new com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader$readTodayStepsDelta$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L48
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.huawei.hms.hihealth.data.DataType r6 = com.huawei.hms.hihealth.data.DataType.DT_CONTINUOUS_STEPS_DELTA
            com.huawei.hmf.tasks.Task r5 = r5.readTodaySummation(r6)
            java.lang.String r6 = "readTodaySummation(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            r0.label = r3
            java.lang.Object r6 = com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHmfTaskKt.await(r5, r0)
            if (r6 != r1) goto L48
            return r1
        L48:
            com.huawei.hms.hihealth.data.SampleSet r6 = (com.huawei.hms.hihealth.data.SampleSet) r6
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiFitnessMapper r5 = com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiFitnessMapper.INSTANCE
            long r5 = r5.mapTodayStepsDelta(r6)
            java.lang.Long r5 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader.readTodayStepsDelta(com.huawei.hms.hihealth.DataController, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
