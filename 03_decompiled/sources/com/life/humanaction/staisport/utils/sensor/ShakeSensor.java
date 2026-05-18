package com.life.humanaction.staisport.utils.sensor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.google.android.exoplayer2.ExoPlayer;
import com.life.humanaction.staisport.utils.sensor.ShakeSensor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000/\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\n\u0018\u00002\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/life/humanaction/staisport/utils/sensor/ShakeSensor;", "", "()V", "sensorCallBack", "Lcom/life/humanaction/staisport/utils/sensor/ShakeSensor$ShakeSensorCallback;", "getSensorCallBack", "()Lcom/life/humanaction/staisport/utils/sensor/ShakeSensor$ShakeSensorCallback;", "setSensorCallBack", "(Lcom/life/humanaction/staisport/utils/sensor/ShakeSensor$ShakeSensorCallback;)V", "shakeListener", "com/life/humanaction/staisport/utils/sensor/ShakeSensor$shakeListener$1", "Lcom/life/humanaction/staisport/utils/sensor/ShakeSensor$shakeListener$1;", "registerShakeListener", "", "sensorService", "Landroid/hardware/SensorManager;", "gyroscopeSensor", "Landroid/hardware/Sensor;", "unregisterShakeListener", "ShakeSensorCallback", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ShakeSensor {

    @Nullable
    private ShakeSensorCallback sensorCallBack;

    @NotNull
    private final ShakeSensor$shakeListener$1 shakeListener = new SensorEventListener() { // from class: com.life.humanaction.staisport.utils.sensor.ShakeSensor$shakeListener$1
        private long callbackTimeStamp;
        private final float criticalValue = 0.5f;

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(@Nullable Sensor sensor, int accuracy) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(@Nullable SensorEvent event) {
            if (event != null) {
                ShakeSensor shakeSensor = ShakeSensor.this;
                boolean z = Math.abs(event.values[0]) > this.criticalValue || Math.abs(event.values[1]) > this.criticalValue || Math.abs(event.values[2]) > this.criticalValue;
                if (System.currentTimeMillis() - this.callbackTimeStamp >= ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                    ShakeSensor.ShakeSensorCallback sensorCallBack = shakeSensor.getSensorCallBack();
                    if (sensorCallBack != null) {
                        sensorCallBack.onShakeSensorCallback(z);
                    }
                    this.callbackTimeStamp = System.currentTimeMillis();
                }
            }
        }
    };

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/life/humanaction/staisport/utils/sensor/ShakeSensor$ShakeSensorCallback;", "", "onShakeSensorCallback", "", "isShake", "", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface ShakeSensorCallback {
        void onShakeSensorCallback(boolean isShake);
    }

    @Nullable
    public final ShakeSensorCallback getSensorCallBack() {
        return this.sensorCallBack;
    }

    public final void registerShakeListener(@NotNull SensorManager sensorService, @NotNull Sensor gyroscopeSensor) {
        Intrinsics.checkNotNullParameter(sensorService, "sensorService");
        Intrinsics.checkNotNullParameter(gyroscopeSensor, "gyroscopeSensor");
        sensorService.registerListener(this.shakeListener, gyroscopeSensor, 3);
    }

    public final void setSensorCallBack(@Nullable ShakeSensorCallback shakeSensorCallback) {
        this.sensorCallBack = shakeSensorCallback;
    }

    public final void unregisterShakeListener(@NotNull SensorManager sensorService) {
        Intrinsics.checkNotNullParameter(sensorService, "sensorService");
        sensorService.unregisterListener(this.shakeListener);
    }
}
