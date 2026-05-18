package com.life.humanaction.staisport.utils.sensor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.huawei.openalliance.ad.constant.br;
import com.tencent.smtt.sdk.TbsListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\n\u0018\u0000 '2\u00020\u0001:\u0002&'B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001e\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#J\u000e\u0010%\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/life/humanaction/staisport/utils/sensor/AngleCalibrateSensor;", "", "isLandScape", "", "(Z)V", "floatArray", "", "geomagnetic", "gravity", br.f.s, "com/life/humanaction/staisport/utils/sensor/AngleCalibrateSensor$listener$1", "Lcom/life/humanaction/staisport/utils/sensor/AngleCalibrateSensor$listener$1;", "maxMove", "", "maxTarget", "", "minMove", "minTarget", "sensorCallback", "Lcom/life/humanaction/staisport/utils/sensor/AngleCalibrateSensor$AngleCalibrateSensorCallback;", "getSensorCallback", "()Lcom/life/humanaction/staisport/utils/sensor/AngleCalibrateSensor$AngleCalibrateSensorCallback;", "setSensorCallback", "(Lcom/life/humanaction/staisport/utils/sensor/AngleCalibrateSensor$AngleCalibrateSensorCallback;)V", "values", "calculateAngle", "", "getArrowStatus", "data", "", "getMovePercent", "registerListener", "sensorService", "Landroid/hardware/SensorManager;", "magneticSensor", "Landroid/hardware/Sensor;", "accelerometerSensor", "unregisterListener", "AngleCalibrateSensorCallback", "Companion", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AngleCalibrateSensor {
    public static final int ARROW_DOWN = 2;
    public static final int ARROW_OK = 0;
    public static final int ARROW_UP = 1;
    private final boolean isLandScape;

    @NotNull
    private final AngleCalibrateSensor$listener$1 listener;
    private final int maxMove;
    private final float maxTarget;
    private final int minMove;
    private final float minTarget;

    @Nullable
    private AngleCalibrateSensorCallback sensorCallback;

    @NotNull
    private float[] gravity = new float[3];

    @NotNull
    private float[] geomagnetic = new float[3];

    @NotNull
    private final float[] floatArray = new float[9];

    @NotNull
    private final float[] values = new float[3];

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/life/humanaction/staisport/utils/sensor/AngleCalibrateSensor$AngleCalibrateSensorCallback;", "", "onAngleCalibrateSensorCallback", "", "isSuccess", "", "percent", "", "arrowStatus", "", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface AngleCalibrateSensorCallback {
        void onAngleCalibrateSensorCallback(boolean isSuccess, float percent, int arrowStatus);
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [com.life.humanaction.staisport.utils.sensor.AngleCalibrateSensor$listener$1] */
    public AngleCalibrateSensor(boolean z) {
        this.isLandScape = z;
        this.minMove = z ? 25 : 20;
        this.maxMove = z ? TbsListener.ErrorCode.DOWNLOAD_THROWABLE : 120;
        this.minTarget = z ? -85.0f : -80.0f;
        this.maxTarget = z ? -65.0f : -60.0f;
        this.listener = new SensorEventListener() { // from class: com.life.humanaction.staisport.utils.sensor.AngleCalibrateSensor$listener$1
            @Override // android.hardware.SensorEventListener
            public void onAccuracyChanged(@Nullable Sensor sensor, int accuracy) {
            }

            @Override // android.hardware.SensorEventListener
            public void onSensorChanged(@Nullable SensorEvent event) {
                Sensor sensor;
                boolean z2;
                Sensor sensor2;
                if (event != null && (sensor2 = event.sensor) != null && sensor2.getType() == 2) {
                    AngleCalibrateSensor angleCalibrateSensor = AngleCalibrateSensor.this;
                    float[] fArr = event.values;
                    Intrinsics.checkNotNullExpressionValue(fArr, "event.values");
                    angleCalibrateSensor.geomagnetic = fArr;
                }
                if (event == null || (sensor = event.sensor) == null || sensor.getType() != 1) {
                    return;
                }
                AngleCalibrateSensor angleCalibrateSensor2 = AngleCalibrateSensor.this;
                float[] fArr2 = event.values;
                Intrinsics.checkNotNullExpressionValue(fArr2, "event.values");
                angleCalibrateSensor2.gravity = fArr2;
                AngleCalibrateSensor angleCalibrateSensor3 = AngleCalibrateSensor.this;
                z2 = angleCalibrateSensor3.isLandScape;
                angleCalibrateSensor3.calculateAngle(z2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void calculateAngle(boolean isLandScape) {
        float movePercent;
        int arrowStatus;
        SensorManager.getRotationMatrix(this.floatArray, null, this.gravity, this.geomagnetic);
        SensorManager.getOrientation(this.floatArray, this.values);
        boolean z = false;
        Math.toDegrees(this.values[0]);
        double degrees = Math.toDegrees(this.values[1]);
        double degrees2 = Math.toDegrees(this.values[2]);
        if (isLandScape) {
            float f = this.minTarget;
            if (degrees2 <= this.maxTarget && f <= degrees2) {
                z = true;
            }
            movePercent = getMovePercent(degrees2);
            arrowStatus = getArrowStatus(degrees2);
        } else {
            float f2 = this.minTarget;
            if (degrees <= this.maxTarget && f2 <= degrees) {
                z = true;
            }
            movePercent = getMovePercent(degrees);
            arrowStatus = getArrowStatus(degrees);
        }
        AngleCalibrateSensorCallback angleCalibrateSensorCallback = this.sensorCallback;
        if (angleCalibrateSensorCallback != null) {
            angleCalibrateSensorCallback.onAngleCalibrateSensorCallback(z, movePercent, arrowStatus);
        }
    }

    private final int getArrowStatus(double data) {
        if (data < this.minTarget) {
            return 1;
        }
        return data > ((double) this.maxTarget) ? 2 : 0;
    }

    private final float getMovePercent(double data) {
        if (Math.abs(data) >= this.maxMove) {
            return 1.0f;
        }
        if (Math.abs(data) <= this.minMove) {
            return 0.0f;
        }
        return ((float) Math.abs(data)) / (this.minMove + this.maxMove);
    }

    @Nullable
    public final AngleCalibrateSensorCallback getSensorCallback() {
        return this.sensorCallback;
    }

    public final void registerListener(@NotNull SensorManager sensorService, @NotNull Sensor magneticSensor, @NotNull Sensor accelerometerSensor) {
        Intrinsics.checkNotNullParameter(sensorService, "sensorService");
        Intrinsics.checkNotNullParameter(magneticSensor, "magneticSensor");
        Intrinsics.checkNotNullParameter(accelerometerSensor, "accelerometerSensor");
        sensorService.registerListener(this.listener, magneticSensor, 3);
        sensorService.registerListener(this.listener, accelerometerSensor, 3);
    }

    public final void setSensorCallback(@Nullable AngleCalibrateSensorCallback angleCalibrateSensorCallback) {
        this.sensorCallback = angleCalibrateSensorCallback;
    }

    public final void unregisterListener(@NotNull SensorManager sensorService) {
        Intrinsics.checkNotNullParameter(sensorService, "sensorService");
        sensorService.unregisterListener(this.listener);
    }
}
