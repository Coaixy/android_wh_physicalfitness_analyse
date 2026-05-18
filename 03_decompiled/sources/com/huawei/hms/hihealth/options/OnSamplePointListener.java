package com.huawei.hms.hihealth.options;

import com.huawei.hms.hihealth.data.SamplePoint;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface OnSamplePointListener {
    default void onException(int i, String str) {
    }

    void onSamplePoint(SamplePoint samplePoint);
}
