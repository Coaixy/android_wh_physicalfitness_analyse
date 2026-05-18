package com.huawei.hms.ads;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jq implements SensorEventListener {
    private static final String Code = "RotateDetector";
    private final float[] B;
    private float[] C = new float[3];
    private Sensor I;
    private SensorManager V;
    private a Z;

    public interface a {
        void Code(double d, double d2, double d3);
    }

    public jq(Context context) {
        float[] fArr = new float[16];
        this.B = fArr;
        SensorManager sensorManager = (SensorManager) context.getSystemService(com.umeng.analytics.pro.bm.ac);
        this.V = sensorManager;
        this.I = sensorManager.getDefaultSensor(15);
        fArr[0] = 1.0f;
        fArr[4] = 1.0f;
        fArr[8] = 1.0f;
        fArr[12] = 1.0f;
    }

    public void Code() {
        try {
            this.V.registerListener(this, this.I, 3);
        } catch (Throwable th) {
            fh.I(Code, "registerListener exception: %s", th.getClass().getSimpleName());
        }
    }

    public void V() {
        try {
            this.V.unregisterListener(this, this.I);
            this.Z = null;
        } catch (Throwable th) {
            fh.I(Code, "unregister err: %s", th.getClass().getSimpleName());
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 15) {
            SensorManager.getRotationMatrixFromVector(this.B, sensorEvent.values);
            SensorManager.getOrientation(this.B, this.C);
            double degrees = Math.toDegrees(this.C[0]);
            double degrees2 = Math.toDegrees(this.C[1]);
            double degrees3 = Math.toDegrees(this.C[2]);
            a aVar = this.Z;
            if (aVar != null) {
                aVar.Code(degrees2, degrees3, degrees);
            }
        }
    }

    public void Code(a aVar) {
        this.Z = aVar;
    }
}
