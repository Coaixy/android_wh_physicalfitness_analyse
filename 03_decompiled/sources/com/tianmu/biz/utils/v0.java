package com.tianmu.biz.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Vibrator;
import com.umeng.analytics.pro.bm;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class v0 {

    /* renamed from: a, reason: collision with root package name */
    private Context f10399a;
    private boolean e;
    private SensorManager h;
    private Vibrator i;
    private SensorEventListener j;
    private Sensor k;
    private b l;
    private double m;
    private float b = 0.0f;
    private float c = 0.0f;
    private float d = 0.0f;
    private int f = 0;
    private long g = 0;

    public class a implements SensorEventListener {

        /* renamed from: a, reason: collision with root package name */
        final v0 f10400a;

        public a(v0 v0Var) {
            this.f10400a = v0Var;
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        @SuppressLint({"MissingPermission"})
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (this.f10400a.e) {
                return;
            }
            try {
                float[] fArr = sensorEvent.values;
                float f = fArr[0];
                float f2 = fArr[1];
                float f3 = fArr[2];
                if (this.f10400a.b == 0.0f && this.f10400a.c == 0.0f && this.f10400a.d == 0.0f) {
                    this.f10400a.b = f;
                    this.f10400a.c = f2;
                    this.f10400a.d = f3;
                } else {
                    float f4 = f - this.f10400a.b;
                    float f5 = f2 - this.f10400a.c;
                    float f6 = f3 - this.f10400a.d;
                    this.f10400a.b = f;
                    this.f10400a.c = f2;
                    this.f10400a.d = f3;
                    if (Math.sqrt((f4 * f4) + (f5 * f5) + (f6 * f6)) > this.f10400a.f()) {
                        long currentTimeMillis = System.currentTimeMillis();
                        if (currentTimeMillis - this.f10400a.g > 500) {
                            this.f10400a.g = currentTimeMillis;
                            v0.h(this.f10400a);
                            if (this.f10400a.f >= 3) {
                                com.tianmu.c.q.e.a aVar = new com.tianmu.c.q.e.a();
                                aVar.a(Math.abs(this.f10400a.b), Math.abs(this.f10400a.c), Math.abs(this.f10400a.d));
                                this.f10400a.a(aVar);
                                this.f10400a.f = 0;
                                this.f10400a.g = 0L;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public interface b {
        void a(com.tianmu.c.q.e.a aVar);
    }

    public v0(Context context, double d, b bVar) {
        this.f10399a = context;
        this.m = d;
        this.l = bVar;
    }

    public static double a(double d) {
        if (d < 6.5d || d > 26.0d) {
            return 13.0d;
        }
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double f() {
        double d = this.m;
        if (d > 0.0d) {
            return d;
        }
        return 13.0d;
    }

    public static /* synthetic */ int h(v0 v0Var) {
        int i = v0Var.f;
        v0Var.f = i + 1;
        return i;
    }

    public void d() {
        Vibrator vibrator;
        Context context = this.f10399a;
        if (context == null || context.checkCallingOrSelfPermission("android.permission.VIBRATE") != 0 || (vibrator = this.i) == null || !this.e) {
            return;
        }
        vibrator.vibrate(new long[]{200, 300}, -1);
    }

    public void e() {
        this.e = true;
    }

    public void b() {
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = false;
        this.f = 0;
        this.g = 0L;
    }

    public void c() {
        this.j = new a(this);
        if (this.h == null) {
            this.h = (SensorManager) this.f10399a.getSystemService(bm.ac);
        }
        if (this.f10399a.checkCallingOrSelfPermission("android.permission.VIBRATE") == 0 && this.i == null) {
            this.i = (Vibrator) this.f10399a.getSystemService("vibrator");
        }
        Sensor defaultSensor = this.h.getDefaultSensor(1);
        this.k = defaultSensor;
        this.h.registerListener(this.j, defaultSensor, 3, 50000);
    }

    public void a() {
        SensorEventListener sensorEventListener;
        SensorManager sensorManager = this.h;
        if (sensorManager != null && (sensorEventListener = this.j) != null) {
            sensorManager.unregisterListener(sensorEventListener, this.k);
        }
        this.h = null;
        this.j = null;
        this.k = null;
        Vibrator vibrator = this.i;
        if (vibrator != null) {
            vibrator.cancel();
            this.i = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.tianmu.c.q.e.a aVar) {
        this.e = true;
        b bVar = this.l;
        if (bVar != null) {
            bVar.a(aVar);
        }
    }
}
