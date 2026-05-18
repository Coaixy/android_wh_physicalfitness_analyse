package com.zjwh.android_wh_physicalfitness.wearable.provider.huawei;

import com.cdo.oaps.ad.OapsKey;
import com.hihonor.adsdk.base.c;
import com.huawei.hms.hihealth.data.SamplePoint;
import com.zjwh.android_wh_physicalfitness.wearable.model.DataPipeline;
import com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample;
import com.zjwh.android_wh_physicalfitness.wearable.model.VendorId;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiRunningPostureMapper;", "", "()V", "extractByFieldNameContains", "", OapsKey.KEY_POINT, "Lcom/huawei/hms/hihealth/data/SamplePoint;", c.y.hnadsa, "", "", "(Lcom/huawei/hms/hihealth/data/SamplePoint;Ljava/util/List;)Ljava/lang/Double;", "mapGroundContactTime", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample$GroundContactTime;", "mapVerticalOscillation", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample$VerticalOscillation;", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHuaweiRunningPostureMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HuaweiRunningPostureMapper.kt\ncom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiRunningPostureMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n1549#2:87\n1620#2,3:88\n2624#2,3:91\n*S KotlinDebug\n*F\n+ 1 HuaweiRunningPostureMapper.kt\ncom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiRunningPostureMapper\n*L\n62#1:87\n62#1:88,3\n65#1:91,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HuaweiRunningPostureMapper {

    @NotNull
    public static final HuaweiRunningPostureMapper INSTANCE = new HuaweiRunningPostureMapper();

    private HuaweiRunningPostureMapper() {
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
    private final java.lang.Double extractByFieldNameContains(com.huawei.hms.hihealth.data.SamplePoint r11, java.util.List<java.lang.String> r12) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiRunningPostureMapper.extractByFieldNameContains(com.huawei.hms.hihealth.data.SamplePoint, java.util.List):java.lang.Double");
    }

    @Nullable
    public final MetricSample.GroundContactTime mapGroundContactTime(@NotNull SamplePoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        Double extractByFieldNameContains = extractByFieldNameContains(point, CollectionsKt.listOf((Object[]) new String[]{"ground_contact", "contact_time", "touch_ground"}));
        if (extractByFieldNameContains == null) {
            return null;
        }
        return new MetricSample.GroundContactTime(point.getEndTime(TimeUnit.MILLISECONDS), VendorId.HUAWEI, DataPipeline.SETTLEMENT, extractByFieldNameContains.doubleValue());
    }

    @Nullable
    public final MetricSample.VerticalOscillation mapVerticalOscillation(@NotNull SamplePoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        Double extractByFieldNameContains = extractByFieldNameContains(point, CollectionsKt.listOf((Object[]) new String[]{"vertical_oscillation", "vertical", "oscillation"}));
        if (extractByFieldNameContains == null) {
            return null;
        }
        return new MetricSample.VerticalOscillation(point.getEndTime(TimeUnit.MILLISECONDS), VendorId.HUAWEI, DataPipeline.SETTLEMENT, extractByFieldNameContains.doubleValue());
    }
}
