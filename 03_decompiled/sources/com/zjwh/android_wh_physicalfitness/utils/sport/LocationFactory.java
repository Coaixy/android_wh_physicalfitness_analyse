package com.zjwh.android_wh_physicalfitness.utils.sport;

import android.content.Context;
import com.zjwh.android_wh_physicalfitness.listener.ILocationManager;
import com.zjwh.android_wh_physicalfitness.utils.AppDiagLogStore;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class LocationFactory {
    private static final int OPTION_GEO_FENCE = 2;
    private static final int OPTION_NONE = 0;
    private static final int OPTION_SEGMENTATION_ANALYSIS = 4;

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0092, code lost:
    
        if (r5 != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0094, code lost:
    
        r4 = r4 | 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0117, code lost:
    
        if (r5 != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.zjwh.android_wh_physicalfitness.listener.ILocationManager createLocationManager(android.content.Context r8, int r9) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.sport.LocationFactory.createLocationManager(android.content.Context, int):com.zjwh.android_wh_physicalfitness.listener.ILocationManager");
    }

    private static void logRunLocationEngineCreated(Context appContext, int serviceType, ILocationManager manager, int optionType) {
        StringBuilder sb = new StringBuilder();
        sb.append("开始进入跑步策略  RunLocationService createLocationManager serviceType=");
        sb.append(serviceType);
        sb.append(" impl=");
        sb.append(manager.getClass().getSimpleName());
        sb.append(" optionGeoFence=");
        sb.append((optionType & 2) == 2);
        sb.append(" optionSegmentation=");
        sb.append((optionType & 4) == 4);
        sb.append(" recordFlag=");
        sb.append(SportRecordManager.getInstance().getTimestamp());
        AppDiagLogStore.INSTANCE.appendTextLine(appContext, sb.toString());
    }

    private static void setOption(Context context, ILocationManager locationManage, int optionType, int serviceType) {
        if ((optionType & 2) == 2) {
            locationManage.setGeoFenceHelper(new LocationGeoFenceHelper(context, serviceType));
        }
        if ((optionType & 4) == 4) {
            locationManage.setAnalysisHelper(new LocationAnalysisHelper());
        }
    }
}
