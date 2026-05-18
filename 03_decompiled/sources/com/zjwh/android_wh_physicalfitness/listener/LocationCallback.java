package com.zjwh.android_wh_physicalfitness.listener;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.zjwh.sw.map.entity.SWLatLng;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/listener/LocationCallback;", "", "locDataChanged", "", "latLng", "Lcom/zjwh/sw/map/entity/SWLatLng;", HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface LocationCallback {
    void locDataChanged(@Nullable SWLatLng latLng, float direction);
}
