package com.huawei.hms.hihealth.options;

import com.huawei.hms.hihealth.data.SamplePoint;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface OnActivityRecordListener {
    default void onReceive(List<SamplePoint> list) {
    }

    void onStatusChange(int i);
}
