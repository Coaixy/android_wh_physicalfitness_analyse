package com.hihonor.adsdk.base.callback.filter;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.common.b.b;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class AdFilteringLog {
    public static final String FILTER_TYPE_HN = "ADFilterTagHN";
    public static final String FILTER_TYPE_POLYMERIZE = "ADFilterTagPolymerize";
    public static final String TAG = "AdFilteringLog";

    public static void info(@NonNull String... strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            sb.append("[");
            sb.append(str);
            sb.append("]");
        }
        b.hnadsc(TAG, sb.toString(), new Object[0]);
    }
}
