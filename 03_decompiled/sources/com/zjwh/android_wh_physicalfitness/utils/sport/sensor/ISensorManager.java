package com.zjwh.android_wh_physicalfitness.utils.sport.sensor;

import android.content.Context;
import com.huawei.openalliance.ad.constant.br;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/sensor/ISensorManager;", "", "initSensor", "", "context", "Landroid/content/Context;", "onDestroy", "setCallback", br.f.L, "Lcom/zjwh/android_wh_physicalfitness/utils/sport/sensor/OnSensorListener;", "startSensor", "stopSensor", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface ISensorManager {
    void initSensor(@NotNull Context context);

    void onDestroy();

    void setCallback(@NotNull OnSensorListener callback);

    void startSensor();

    void stopSensor();
}
