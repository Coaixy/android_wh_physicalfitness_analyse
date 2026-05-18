package com.life.humanaction.staisport.utils.sensor;

import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import com.life.humanaction.staisport.utils.sensor.AngleCalibrateSensor;
import com.life.humanaction.staisport.utils.sensor.ShakeSensor;
import com.umeng.analytics.pro.bm;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001!B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0016J\u0018\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0016H\u0002J\u0006\u0010\u001e\u001a\u00020\u0016J\u000e\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010 \u001a\u00020\u0016H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/life/humanaction/staisport/utils/sensor/SensorHelp;", "Landroidx/lifecycle/LifecycleEventObserver;", "mContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "accelerometerSensor", "Landroid/hardware/Sensor;", "angleCalibrateSensor", "Lcom/life/humanaction/staisport/utils/sensor/AngleCalibrateSensor;", "canRegisterAngleSensor", "", "canRegisterShakeSensor", "gyroscopeSensor", "isRegistered", "magneticSensor", "sensorCallback", "Lcom/life/humanaction/staisport/utils/sensor/SensorHelp$ISensorCallback;", "sensorService", "Landroid/hardware/SensorManager;", "shakeSensor", "Lcom/life/humanaction/staisport/utils/sensor/ShakeSensor;", "closeAngleCalibrateSensor", "", "complete", "onStateChanged", "source", "Landroidx/lifecycle/LifecycleOwner;", "event", "Landroidx/lifecycle/Lifecycle$Event;", "registerListener", "registerServer", "setSensorCallback", "unregisterListener", "ISensorCallback", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class SensorHelp implements LifecycleEventObserver {

    @Nullable
    private Sensor accelerometerSensor;

    @NotNull
    private AngleCalibrateSensor angleCalibrateSensor;
    private boolean canRegisterAngleSensor;
    private boolean canRegisterShakeSensor;

    @Nullable
    private Sensor gyroscopeSensor;
    private boolean isRegistered;

    @Nullable
    private Sensor magneticSensor;

    @Nullable
    private ISensorCallback sensorCallback;

    @Nullable
    private SensorManager sensorService;

    @NotNull
    private ShakeSensor shakeSensor;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/life/humanaction/staisport/utils/sensor/SensorHelp$ISensorCallback;", "Lcom/life/humanaction/staisport/utils/sensor/ShakeSensor$ShakeSensorCallback;", "Lcom/life/humanaction/staisport/utils/sensor/AngleCalibrateSensor$AngleCalibrateSensorCallback;", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface ISensorCallback extends ShakeSensor.ShakeSensorCallback, AngleCalibrateSensor.AngleCalibrateSensorCallback {
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SensorHelp(@NotNull Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Object systemService = mContext.getSystemService(bm.ac);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        this.sensorService = (SensorManager) systemService;
        this.shakeSensor = new ShakeSensor();
        this.angleCalibrateSensor = new AngleCalibrateSensor(AiSDKExtKt.isLandScape((Activity) mContext));
        this.canRegisterAngleSensor = true;
        SensorManager sensorManager = this.sensorService;
        this.gyroscopeSensor = sensorManager != null ? sensorManager.getDefaultSensor(4) : null;
        SensorManager sensorManager2 = this.sensorService;
        this.magneticSensor = sensorManager2 != null ? sensorManager2.getDefaultSensor(2) : null;
        SensorManager sensorManager3 = this.sensorService;
        this.accelerometerSensor = sensorManager3 != null ? sensorManager3.getDefaultSensor(1) : null;
        this.shakeSensor.setSensorCallBack(new ShakeSensor.ShakeSensorCallback() { // from class: com.life.humanaction.staisport.utils.sensor.SensorHelp.1
            @Override // com.life.humanaction.staisport.utils.sensor.ShakeSensor.ShakeSensorCallback
            public void onShakeSensorCallback(boolean isShake) {
                ISensorCallback iSensorCallback = SensorHelp.this.sensorCallback;
                if (iSensorCallback != null) {
                    iSensorCallback.onShakeSensorCallback(isShake);
                }
            }
        });
        this.angleCalibrateSensor.setSensorCallback(new AngleCalibrateSensor.AngleCalibrateSensorCallback() { // from class: com.life.humanaction.staisport.utils.sensor.SensorHelp.2
            @Override // com.life.humanaction.staisport.utils.sensor.AngleCalibrateSensor.AngleCalibrateSensorCallback
            public void onAngleCalibrateSensorCallback(boolean isSuccess, float percent, int arrowStatus) {
                ISensorCallback iSensorCallback = SensorHelp.this.sensorCallback;
                if (iSensorCallback != null) {
                    iSensorCallback.onAngleCalibrateSensorCallback(isSuccess, percent, arrowStatus);
                }
            }
        });
    }

    private final void registerListener() {
        Sensor sensor;
        SensorManager sensorManager = this.sensorService;
        if (sensorManager != null) {
            Sensor sensor2 = this.gyroscopeSensor;
            if (sensor2 != null) {
                this.shakeSensor.registerShakeListener(sensorManager, sensor2);
            }
            if (!this.canRegisterAngleSensor || (sensor = this.magneticSensor) == null || this.accelerometerSensor == null) {
                return;
            }
            AngleCalibrateSensor angleCalibrateSensor = this.angleCalibrateSensor;
            Intrinsics.checkNotNull(sensor);
            Sensor sensor3 = this.accelerometerSensor;
            Intrinsics.checkNotNull(sensor3);
            angleCalibrateSensor.registerListener(sensorManager, sensor, sensor3);
        }
    }

    private final void unregisterListener() {
        SensorManager sensorManager = this.sensorService;
        if (sensorManager != null) {
            this.shakeSensor.unregisterShakeListener(sensorManager);
        }
    }

    public final void closeAngleCalibrateSensor() {
        this.canRegisterShakeSensor = true;
        this.canRegisterAngleSensor = false;
        AngleCalibrateSensor angleCalibrateSensor = this.angleCalibrateSensor;
        SensorManager sensorManager = this.sensorService;
        Intrinsics.checkNotNull(sensorManager);
        angleCalibrateSensor.unregisterListener(sensorManager);
        Sensor sensor = this.gyroscopeSensor;
        if (sensor != null) {
            ShakeSensor shakeSensor = this.shakeSensor;
            SensorManager sensorManager2 = this.sensorService;
            Intrinsics.checkNotNull(sensorManager2);
            shakeSensor.registerShakeListener(sensorManager2, sensor);
        }
    }

    public final void complete() {
        this.isRegistered = false;
        unregisterListener();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 1) {
            unregisterListener();
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            closeAngleCalibrateSensor();
        } else if (this.isRegistered) {
            registerListener();
        }
    }

    public final void registerServer() {
        registerListener();
        this.isRegistered = true;
    }

    public final void setSensorCallback(@NotNull ISensorCallback sensorCallback) {
        Intrinsics.checkNotNullParameter(sensorCallback, "sensorCallback");
        this.sensorCallback = sensorCallback;
    }
}
