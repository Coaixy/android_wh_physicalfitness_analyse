package com.zjwh.android_wh_physicalfitness.wearable.provider.huawei;

import com.cdo.oaps.ad.OapsKey;
import com.huawei.hms.hihealth.data.Field;
import com.huawei.hms.hihealth.data.SamplePoint;
import com.huawei.hms.hihealth.data.SampleSet;
import com.huawei.hms.hihealth.data.Value;
import com.zjwh.android_wh_physicalfitness.wearable.model.DataPipeline;
import com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample;
import com.zjwh.android_wh_physicalfitness.wearable.model.VendorId;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiFitnessMapper;", "", "()V", "extractHeartRateBpm", "", OapsKey.KEY_POINT, "Lcom/huawei/hms/hihealth/data/SamplePoint;", "(Lcom/huawei/hms/hihealth/data/SamplePoint;)Ljava/lang/Integer;", "mapHeartRatePoint", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample$HeartRate;", "mapStepsDeltaPoint", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample$Steps;", "mapTodayStepsDelta", "", "sampleSet", "Lcom/huawei/hms/hihealth/data/SampleSet;", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HuaweiFitnessMapper {

    @NotNull
    public static final HuaweiFitnessMapper INSTANCE = new HuaweiFitnessMapper();

    private HuaweiFitnessMapper() {
    }

    private final Integer extractHeartRateBpm(SamplePoint point) {
        try {
            Value fieldValue = point.getFieldValue(Field.FIELD_BPM);
            if (fieldValue == null) {
                return null;
            }
            return Integer.valueOf(RangesKt.coerceIn((int) fieldValue.asDoubleValue(), 30, 250));
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public final MetricSample.HeartRate mapHeartRatePoint(@NotNull SamplePoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        Integer extractHeartRateBpm = extractHeartRateBpm(point);
        if (extractHeartRateBpm == null) {
            return null;
        }
        return new MetricSample.HeartRate(point.getEndTime(TimeUnit.MILLISECONDS), VendorId.HUAWEI, DataPipeline.SETTLEMENT, extractHeartRateBpm.intValue());
    }

    @Nullable
    public final MetricSample.Steps mapStepsDeltaPoint(@NotNull SamplePoint point) {
        Value value;
        Intrinsics.checkNotNullParameter(point, "point");
        try {
            value = point.getFieldValue(Field.FIELD_STEPS_DELTA);
        } catch (Throwable unused) {
            value = null;
        }
        if (value == null) {
            return null;
        }
        try {
            return new MetricSample.Steps(point.getEndTime(TimeUnit.MILLISECONDS), VendorId.HUAWEI, DataPipeline.SETTLEMENT, RangesKt.coerceAtLeast(value.asIntValue(), 0L));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final long mapTodayStepsDelta(@Nullable SampleSet sampleSet) {
        long j = 0;
        if (sampleSet == null) {
            return 0L;
        }
        Iterator<SamplePoint> it = sampleSet.getSamplePoints().iterator();
        while (it.hasNext()) {
            if (it.next().getFieldValue(Field.FIELD_STEPS_DELTA) != null) {
                j += r2.asIntValue();
            }
        }
        return j;
    }
}
