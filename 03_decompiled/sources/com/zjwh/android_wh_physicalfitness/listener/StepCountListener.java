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
public class StepCountListener implements BaseSensorListener, SensorEventListener {
    private Context context;
    private float lastStepCount;
    private OnStepListener mOnStepListener;
    private SensorManager sensorManager;

    public StepCountListener(Context context) {
        this.context = context;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        float f = event.values[0];
        float f2 = this.lastStepCount;
        boolean z = f2 == 0.0f;
        if (f2 == 0.0f || f2 > f) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(a.InterfaceC0463a.hnadsd, "step_counter_baseline_reset");
                jSONObject.put("last_step_count", this.lastStepCount);
                jSONObject.put("cur_step_count", f);
                jSONObject.put("is_first_callback", z);
                SensorDiag.emitSportSensorDiag(this.context, jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            this.lastStepCount = f;
        }
        this.mOnStepListener.onStepChanged((int) (f - this.lastStepCount));
        this.lastStepCount = f;
    }

    public void setOnStepListener(OnStepListener onStepListener) {
        this.mOnStepListener = onStepListener;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.BaseSensorListener
    public boolean start() {
        String str;
        this.lastStepCount = 0.0f;
        SensorManager sensorManager = (SensorManager) this.context.getApplicationContext().getSystemService(bm.ac);
        this.sensorManager = sensorManager;
        boolean z = false;
        if (sensorManager == null) {
            str = "sensor_manager_null";
        } else {
            Sensor defaultSensor = sensorManager.getDefaultSensor(19);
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
            jSONObject.put("sensor_type", String.valueOf(19));
            jSONObject.put("sensor_alias", "step_counter");
            jSONObject.put("register_success", z);
            if (str != null) {
                jSONObject.put("fail_reason_code", str);
            }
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
