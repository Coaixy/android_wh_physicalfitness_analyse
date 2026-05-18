package com.zjwh.android_wh_physicalfitness.utils.sport.sensor;

import android.content.Context;
import com.huawei.openalliance.ad.constant.br;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\b\u0010\u000e\u001a\u00020\u0006H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/sensor/SensorManager;", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/sensor/ISensorManager;", "()V", "mSensorListener", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/sensor/MySensorListener;", "initSensor", "", "context", "Landroid/content/Context;", "onDestroy", "setCallback", br.f.L, "Lcom/zjwh/android_wh_physicalfitness/utils/sport/sensor/OnSensorListener;", "startSensor", "stopSensor", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SensorManager implements ISensorManager {

    @Nullable
    private MySensorListener mSensorListener;

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.ISensorManager
    public void initSensor(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mSensorListener = new MySensorListener(context.getApplicationContext());
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.ISensorManager
    public void onDestroy() {
        MySensorListener mySensorListener = this.mSensorListener;
        if (mySensorListener != null) {
            mySensorListener.stop();
        }
        this.mSensorListener = null;
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.ISensorManager
    public void setCallback(@NotNull OnSensorListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MySensorListener mySensorListener = this.mSensorListener;
        if (mySensorListener != null) {
            mySensorListener.setOnSensorListener(callback);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.ISensorManager
    public void startSensor() {
        MySensorListener mySensorListener = this.mSensorListener;
        if (mySensorListener != null) {
            mySensorListener.start();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.ISensorManager
    public void stopSensor() {
        MySensorListener mySensorListener = this.mSensorListener;
        if (mySensorListener != null) {
            mySensorListener.stop();
        }
    }
}
