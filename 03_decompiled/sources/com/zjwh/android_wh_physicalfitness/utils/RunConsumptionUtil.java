package com.zjwh.android_wh_physicalfitness.utils;

import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007J\b\u0010\u0007\u001a\u00020\bH\u0007J\"\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0007¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/RunConsumptionUtil;", "", "()V", "calorieKcal", "", "paceMinPerKm", "durationHours", "getWeightKg", "", "instantKcalForSegment", "totalTimeSeconds", "", "totalDistanceMeters", "segmentDurationSeconds", "", "metsFromPaceMinPerKm", "p", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunConsumptionUtil {

    @NotNull
    public static final RunConsumptionUtil INSTANCE = new RunConsumptionUtil();

    private RunConsumptionUtil() {
    }

    @JvmStatic
    public static final double calorieKcal(double paceMinPerKm, double durationHours) {
        return metsFromPaceMinPerKm(paceMinPerKm) * getWeightKg() * durationHours;
    }

    @JvmStatic
    public static final float getWeightKg() {
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        if (userInfo == null) {
            return 67.0f;
        }
        float weight = userInfo.getWeight();
        return weight > 0.0f ? weight : userInfo.getSex() == 1 ? 67.0f : 54.0f;
    }

    @JvmStatic
    public static final double instantKcalForSegment(long totalTimeSeconds, double totalDistanceMeters, int segmentDurationSeconds) {
        double d = totalDistanceMeters / 1000.0d;
        return calorieKcal((d <= 0.0d || totalDistanceMeters < 10.0d) ? 12.0d : (totalTimeSeconds / 60.0d) / d, segmentDurationSeconds / 3600.0d);
    }

    public static /* synthetic */ double instantKcalForSegment$default(long j, double d, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 10;
        }
        return instantKcalForSegment(j, d, i);
    }

    @JvmStatic
    public static final double metsFromPaceMinPerKm(double p) {
        double d;
        double d2;
        double d3;
        if (p <= 0.0d) {
            return 1.0d;
        }
        if (p >= 12.0d) {
            d3 = 1 + (33.6d / p);
        } else {
            if (p >= 10.0d) {
                d = 102.0d / p;
                d2 = -3.7d;
            } else {
                d = 33.0d / p;
                d2 = 4.1d;
            }
            d3 = d + d2;
        }
        return Math.rint(d3 * 10) / 10.0d;
    }
}
