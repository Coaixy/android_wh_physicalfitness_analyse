package com.yfanads.android.adx.interact;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.amap.api.services.core.AMapException;
import com.yfanads.android.utils.YFLog;
import java.util.Random;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class d implements SensorEventListener {
    public long d;
    public final a g;
    public SensorManager h;
    public Sensor i;

    /* renamed from: a, reason: collision with root package name */
    public float f12496a = 1.0f;
    public float b = 0.0f;
    public float c = 0.0f;
    public boolean e = true;
    public long f = 0;

    public interface a {
    }

    public d(com.yfanads.android.adx.interact.a aVar) {
        this.g = aVar;
    }

    public final boolean a(SensorManager sensorManager) {
        if (this.i == null) {
            Sensor defaultSensor = sensorManager.getDefaultSensor(11);
            this.i = defaultSensor;
            if (defaultSensor != null) {
                this.h = sensorManager;
                sensorManager.registerListener(this, defaultSensor, 0);
            } else {
                YFLog.error("Device does not support TYPE_ROTATION_VECTOR sensor");
            }
            if (this.i == null) {
                return false;
            }
        }
        return true;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 11) {
            float[] fArr = new float[9];
            SensorManager.getRotationMatrixFromVector(fArr, sensorEvent.values);
            SensorManager.getOrientation(fArr, new float[3]);
            long round = Math.round(Math.toDegrees(r3[0]));
            long round2 = Math.round(Math.toDegrees(r3[1]));
            long round3 = Math.round(Math.toDegrees(r3[2]));
            if (this.b == 0.0f) {
                this.b = round3;
            }
            if (this.c == 0.0f) {
                this.c = round;
            }
            if (this.d == 0) {
                this.d = round3;
            }
            double abs = Math.abs(Math.abs(this.b) - Math.abs(round3));
            int i = this.f12496a == 0.1f ? 10 : 50;
            if (this.f == 0) {
                this.f = System.currentTimeMillis();
            }
            if (System.currentTimeMillis() - this.f > 50) {
                this.f = System.currentTimeMillis();
                if (Math.abs(this.d - round3) > 100 || Math.abs(this.c - round) > 20.0f) {
                    this.e = false;
                }
                this.c = round;
                this.d = round3;
                if (abs > i * this.f12496a) {
                    if (this.e) {
                        float f = round3;
                        int i2 = f < 0.0f ? 0 : f > 0.0f ? 1 : -1;
                        ThreadPoolExecutor threadPoolExecutor = com.yfanads.android.adx.utils.b.f12509a;
                        String[] strArr = new String[6];
                        try {
                            strArr[0] = String.valueOf(new Random().nextInt(AMapException.CODE_AMAP_CLIENT_USERID_ILLEGAL) + 800);
                            strArr[1] = String.valueOf((int) round2);
                            strArr[2] = String.valueOf((int) round3);
                            strArr[3] = String.valueOf((int) round);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        com.yfanads.android.adx.interact.a aVar = (com.yfanads.android.adx.interact.a) this.g;
                        aVar.getClass();
                        com.yfanads.android.adx.utils.a.a("action hearTwist " + i2);
                        aVar.a(i2, 2, strArr);
                    }
                    this.b = round3;
                    this.e = true;
                }
            }
        }
    }

    public final void a() {
        Sensor sensor = this.i;
        if (sensor != null) {
            SensorManager sensorManager = this.h;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this, sensor);
            }
            this.h = null;
            this.i = null;
        }
    }
}
