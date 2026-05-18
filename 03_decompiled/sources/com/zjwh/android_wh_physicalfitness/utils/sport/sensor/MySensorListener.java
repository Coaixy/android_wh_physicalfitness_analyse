package com.zjwh.android_wh_physicalfitness.utils.sport.sensor;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.hihonor.adsdk.base.g.j.e.a;
import com.umeng.analytics.pro.bm;
import com.zjwh.android_wh_physicalfitness.listener.AccelerometerListener;
import com.zjwh.android_wh_physicalfitness.listener.OnStepListener;
import com.zjwh.android_wh_physicalfitness.listener.StepCountListener;
import com.zjwh.android_wh_physicalfitness.listener.StepDetectorListener;
import com.zjwh.android_wh_physicalfitness.receiver.ScreenStatusController;
import com.zjwh.android_wh_physicalfitness.receiver.ScreenStatusListener;
import com.zjwh.android_wh_physicalfitness.utils.SportLogUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class MySensorListener implements SensorEventListener, ScreenStatusListener {
    public static final int SCREEN_OFF = 2;
    public static final int SCREEN_ON = 1;
    public static final int SCREEN_USER_PRESENT = 3;
    private static final String TAG = "MySensorListener";
    private AccelerometerListener accelerometerListener;
    private Context context;
    private ScreenStatusController controller;
    private boolean isAccelerometerUseAbel;
    private boolean isStepCountUseAble;
    private boolean isStepUseAble;
    private float lastX;
    private OnSensorListener onSensorListener;
    private android.hardware.SensorManager sensorManager;
    private StepCountListener stepCountListener;
    private StepDetectorListener stepDetectorListener;

    public MySensorListener(Context context) {
        this.context = context;
        StepCountListener stepCountListener = new StepCountListener(context);
        this.stepCountListener = stepCountListener;
        stepCountListener.setOnStepListener(new OnStepListener() { // from class: com.zjwh.android_wh_physicalfitness.utils.sport.sensor.MySensorListener.1
            @Override // com.zjwh.android_wh_physicalfitness.listener.OnStepListener
            public void onDiffChanged(float diff) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.listener.OnStepListener
            public void onStepChanged(int step) {
                if (MySensorListener.this.onSensorListener != null) {
                    MySensorListener.this.onSensorListener.onCountStepChanged(step);
                }
            }
        });
        StepDetectorListener stepDetectorListener = new StepDetectorListener(context);
        this.stepDetectorListener = stepDetectorListener;
        stepDetectorListener.setOnStepListener(new OnStepListener() { // from class: com.zjwh.android_wh_physicalfitness.utils.sport.sensor.MySensorListener.2
            @Override // com.zjwh.android_wh_physicalfitness.listener.OnStepListener
            public void onDiffChanged(float diff) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.listener.OnStepListener
            public void onStepChanged(int step) {
                if (MySensorListener.this.onSensorListener != null) {
                    MySensorListener.this.onSensorListener.onStepChanged(step);
                }
            }
        });
        AccelerometerListener accelerometerListener = new AccelerometerListener(context);
        this.accelerometerListener = accelerometerListener;
        accelerometerListener.setOnStepListener(new OnStepListener() { // from class: com.zjwh.android_wh_physicalfitness.utils.sport.sensor.MySensorListener.3
            @Override // com.zjwh.android_wh_physicalfitness.listener.OnStepListener
            public void onDiffChanged(float diff) {
                if (MySensorListener.this.onSensorListener != null) {
                    MySensorListener.this.onSensorListener.onDiffChanged(diff);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.listener.OnStepListener
            public void onStepChanged(int step) {
                if (MySensorListener.this.onSensorListener != null) {
                    MySensorListener.this.onSensorListener.onAccelerateStepChanged(step);
                }
            }
        });
        ScreenStatusController screenStatusController = new ScreenStatusController(context);
        this.controller = screenStatusController;
        screenStatusController.setScreenStatusListener(this);
    }

    private void emitSportSensorDiag(JSONObject body) {
        SensorDiag.emitSportSensorDiag(this.context, body);
    }

    private void emitStepRegisterResult(String sensorType, String registerPath, boolean sensorExists, boolean registerSuccess, String failReasonCode) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(a.InterfaceC0463a.hnadsd, "step_register_result");
            jSONObject.put("sensor_type", sensorType);
            if (registerPath != null) {
                jSONObject.put("register_path", registerPath);
            }
            jSONObject.put("sensor_exists", sensorExists);
            jSONObject.put("register_success", registerSuccess);
            if (failReasonCode != null && !failReasonCode.isEmpty()) {
                jSONObject.put("fail_reason_code", failReasonCode);
            }
            emitSportSensorDiag(jSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.receiver.ScreenStatusListener
    public void onScreenOff() {
        OnSensorListener onSensorListener = this.onSensorListener;
        if (onSensorListener != null) {
            onSensorListener.onScreenState(2);
        }
        if (this.stepCountListener == null || !this.isStepCountUseAble) {
            return;
        }
        try {
            Sensor defaultSensor = this.sensorManager.getDefaultSensor(19);
            if (defaultSensor != null) {
                this.sensorManager.unregisterListener(this.stepCountListener);
                this.sensorManager.registerListener(this.stepCountListener, defaultSensor, 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.receiver.ScreenStatusListener
    public void onScreenOn() {
        OnSensorListener onSensorListener = this.onSensorListener;
        if (onSensorListener != null) {
            onSensorListener.onScreenState(1);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        OnSensorListener onSensorListener;
        synchronized (this) {
            try {
                if (event.sensor.getType() == 3) {
                    float f = event.values[0];
                    if (Math.abs(f - this.lastX) > 1.0d && (onSensorListener = this.onSensorListener) != null) {
                        onSensorListener.onOrientationChanged(f);
                    }
                    this.lastX = f;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setOnSensorListener(OnSensorListener onSensorListener) {
        this.onSensorListener = onSensorListener;
    }

    public void start() {
        String str;
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(a.InterfaceC0463a.hnadsd, "step_start_begin");
            emitSportSensorDiag(jSONObject);
            android.hardware.SensorManager sensorManager = (android.hardware.SensorManager) this.context.getApplicationContext().getSystemService(bm.ac);
            this.sensorManager = sensorManager;
            if (sensorManager == null) {
                emitStepRegisterResult("SensorManager", "system_service", false, false, "sensor_manager_null");
                jSONArray.put("sensor_manager_null");
            } else {
                emitStepRegisterResult("SensorManager", "system_service", true, true, null);
            }
            android.hardware.SensorManager sensorManager2 = this.sensorManager;
            Sensor defaultSensor = sensorManager2 != null ? sensorManager2.getDefaultSensor(3) : null;
            android.hardware.SensorManager sensorManager3 = this.sensorManager;
            if (sensorManager3 != null) {
                boolean z = true;
                boolean z2 = defaultSensor != null;
                if (defaultSensor != null) {
                    try {
                        sensorManager3.registerListener(this, defaultSensor, 2);
                        str = null;
                    } catch (Exception e) {
                        str = "register_exception:" + e.getClass().getSimpleName();
                        jSONArray.put(str);
                    }
                    emitStepRegisterResult(String.valueOf(3), "orientation", z2, z, str);
                } else {
                    str = "default_null";
                }
                z = false;
                emitStepRegisterResult(String.valueOf(3), "orientation", z2, z, str);
            }
            ScreenStatusController screenStatusController = this.controller;
            if (screenStatusController != null) {
                screenStatusController.startListen();
            }
            StepCountListener stepCountListener = this.stepCountListener;
            if (stepCountListener != null) {
                this.isStepCountUseAble = stepCountListener.start();
            }
            StepDetectorListener stepDetectorListener = this.stepDetectorListener;
            if (stepDetectorListener != null) {
                this.isStepUseAble = stepDetectorListener.start();
            }
            AccelerometerListener accelerometerListener = this.accelerometerListener;
            if (accelerometerListener != null) {
                this.isAccelerometerUseAbel = accelerometerListener.start();
            }
            SportLogUtils.getInstanceLog().writeLogToSDCard("开始跑步记步监听 是否支持步数传感器：" + this.isStepUseAble + " 是否支持加速度传感器：" + this.isAccelerometerUseAbel);
            try {
                emitSportSensorDiag(new JSONObject().put(a.InterfaceC0463a.hnadsd, "step_listen_start").put("step_detector_available", this.isStepUseAble).put("step_counter_available", this.isStepCountUseAble).put("accelerometer_available", this.isAccelerometerUseAbel));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(a.InterfaceC0463a.hnadsd, "step_start_end");
                jSONObject2.put("step_detector_available", this.isStepUseAble);
                jSONObject2.put("step_counter_available", this.isStepCountUseAble);
                jSONObject2.put("accelerometer_available", this.isAccelerometerUseAbel);
                jSONObject2.put("fail_reasons", jSONArray);
                emitSportSensorDiag(jSONObject2);
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        } catch (Exception e4) {
            e4.printStackTrace();
            try {
                emitSportSensorDiag(new JSONObject().put(a.InterfaceC0463a.hnadsd, "step_listen_start_error").put("message", e4.getMessage() != null ? e4.getMessage() : "").put("exception", e4.getClass().getSimpleName()));
            } catch (JSONException e5) {
                e5.printStackTrace();
            }
            SportLogUtils.getInstanceLog().writeLogToSDCard("跑步记步监听启动出现异常");
        }
    }

    public void stop() {
        android.hardware.SensorManager sensorManager = this.sensorManager;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        ScreenStatusController screenStatusController = this.controller;
        if (screenStatusController != null) {
            screenStatusController.stopListen();
        }
        AccelerometerListener accelerometerListener = this.accelerometerListener;
        if (accelerometerListener != null && this.isAccelerometerUseAbel) {
            accelerometerListener.stop();
        }
        StepCountListener stepCountListener = this.stepCountListener;
        if (stepCountListener != null && this.isStepCountUseAble) {
            stepCountListener.stop();
        }
        StepDetectorListener stepDetectorListener = this.stepDetectorListener;
        if (stepDetectorListener == null || !this.isStepUseAble) {
            return;
        }
        stepDetectorListener.stop();
    }

    @Override // com.zjwh.android_wh_physicalfitness.receiver.ScreenStatusListener
    public void userPresent() {
        OnSensorListener onSensorListener = this.onSensorListener;
        if (onSensorListener != null) {
            onSensorListener.onScreenState(3);
        }
    }
}
