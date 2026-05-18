package com.kwad.sdk.utils;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class bm {
    private static bm bpw;
    private SensorManager bpx;
    private final List<Integer> bpy;
    private final SparseArray<Sensor> bpz;

    private bm() {
        ArrayList arrayList = new ArrayList();
        this.bpy = arrayList;
        this.bpz = new SparseArray<>();
        arrayList.addAll(Arrays.asList(1, 9, 10, 2, 4));
    }

    public static bm Wk() {
        if (bpw == null) {
            synchronized (bm.class) {
                try {
                    if (bpw == null) {
                        bpw = new bm();
                    }
                } finally {
                }
            }
        }
        return bpw;
    }

    private static boolean Wl() {
        return !be.useSensorManagerDisable();
    }

    private boolean Wm() {
        boolean Wl = Wl();
        com.kwad.sdk.core.d.c.d("SensorManagerWrapper", "checkEnableSensor enable:" + Wl);
        if (Wl) {
            return true;
        }
        this.bpx = null;
        return false;
    }

    private SensorManager el(Context context) {
        if (this.bpx == null) {
            this.bpx = (SensorManager) context.getSystemService(com.umeng.analytics.pro.bm.ac);
        }
        return this.bpx;
    }

    private void em(Context context) {
        SensorManager el = el(context);
        com.kwad.sdk.core.d.c.w("SensorManagerWrapper", "fetchMultiSensors SensorManager.getSensorList call ");
        List<Sensor> sensorList = el.getSensorList(-1);
        if (sensorList != null) {
            Iterator<Integer> it = this.bpy.iterator();
            while (it.hasNext()) {
                int intValue = it.next().intValue();
                Iterator<Sensor> it2 = sensorList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Sensor next = it2.next();
                        if (intValue == next.getType()) {
                            this.bpz.put(intValue, next);
                            break;
                        }
                    }
                }
            }
        }
    }

    public final SensorManager checkAndObtainSensorManager(Context context) {
        if (Wm()) {
            return el(context);
        }
        return null;
    }

    public final Sensor getDefaultSensor(Context context, int i) {
        com.kwad.sdk.core.d.c.d("SensorManagerWrapper", "getDefaultSensor type:" + i);
        if (!Wm()) {
            com.kwad.sdk.core.d.c.w("SensorManagerWrapper", "getDefaultSensor checkEnableSensor not enable sensor");
            return null;
        }
        if (this.bpz.get(i) == null) {
            if (!this.bpy.contains(Integer.valueOf(i))) {
                this.bpy.add(Integer.valueOf(i));
            }
            em(context);
        }
        Sensor sensor = this.bpz.get(i);
        com.kwad.sdk.core.d.c.w("SensorManagerWrapper", "getDefaultSensor result:" + sensor);
        return sensor;
    }

    public final boolean registerListener(Context context, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        com.kwad.sdk.core.d.c.d("SensorManagerWrapper", "registerListener sensor:" + sensor + ", listener: " + sensorEventListener);
        if (!Wm()) {
            return false;
        }
        try {
            return el(context).registerListener(sensorEventListener, sensor, i);
        } catch (Exception unused) {
            return false;
        }
    }

    public final void unregisterListener(SensorEventListener sensorEventListener) {
        SensorManager sensorManager;
        com.kwad.sdk.core.d.c.d("SensorManagerWrapper", "unregisterListener listener:" + sensorEventListener);
        if (Wm() && (sensorManager = this.bpx) != null) {
            try {
                sensorManager.unregisterListener(sensorEventListener);
            } catch (Throwable unused) {
            }
        }
    }
}
