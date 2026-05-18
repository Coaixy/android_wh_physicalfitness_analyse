package com.zjwh.android_wh_physicalfitness.utils.sport.plugin;

import com.zjwh.android_wh_physicalfitness.utils.sport.LocationGeoFenceHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001a\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/GeoFenceAware;", "", "onGeoFenceCheck", "", "context", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/RunContext;", "onGeoFenceHelperSet", "helper", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationGeoFenceHelper;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface GeoFenceAware {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onGeoFenceCheck(@NotNull GeoFenceAware geoFenceAware, @NotNull RunContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }

    void onGeoFenceCheck(@NotNull RunContext context);

    void onGeoFenceHelperSet(@Nullable LocationGeoFenceHelper helper, @NotNull RunContext context);
}
