package com.byazt.kg;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.huawei.hms.push.AttributionReporter;
import com.umeng.analytics.pro.bm;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 152, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public WeakReference<dm> ix;
    public Context st;
    public Map<String, st> l = new HashMap();
    public SensorEventListener k = new SensorEventListener() { // from class: com.byazt.kg.re.1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            dm k;
            if (sensorEvent.sensor.getType() != 1 || (k = re.this.k()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", f);
                jSONObject.put("y", f2);
                jSONObject.put(bm.aH, f3);
                k.st("accelerometer_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };
    public SensorEventListener eb = new SensorEventListener() { // from class: com.byazt.kg.re.12
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            dm k;
            if (sensorEvent.sensor.getType() != 4 || (k = re.this.k()) == null) {
                return;
            }
            float degrees = (float) Math.toDegrees(sensorEvent.values[0]);
            float degrees2 = (float) Math.toDegrees(sensorEvent.values[1]);
            float degrees3 = (float) Math.toDegrees(sensorEvent.values[2]);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", degrees);
                jSONObject.put("y", degrees2);
                jSONObject.put(bm.aH, degrees3);
                k.st("gyro_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };
    public SensorEventListener re = new SensorEventListener() { // from class: com.byazt.kg.re.23
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            dm k;
            if (sensorEvent.sensor.getType() != 10 || (k = re.this.k()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", f);
                jSONObject.put("y", f2);
                jSONObject.put(bm.aH, f3);
                k.st("accelerometer_grativityless_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };
    public SensorEventListener mi = new SensorEventListener() { // from class: com.byazt.kg.re.34
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 1) {
                float[] fArr = sensorEvent.values;
                float[] fArr2 = m.ix;
                System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            } else if (sensorEvent.sensor.getType() == 2) {
                float[] fArr3 = sensorEvent.values;
                float[] fArr4 = m.l;
                System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
            }
            float[] fArr5 = m.k;
            SensorManager.getRotationMatrix(fArr5, null, m.ix, m.l);
            float[] fArr6 = m.eb;
            SensorManager.getOrientation(fArr5, fArr6);
            dm k = re.this.k();
            if (k == null) {
                return;
            }
            float f = fArr6[0];
            float f2 = fArr6[1];
            float f3 = fArr6[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("alpha", f);
                jSONObject.put("beta", f2);
                jSONObject.put("gamma", f3);
                k.st("rotation_vector_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };

    public interface st {
        JSONObject st(JSONObject jSONObject) throws Throwable;
    }

    public re(dm dmVar) {
        this.st = dmVar.getContext();
        this.ix = new WeakReference<>(dmVar);
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.byazt.kg.st eb() {
        dm k = k();
        if (k == null) {
            return null;
        }
        return k.iy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public dm k() {
        WeakReference<dm> weakReference = this.ix;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    private void l() {
        this.l.put("adInfo", new st() { // from class: com.byazt.kg.re.45
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                if (k == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject q = k.q();
                if (q != null) {
                    q.put("code", 1);
                    return q;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", -1);
                return jSONObject3;
            }
        });
        this.l.put("appInfo", new st() { // from class: com.byazt.kg.re.56
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.5.1");
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = re.this.st().iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject2.put("supportList", jSONArray);
                dm k = re.this.k();
                if (k != null) {
                    jSONObject2.put("deviceId", k.re());
                    jSONObject2.put("netType", k.e());
                    jSONObject2.put("innerAppName", k.l());
                    jSONObject2.put("appName", k.k());
                    jSONObject2.put(AttributionReporter.APP_VERSION, k.eb());
                    Map<String, String> st2 = k.st();
                    for (String str : st2.keySet()) {
                        jSONObject2.put(str, st2.get(str));
                    }
                }
                return jSONObject2;
            }
        });
        this.l.put("playableSDKInfo", new st() { // from class: com.byazt.kg.re.61
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.5.1");
                jSONObject2.put("os", "android");
                return jSONObject2;
            }
        });
        this.l.put("subscribe_app_ad", new st() { // from class: com.byazt.kg.re.62
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                com.byazt.kg.st eb = re.this.eb();
                JSONObject jSONObject2 = new JSONObject();
                if (eb == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("download_app_ad", new st() { // from class: com.byazt.kg.re.63
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                com.byazt.kg.st eb = re.this.eb();
                JSONObject jSONObject2 = new JSONObject();
                if (eb == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("isViewable", new st() { // from class: com.byazt.kg.re.2
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                if (k == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("viewStatus", k.dm());
                return jSONObject3;
            }
        });
        this.l.put("getVolume", new st() { // from class: com.byazt.kg.re.3
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                if (k == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("endcard_mute", k.mi());
                return jSONObject3;
            }
        });
        this.l.put("getScreenSize", new st() { // from class: com.byazt.kg.re.4
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                if (k == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject f = k.f();
                f.put("code", 1);
                return f;
            }
        });
        this.l.put("start_accelerometer_observer", new st() { // from class: com.byazt.kg.re.5
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int i = 2;
                if (jSONObject != null) {
                    try {
                        i = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        mi.st("PlayableJsBridge", "invoke start_accelerometer_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                m.st(re.this.st, re.this.k, i);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("close_accelerometer_observer", new st() { // from class: com.byazt.kg.re.6
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    m.st(re.this.st, re.this.k);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    mi.st("PlayableJsBridge", "invoke close_accelerometer_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.l.put("start_gyro_observer", new st() { // from class: com.byazt.kg.re.7
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int i = 2;
                if (jSONObject != null) {
                    try {
                        i = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        mi.st("PlayableJsBridge", "invoke start_gyro_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                m.ix(re.this.st, re.this.eb, i);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("close_gyro_observer", new st() { // from class: com.byazt.kg.re.8
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    m.st(re.this.st, re.this.eb);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    mi.st("PlayableJsBridge", "invoke close_gyro_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.l.put("start_accelerometer_grativityless_observer", new st() { // from class: com.byazt.kg.re.9
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int i = 2;
                if (jSONObject != null) {
                    try {
                        i = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        mi.st("PlayableJsBridge", "invoke start_accelerometer_grativityless_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                m.l(re.this.st, re.this.re, i);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("close_accelerometer_grativityless_observer", new st() { // from class: com.byazt.kg.re.10
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    m.st(re.this.st, re.this.re);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    mi.st("PlayableJsBridge", "invoke close_accelerometer_grativityless_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.l.put("start_rotation_vector_observer", new st() { // from class: com.byazt.kg.re.11
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int i = 2;
                if (jSONObject != null) {
                    try {
                        i = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        mi.st("PlayableJsBridge", "invoke start_rotation_vector_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                m.k(re.this.st, re.this.mi, i);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("close_rotation_vector_observer", new st() { // from class: com.byazt.kg.re.13
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    m.st(re.this.st, re.this.mi);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    mi.st("PlayableJsBridge", "invoke close_rotation_vector_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.l.put("device_shake", new st() { // from class: com.byazt.kg.re.14
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    m.st(re.this.st, 300L);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    mi.st("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.l.put("device_shake_short", new st() { // from class: com.byazt.kg.re.15
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    m.st(re.this.st, 150L);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    mi.st("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.l.put("playable_style", new st() { // from class: com.byazt.kg.re.16
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject ix = k.ix();
                ix.put("code", 1);
                return ix;
            }
        });
        this.l.put("sendReward", new st() { // from class: com.byazt.kg.re.17
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.jf();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("webview_time_track", new st() { // from class: com.byazt.kg.re.18
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                return new JSONObject();
            }
        });
        this.l.put("playable_event", new st() { // from class: com.byazt.kg.re.19
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null || jSONObject == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.ix(jSONObject.optString("event", null), jSONObject.optJSONObject("params"));
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("reportAd", new st() { // from class: com.byazt.kg.re.20
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("close", new st() { // from class: com.byazt.kg.re.21
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("openAdLandPageLinks", new st() { // from class: com.byazt.kg.re.22
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("get_viewport", new st() { // from class: com.byazt.kg.re.24
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject g = k.g();
                g.put("code", 1);
                return g;
            }
        });
        this.l.put("jssdk_load_finish", new st() { // from class: com.byazt.kg.re.25
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.z();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_material_render_result", new st() { // from class: com.byazt.kg.re.26
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.v(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("detect_change_playable_click", new st() { // from class: com.byazt.kg.re.27
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject lg = k.lg();
                lg.put("code", 1);
                return lg;
            }
        });
        this.l.put("check_camera_permission", new st() { // from class: com.byazt.kg.re.28
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject sl = k.sl();
                sl.put("code", 1);
                return sl;
            }
        });
        this.l.put("check_external_storage", new st() { // from class: com.byazt.kg.re.29
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject t = k.t();
                if (t.isNull("result")) {
                    t.put("code", -1);
                } else {
                    t.put("code", 1);
                }
                return t;
            }
        });
        this.l.put("playable_open_camera", new st() { // from class: com.byazt.kg.re.30
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.st(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_pick_photo", new st() { // from class: com.byazt.kg.re.31
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.ix(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_download_media_in_photos", new st() { // from class: com.byazt.kg.re.32
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.l(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_preventTouchEvent", new st() { // from class: com.byazt.kg.re.33
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.k(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_settings_info", new st() { // from class: com.byazt.kg.re.35
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject ax = k.ax();
                ax.put("code", 1);
                return ax;
            }
        });
        this.l.put("playable_load_main_scene", new st() { // from class: com.byazt.kg.re.36
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.i();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_enter_section", new st() { // from class: com.byazt.kg.re.37
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.re(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_end", new st() { // from class: com.byazt.kg.re.38
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.p();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_finish_play_playable", new st() { // from class: com.byazt.kg.re.39
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.x();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_transfrom_module_show", new st() { // from class: com.byazt.kg.re.40
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.c();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_transfrom_module_change_color", new st() { // from class: com.byazt.kg.re.41
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.dw();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_set_scroll_rect", new st() { // from class: com.byazt.kg.re.42
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_click_area", new st() { // from class: com.byazt.kg.re.43
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.mi(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_real_play_start", new st() { // from class: com.byazt.kg.re.44
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_material_first_frame_show", new st() { // from class: com.byazt.kg.re.46
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.gi();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_stuck_check_pong", new st() { // from class: com.byazt.kg.re.47
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.qj();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_material_adnormal_mask", new st() { // from class: com.byazt.kg.re.48
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                k.dm(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_long_press_panel", new st() { // from class: com.byazt.kg.re.49
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_alpha_player_play", new st() { // from class: com.byazt.kg.re.50
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_transfrom_module_highlight", new st() { // from class: com.byazt.kg.re.51
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_send_click_event", new st() { // from class: com.byazt.kg.re.52
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_query_media_permission_declare", new st() { // from class: com.byazt.kg.re.53
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject lg = k.lg(jSONObject);
                lg.put("code", 1);
                return lg;
            }
        });
        this.l.put("playable_query_media_permission_enable", new st() { // from class: com.byazt.kg.re.54
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                dm k = re.this.k();
                JSONObject jSONObject2 = new JSONObject();
                if (k == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject m = k.m(jSONObject);
                m.put("code", 1);
                return m;
            }
        });
        this.l.put("playable_apply_media_permission", new st() { // from class: com.byazt.kg.re.55
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                com.byazt.kg.st eb = re.this.eb();
                JSONObject jSONObject2 = new JSONObject();
                if (eb == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_start_kws", new st() { // from class: com.byazt.kg.re.57
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                com.byazt.kg.st eb = re.this.eb();
                JSONObject jSONObject2 = new JSONObject();
                if (eb == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_close_kws", new st() { // from class: com.byazt.kg.re.58
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                com.byazt.kg.st eb = re.this.eb();
                JSONObject jSONObject2 = new JSONObject();
                if (eb == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_video_preload_task_add", new st() { // from class: com.byazt.kg.re.59
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                com.byazt.kg.st eb = re.this.eb();
                JSONObject jSONObject2 = new JSONObject();
                if (eb == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.l.put("playable_video_preload_task_cancel", new st() { // from class: com.byazt.kg.re.60
            @Override // com.byazt.kg.re.st
            public JSONObject st(JSONObject jSONObject) throws Throwable {
                com.byazt.kg.st eb = re.this.eb();
                JSONObject jSONObject2 = new JSONObject();
                if (eb == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
    }

    public void ix() {
        m.st(this.st, this.k);
        m.st(this.st, this.eb);
        m.st(this.st, this.re);
        m.st(this.st, this.mi);
    }

    public Set<String> st() {
        return this.l.keySet();
    }

    public JSONObject st(String str, JSONObject jSONObject) {
        try {
            st stVar = this.l.get(str);
            if (stVar == null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            return stVar.st(jSONObject);
        } catch (Throwable th) {
            mi.st("PlayableJsBridge", "invoke error", th);
            return null;
        }
    }
}
