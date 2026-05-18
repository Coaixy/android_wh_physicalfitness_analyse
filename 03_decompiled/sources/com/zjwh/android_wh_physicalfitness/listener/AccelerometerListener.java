package com.zjwh.android_wh_physicalfitness.listener;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.hihonor.adsdk.base.g.j.e.a;
import com.umeng.analytics.pro.bm;
import com.zjwh.android_wh_physicalfitness.utils.sport.sensor.SensorDiag;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AccelerometerListener implements BaseSensorListener, SensorEventListener {
    private Context context;
    private OnStepListener mOnStepListener;
    private SensorManager sensorManager;
    private float[] oriValues = new float[3];
    private final int ValueNum = 4;
    private float[] tempValue = new float[4];
    private int tempCount = 0;
    private boolean isDirectionUp = false;
    private int continueUpCount = 0;
    private int continueUpFormerCount = 0;
    private float peakOfWave = 0.0f;
    private float valleyOfWave = 0.0f;
    private long timeOfThisPeak = 0;
    private float gravityOld = 0.0f;
    private float ThreadValue = 2.0f;

    public AccelerometerListener(Context context) {
        this.context = context;
    }

    private float averageValue(float[] value, int n) {
        float f = 0.0f;
        for (int i = 0; i < n; i++) {
            f += value[i];
        }
        float f2 = f / 4.0f;
        if (f2 >= 8.0f) {
            return 4.3f;
        }
        if (f2 >= 7.0f && f2 < 8.0f) {
            return 3.3f;
        }
        if (f2 < 4.0f || f2 >= 7.0f) {
            return (f2 < 3.0f || f2 >= 4.0f) ? 1.3f : 2.0f;
        }
        return 2.3f;
    }

    private void detectorNewStep(float values) {
        float f = this.gravityOld;
        if (f == 0.0f) {
            this.gravityOld = values;
        } else if (detectorPeak(values, f)) {
            long j = this.timeOfThisPeak;
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = currentTimeMillis - j;
            long j3 = 250;
            if (j2 >= j3 && this.peakOfWave - this.valleyOfWave >= this.ThreadValue) {
                this.timeOfThisPeak = currentTimeMillis;
                this.mOnStepListener.onStepChanged(1);
            }
            if (j2 >= j3) {
                float f2 = this.peakOfWave;
                float f3 = this.valleyOfWave;
                if (f2 - f3 >= 1.3f) {
                    this.timeOfThisPeak = currentTimeMillis;
                    this.ThreadValue = peakValleyThread(f2 - f3);
                }
            }
        }
        this.gravityOld = values;
    }

    private boolean detectorPeak(float newValue, float oldValue) {
        boolean z = this.isDirectionUp;
        if (newValue >= oldValue) {
            this.isDirectionUp = true;
            this.continueUpCount++;
        } else {
            this.continueUpFormerCount = this.continueUpCount;
            this.continueUpCount = 0;
            this.isDirectionUp = false;
        }
        boolean z2 = this.isDirectionUp;
        if (!z2 && z && (this.continueUpFormerCount >= 2 || oldValue >= 20.0f)) {
            this.peakOfWave = oldValue;
            return true;
        }
        if (!z && z2) {
            this.valleyOfWave = oldValue;
        }
        return false;
    }

    private float peakValleyThread(float value) {
        float f = this.ThreadValue;
        int i = this.tempCount;
        if (i < 4) {
            this.tempValue[i] = value;
            this.tempCount = i + 1;
            return f;
        }
        float averageValue = averageValue(this.tempValue, 4);
        float[] fArr = this.tempValue;
        System.arraycopy(fArr, 1, fArr, 0, 3);
        this.tempValue[3] = value;
        return averageValue;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        System.arraycopy(event.values, 0, this.oriValues, 0, 3);
        float[] fArr = this.oriValues;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        detectorNewStep((float) Math.sqrt((f * f) + (f2 * f2) + (f3 * f3)));
    }

    public void setOnStepListener(OnStepListener onStepListener) {
        this.mOnStepListener = onStepListener;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.BaseSensorListener
    public boolean start() {
        String str;
        SensorManager sensorManager = (SensorManager) this.context.getApplicationContext().getSystemService(bm.ac);
        this.sensorManager = sensorManager;
        boolean z = false;
        if (sensorManager == null) {
            str = "sensor_manager_null";
        } else {
            Sensor defaultSensor = sensorManager.getDefaultSensor(1);
            if (defaultSensor != null) {
                try {
                    this.sensorManager.registerListener(this, defaultSensor, 2);
                    str = null;
                    z = true;
                } catch (Exception e) {
                    str = "register_exception:" + e.getClass().getSimpleName();
                }
            } else {
                str = "default_null";
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(a.InterfaceC0463a.hnadsd, "step_listener_register");
            jSONObject.put("sensor_type", String.valueOf(1));
            jSONObject.put("sensor_alias", "accelerometer");
            jSONObject.put("register_success", z);
            if (str != null) {
                jSONObject.put("fail_reason_code", str);
            }
            jSONObject.put("message", "加速度传感器是否成功" + z);
            SensorDiag.emitSportSensorDiag(this.context, jSONObject);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return z;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.BaseSensorListener
    public void stop() {
        try {
            SensorManager sensorManager = this.sensorManager;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
