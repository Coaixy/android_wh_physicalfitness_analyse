package com.zjwh.android_wh_physicalfitness.listener;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.hihonor.adsdk.base.g.j.e.a;
import com.umeng.analytics.pro.bm;
import com.zjwh.android_wh_physicalfitness.utils.sport.sensor.SensorDiag;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class StepDetectorListener implements BaseSensorListener, SensorEventListener {
    private Context context;
    private OnStepListener mOnStepListener;
    private SensorManager sensorManager;

    public StepDetectorListener(Context context) {
        this.context = context;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        int round = Math.round(event.values[0]);
        if (round > 0) {
            this.mOnStepListener.onStepChanged(round);
        }
    }

    public void setOnStepListener(OnStepListener onStepListener) {
        this.mOnStepListener = onStepListener;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.BaseSensorListener
    public boolean start() {
        String str;
        StringBuilder sb = new StringBuilder();
        SensorManager sensorManager = (SensorManager) this.context.getApplicationContext().getSystemService(bm.ac);
        this.sensorManager = sensorManager;
        boolean z = false;
        if (sensorManager == null) {
            sb.append("sensor_manager_null");
        } else {
            Sensor defaultSensor = sensorManager.getDefaultSensor(18);
            if (defaultSensor == null) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append("default_null");
            }
            if (defaultSensor == null) {
                List<Sensor> sensorList = this.sensorManager.getSensorList(18);
                if (sensorList == null || sensorList.isEmpty()) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append("list_empty");
                } else {
                    defaultSensor = sensorList.get(0);
                }
            }
            if (defaultSensor != null) {
                try {
                    this.sensorManager.registerListener(this, defaultSensor, 2);
                    z = true;
                } catch (Exception e) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append("register_fail:");
                    sb.append(e.getClass().getSimpleName());
                }
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(a.InterfaceC0463a.hnadsd, "step_listener_register");
            jSONObject.put("sensor_type", String.valueOf(18));
            jSONObject.put("sensor_alias", "step_detector");
            jSONObject.put("register_success", z);
            if (sb.length() > 0) {
                jSONObject.put("fail_reason_code", sb.toString());
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("单步检测传感器(STEP_DETECTOR)是否可用");
            sb2.append(z);
            if (sb.length() > 0) {
                str = "，原因:" + ((Object) sb);
            } else {
                str = "";
            }
            sb2.append(str);
            jSONObject.put("message", sb2.toString());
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
