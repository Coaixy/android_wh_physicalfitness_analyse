package com.zjwh.android_wh_physicalfitness.listener;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/listener/LocationWithTimeCallback;", "Lcom/zjwh/android_wh_physicalfitness/listener/LocationCallback;", "timeChanged", "", CrashHianalyticsData.TIME, "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface LocationWithTimeCallback extends LocationCallback {
    void timeChanged(long time);
}
