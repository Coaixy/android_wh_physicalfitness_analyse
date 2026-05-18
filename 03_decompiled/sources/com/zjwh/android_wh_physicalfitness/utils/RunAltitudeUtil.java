package com.zjwh.android_wh_physicalfitness.utils;

import com.umeng.analytics.pro.f;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/RunAltitudeUtil;", "", "()V", "computeTotalAscentMeters", "", f.B, "", "Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "medianOfThree", "", "a", "b", "c", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunAltitudeUtil {

    @NotNull
    public static final RunAltitudeUtil INSTANCE = new RunAltitudeUtil();

    private RunAltitudeUtil() {
    }

    @JvmStatic
    public static final int computeTotalAscentMeters(@Nullable List<? extends MyLocation> locations) {
        List<? extends MyLocation> list = locations;
        int i = 0;
        if (list == null || list.isEmpty() || locations.size() == 1) {
            return 0;
        }
        int size = locations.size();
        double[] dArr = new double[size];
        while (i < size) {
            MyLocation myLocation = (MyLocation) CollectionsKt.getOrNull(locations, i - 1);
            if (myLocation == null) {
                myLocation = locations.get(i);
            }
            double bdA = myLocation.getBdA();
            double bdA2 = locations.get(i).getBdA();
            int i2 = i + 1;
            MyLocation myLocation2 = (MyLocation) CollectionsKt.getOrNull(locations, i2);
            if (myLocation2 == null) {
                myLocation2 = locations.get(i);
            }
            dArr[i] = INSTANCE.medianOfThree(bdA, bdA2, myLocation2.getBdA());
            i = i2;
        }
        Double maxOrNull = ArraysKt.maxOrNull(dArr);
        double doubleValue = maxOrNull != null ? maxOrNull.doubleValue() : 0.0d;
        Double minOrNull = ArraysKt.minOrNull(dArr);
        return (int) RangesKt.coerceAtLeast(doubleValue - (minOrNull != null ? minOrNull.doubleValue() : 0.0d), 0.0d);
    }

    private final double medianOfThree(double a2, double b, double c) {
        return (b > a2 || a2 > c) ? (c > a2 || a2 > b) ? ((a2 > b || b > c) && (c > b || b > a2)) ? c : b : a2 : a2;
    }
}
