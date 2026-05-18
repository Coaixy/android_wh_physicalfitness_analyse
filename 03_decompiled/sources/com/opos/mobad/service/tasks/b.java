package com.opos.mobad.service.tasks;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.omes.scorpion.OmasStub;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    private CountDownLatch f8721a;
    private Map<Integer, float[]> b;

    public Map<Integer, float[]> a(Context context, int[] iArr, int i) {
        return (Map) OmasStub.omasObject(3, new Object[]{this, context, iArr, Integer.valueOf(i)});
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
        OmasStub.omasVoid(5, new Object[]{this, sensor, Integer.valueOf(i)});
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        OmasStub.omasVoid(6, new Object[]{this, sensorEvent});
    }

    public void a() {
        OmasStub.omasVoid(4, new Object[]{this});
    }
}
