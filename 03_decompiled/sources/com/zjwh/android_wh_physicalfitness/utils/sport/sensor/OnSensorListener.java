package com.zjwh.android_wh_physicalfitness.utils.sport.sensor;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\tH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0005H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/sensor/OnSensorListener;", "", "onAccelerateStepChanged", "", "step", "", "onCountStepChanged", "onDiffChanged", "diff", "", "onOrientationChanged", "x", "onScreenState", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "onStepChanged", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface OnSensorListener {
    void onAccelerateStepChanged(int step);

    void onCountStepChanged(int step);

    void onDiffChanged(float diff);

    void onOrientationChanged(float x);

    void onScreenState(int state);

    void onStepChanged(int step);
}
