package com.zjwh.android_wh_physicalfitness.wearable.provider.huawei;

import android.app.Activity;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.hihealth.AutoRecorderController;
import com.huawei.hms.hihealth.HuaweiHiHealth;
import com.huawei.hms.hihealth.data.DataType;
import com.huawei.hms.hihealth.data.SamplePoint;
import com.huawei.hms.hihealth.options.OnSamplePointListener;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.wearable.model.MetricType;
import com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiRealtimeHealthBridge;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0002J%\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0002\u0010\u0017J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002¢\u0006\u0002\u0010\u0019J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002¢\u0006\u0002\u0010\u0019J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010 \u001a\u00020\u000fJ\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010 \u001a\u00020\u000fJ\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010 \u001a\u00020\u000fJ\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010 \u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiRealtimeHealthBridge;", "", "activity", "Landroid/app/Activity;", "onRealtimeLinkChanged", "Lkotlin/Function2;", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricType;", "", "", "onRealtimeValueChanged", "", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "controller", "Lcom/huawei/hms/hihealth/AutoRecorderController;", "heartRateListener", "Lcom/huawei/hms/hihealth/options/OnSamplePointListener;", "stepsListener", "extractByFieldName", OapsKey.KEY_POINT, "Lcom/huawei/hms/hihealth/data/SamplePoint;", "keys", "", "", "(Lcom/huawei/hms/hihealth/data/SamplePoint;Ljava/util/List;)Ljava/lang/Double;", "extractHeartRateValue", "(Lcom/huawei/hms/hihealth/data/SamplePoint;)Ljava/lang/Double;", "extractStepValue", "startRealtimeHeartRate", "Lcom/huawei/hmf/tasks/Task;", "Ljava/lang/Void;", "startRealtimeSteps", "startRecordHeartRate", br.f.s, "startRecordStepsTotal", "stopRealtimeHeartRate", "stopRealtimeSteps", "stopRecordHeartRate", "stopRecordStepsTotal", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHuaweiRealtimeHealthBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HuaweiRealtimeHealthBridge.kt\ncom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiRealtimeHealthBridge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n1#2:138\n1549#3:139\n1620#3,3:140\n2624#3,3:143\n*S KotlinDebug\n*F\n+ 1 HuaweiRealtimeHealthBridge.kt\ncom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiRealtimeHealthBridge\n*L\n114#1:139\n114#1:140,3\n117#1:143,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HuaweiRealtimeHealthBridge {

    @NotNull
    private final Activity activity;

    @Nullable
    private AutoRecorderController controller;

    @NotNull
    private final OnSamplePointListener heartRateListener;

    @Nullable
    private final Function2<MetricType, Boolean, Unit> onRealtimeLinkChanged;

    @Nullable
    private final Function2<MetricType, Double, Unit> onRealtimeValueChanged;

    @NotNull
    private final OnSamplePointListener stepsListener;

    /* JADX WARN: Multi-variable type inference failed */
    public HuaweiRealtimeHealthBridge(@NotNull Activity activity, @Nullable Function2<? super MetricType, ? super Boolean, Unit> function2, @Nullable Function2<? super MetricType, ? super Double, Unit> function22) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.onRealtimeLinkChanged = function2;
        this.onRealtimeValueChanged = function22;
        this.stepsListener = new OnSamplePointListener() { // from class: fu
            @Override // com.huawei.hms.hihealth.options.OnSamplePointListener
            public final void onSamplePoint(SamplePoint samplePoint) {
                HuaweiRealtimeHealthBridge.stepsListener$lambda$1(HuaweiRealtimeHealthBridge.this, samplePoint);
            }
        };
        this.heartRateListener = new OnSamplePointListener() { // from class: gu
            @Override // com.huawei.hms.hihealth.options.OnSamplePointListener
            public final void onSamplePoint(SamplePoint samplePoint) {
                HuaweiRealtimeHealthBridge.heartRateListener$lambda$3(HuaweiRealtimeHealthBridge.this, samplePoint);
            }
        };
    }

    private final AutoRecorderController controller() {
        AutoRecorderController autoRecorderController = this.controller;
        if (autoRecorderController != null) {
            return autoRecorderController;
        }
        AutoRecorderController autoRecorderController2 = HuaweiHiHealth.getAutoRecorderController(this.activity);
        this.controller = autoRecorderController2;
        Intrinsics.checkNotNullExpressionValue(autoRecorderController2, "also(...)");
        return autoRecorderController2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x003d, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Double extractByFieldName(com.huawei.hms.hihealth.data.SamplePoint r11, java.util.List<java.lang.String> r12) {
        /*
            r10 = this;
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r12, r1)
            r0.<init>(r1)
            java.util.Iterator r12 = r12.iterator()
        L11:
            boolean r1 = r12.hasNext()
            java.lang.String r2 = "toLowerCase(...)"
            java.lang.String r3 = "ROOT"
            if (r1 == 0) goto L31
            java.lang.Object r1 = r12.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.Locale r4 = java.util.Locale.ROOT
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r3)
            java.lang.String r1 = r1.toLowerCase(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r0.add(r1)
            goto L11
        L31:
            com.huawei.hms.hihealth.data.DataType r12 = r11.getDataType()
            java.util.List r12 = r12.getFields()
            java.util.Iterator r12 = r12.iterator()
        L3d:
            boolean r1 = r12.hasNext()
            r4 = 0
            if (r1 == 0) goto La5
            java.lang.Object r1 = r12.next()
            com.huawei.hms.hihealth.data.Field r1 = (com.huawei.hms.hihealth.data.Field) r1
            java.lang.String r5 = r1.getName()
            java.lang.String r6 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            java.util.Locale r6 = java.util.Locale.ROOT
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r3)
            java.lang.String r5 = r5.toLowerCase(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            boolean r6 = r0.isEmpty()
            if (r6 == 0) goto L66
            goto L3d
        L66:
            java.util.Iterator r6 = r0.iterator()
        L6a:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L3d
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            r8 = 0
            r9 = 2
            boolean r7 = kotlin.text.StringsKt.contains$default(r5, r7, r8, r9, r4)
            if (r7 == 0) goto L6a
            com.huawei.hms.hihealth.data.Value r1 = r11.getFieldValue(r1)
            if (r1 != 0) goto L85
            goto L3d
        L85:
            double r5 = r1.asDoubleValue()     // Catch: java.lang.Throwable -> L8e
            java.lang.Double r1 = java.lang.Double.valueOf(r5)     // Catch: java.lang.Throwable -> L8e
            goto La2
        L8e:
            float r5 = r1.asFloatValue()     // Catch: java.lang.Throwable -> L98
            double r5 = (double) r5     // Catch: java.lang.Throwable -> L98
            java.lang.Double r1 = java.lang.Double.valueOf(r5)     // Catch: java.lang.Throwable -> L98
            goto La2
        L98:
            int r1 = r1.asIntValue()     // Catch: java.lang.Throwable -> La1
            double r5 = (double) r1     // Catch: java.lang.Throwable -> La1
            java.lang.Double r4 = java.lang.Double.valueOf(r5)     // Catch: java.lang.Throwable -> La1
        La1:
            r1 = r4
        La2:
            if (r1 == 0) goto L3d
            return r1
        La5:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiRealtimeHealthBridge.extractByFieldName(com.huawei.hms.hihealth.data.SamplePoint, java.util.List):java.lang.Double");
    }

    private final Double extractHeartRateValue(SamplePoint point) {
        return extractByFieldName(point, CollectionsKt.listOf((Object[]) new String[]{"bpm", "heart"}));
    }

    private final Double extractStepValue(SamplePoint point) {
        return extractByFieldName(point, CollectionsKt.listOf((Object[]) new String[]{"steps", "step"}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void heartRateListener$lambda$3(HuaweiRealtimeHealthBridge this$0, SamplePoint samplePoint) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(samplePoint);
        Double extractHeartRateValue = this$0.extractHeartRateValue(samplePoint);
        if (extractHeartRateValue != null) {
            double doubleValue = extractHeartRateValue.doubleValue();
            Function2<MetricType, Double, Unit> function2 = this$0.onRealtimeValueChanged;
            if (function2 != null) {
                function2.invoke(MetricType.HEART_RATE, Double.valueOf(doubleValue));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startRecordHeartRate$lambda$10(HuaweiRealtimeHealthBridge this$0, Exception exc) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function2<MetricType, Boolean, Unit> function2 = this$0.onRealtimeLinkChanged;
        if (function2 != null) {
            function2.invoke(MetricType.HEART_RATE, Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startRecordHeartRate$lambda$9(HuaweiRealtimeHealthBridge this$0, Void r2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function2<MetricType, Boolean, Unit> function2 = this$0.onRealtimeLinkChanged;
        if (function2 != null) {
            function2.invoke(MetricType.HEART_RATE, Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startRecordStepsTotal$lambda$5(HuaweiRealtimeHealthBridge this$0, Void r2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function2<MetricType, Boolean, Unit> function2 = this$0.onRealtimeLinkChanged;
        if (function2 != null) {
            function2.invoke(MetricType.STEPS, Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startRecordStepsTotal$lambda$6(HuaweiRealtimeHealthBridge this$0, Exception exc) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function2<MetricType, Boolean, Unit> function2 = this$0.onRealtimeLinkChanged;
        if (function2 != null) {
            function2.invoke(MetricType.STEPS, Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stepsListener$lambda$1(HuaweiRealtimeHealthBridge this$0, SamplePoint samplePoint) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(samplePoint);
        Double extractStepValue = this$0.extractStepValue(samplePoint);
        if (extractStepValue != null) {
            double doubleValue = extractStepValue.doubleValue();
            Function2<MetricType, Double, Unit> function2 = this$0.onRealtimeValueChanged;
            if (function2 != null) {
                function2.invoke(MetricType.STEPS, Double.valueOf(doubleValue));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopRecordHeartRate$lambda$11(HuaweiRealtimeHealthBridge this$0, Void r2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function2<MetricType, Boolean, Unit> function2 = this$0.onRealtimeLinkChanged;
        if (function2 != null) {
            function2.invoke(MetricType.HEART_RATE, Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopRecordHeartRate$lambda$12(HuaweiRealtimeHealthBridge this$0, Exception exc) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function2<MetricType, Boolean, Unit> function2 = this$0.onRealtimeLinkChanged;
        if (function2 != null) {
            function2.invoke(MetricType.HEART_RATE, Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopRecordStepsTotal$lambda$7(HuaweiRealtimeHealthBridge this$0, Void r2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function2<MetricType, Boolean, Unit> function2 = this$0.onRealtimeLinkChanged;
        if (function2 != null) {
            function2.invoke(MetricType.STEPS, Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopRecordStepsTotal$lambda$8(HuaweiRealtimeHealthBridge this$0, Exception exc) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function2<MetricType, Boolean, Unit> function2 = this$0.onRealtimeLinkChanged;
        if (function2 != null) {
            function2.invoke(MetricType.STEPS, Boolean.FALSE);
        }
    }

    @NotNull
    public final Task<Void> startRealtimeHeartRate() {
        return startRecordHeartRate(this.heartRateListener);
    }

    @NotNull
    public final Task<Void> startRealtimeSteps() {
        return startRecordStepsTotal(this.stepsListener);
    }

    @NotNull
    public final Task<Void> startRecordHeartRate(@NotNull OnSamplePointListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Task<Void> addOnFailureListener = controller().startRecord(DataType.DT_INSTANTANEOUS_HEART_RATE, listener).addOnSuccessListener(new OnSuccessListener() { // from class: bu
            @Override // com.huawei.hmf.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                HuaweiRealtimeHealthBridge.startRecordHeartRate$lambda$9(HuaweiRealtimeHealthBridge.this, (Void) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: cu
            @Override // com.huawei.hmf.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                HuaweiRealtimeHealthBridge.startRecordHeartRate$lambda$10(HuaweiRealtimeHealthBridge.this, exc);
            }
        });
        Intrinsics.checkNotNullExpressionValue(addOnFailureListener, "addOnFailureListener(...)");
        return addOnFailureListener;
    }

    @NotNull
    public final Task<Void> startRecordStepsTotal(@NotNull OnSamplePointListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Task<Void> addOnFailureListener = controller().startRecord(DataType.DT_CONTINUOUS_STEPS_TOTAL, listener).addOnSuccessListener(new OnSuccessListener() { // from class: hu
            @Override // com.huawei.hmf.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                HuaweiRealtimeHealthBridge.startRecordStepsTotal$lambda$5(HuaweiRealtimeHealthBridge.this, (Void) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: iu
            @Override // com.huawei.hmf.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                HuaweiRealtimeHealthBridge.startRecordStepsTotal$lambda$6(HuaweiRealtimeHealthBridge.this, exc);
            }
        });
        Intrinsics.checkNotNullExpressionValue(addOnFailureListener, "addOnFailureListener(...)");
        return addOnFailureListener;
    }

    @NotNull
    public final Task<Void> stopRealtimeHeartRate() {
        return stopRecordHeartRate(this.heartRateListener);
    }

    @NotNull
    public final Task<Void> stopRealtimeSteps() {
        return stopRecordStepsTotal(this.stepsListener);
    }

    @NotNull
    public final Task<Void> stopRecordHeartRate(@NotNull OnSamplePointListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Task<Void> addOnFailureListener = controller().stopRecord(DataType.DT_INSTANTANEOUS_HEART_RATE, listener).addOnSuccessListener(new OnSuccessListener() { // from class: ju
            @Override // com.huawei.hmf.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                HuaweiRealtimeHealthBridge.stopRecordHeartRate$lambda$11(HuaweiRealtimeHealthBridge.this, (Void) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: ku
            @Override // com.huawei.hmf.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                HuaweiRealtimeHealthBridge.stopRecordHeartRate$lambda$12(HuaweiRealtimeHealthBridge.this, exc);
            }
        });
        Intrinsics.checkNotNullExpressionValue(addOnFailureListener, "addOnFailureListener(...)");
        return addOnFailureListener;
    }

    @NotNull
    public final Task<Void> stopRecordStepsTotal(@NotNull OnSamplePointListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Task<Void> addOnFailureListener = controller().stopRecord(DataType.DT_CONTINUOUS_STEPS_TOTAL, listener).addOnSuccessListener(new OnSuccessListener() { // from class: du
            @Override // com.huawei.hmf.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                HuaweiRealtimeHealthBridge.stopRecordStepsTotal$lambda$7(HuaweiRealtimeHealthBridge.this, (Void) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: eu
            @Override // com.huawei.hmf.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                HuaweiRealtimeHealthBridge.stopRecordStepsTotal$lambda$8(HuaweiRealtimeHealthBridge.this, exc);
            }
        });
        Intrinsics.checkNotNullExpressionValue(addOnFailureListener, "addOnFailureListener(...)");
        return addOnFailureListener;
    }

    public /* synthetic */ HuaweiRealtimeHealthBridge(Activity activity, Function2 function2, Function2 function22, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, (i & 2) != 0 ? null : function2, (i & 4) != 0 ? null : function22);
    }
}
