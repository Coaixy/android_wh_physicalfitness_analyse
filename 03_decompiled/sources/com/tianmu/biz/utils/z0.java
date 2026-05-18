package com.tianmu.biz.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Vibrator;
import android.util.Log;
import com.umeng.analytics.pro.bm;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class z0 {

    /* renamed from: a, reason: collision with root package name */
    private Context f10403a;
    private boolean b;
    private SensorManager c;
    private Vibrator d;
    private SensorEventListener e;
    private Sensor f;
    private b h;
    private double i;
    private boolean n;
    private int g = 1;
    private float j = -361.0f;
    private long k = 0;
    private boolean l = false;
    private boolean m = false;
    private long o = 0;
    private float p = 0.0f;
    private final Queue<Float> q = new ArrayDeque(3);
    private float r = 0.0f;

    public class a implements SensorEventListener {

        /* renamed from: a, reason: collision with root package name */
        final z0 f10404a;

        public a(z0 z0Var) {
            this.f10404a = z0Var;
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        @SuppressLint({"MissingPermission"})
        public void onSensorChanged(SensorEvent sensorEvent) {
            com.tianmu.c.q.e.a aVar;
            z0 z0Var;
            if (this.f10404a.b) {
                return;
            }
            if (this.f10404a.g <= 3 && this.f10404a.j == -361.0f) {
                z0.d(this.f10404a);
                return;
            }
            try {
                float[] fArr = sensorEvent.values;
                if (sensorEvent.sensor.getType() == 3) {
                    float f = fArr[2];
                    if (f != 0.0f) {
                        if (this.f10404a.k == 0) {
                            this.f10404a.k = System.currentTimeMillis();
                        }
                        float a2 = this.f10404a.a();
                        if (this.f10404a.j == -361.0f) {
                            this.f10404a.j = f;
                            return;
                        }
                        float f2 = this.f10404a.j - f;
                        if (Math.abs(f2) < 5.0f) {
                            this.f10404a.k = System.currentTimeMillis();
                        }
                        z0 z0Var2 = this.f10404a;
                        z0Var2.p = z0Var2.a(f2, z0Var2.p);
                        if (!this.f10404a.l && Math.abs(this.f10404a.p) >= 35.0d) {
                            this.f10404a.l = true;
                            z0 z0Var3 = this.f10404a;
                            z0Var3.n = z0Var3.p > 0.0f;
                        }
                        if ((!this.f10404a.m && this.f10404a.n && this.f10404a.p <= -35.0d) || (!this.f10404a.n && this.f10404a.p >= 35.0d)) {
                            this.f10404a.m = true;
                        }
                        z0 z0Var4 = this.f10404a;
                        float a3 = z0Var4.a(z0Var4.p);
                        if (Math.abs(a3 - this.f10404a.r) >= 0.5f || Math.abs(a3) >= 0.8f * a2) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (currentTimeMillis - this.f10404a.o >= 40 || Math.abs(a3) >= 0.9f * a2) {
                                this.f10404a.o = currentTimeMillis;
                                this.f10404a.r = a3;
                                if (Math.abs(a3) <= a2) {
                                    if (this.f10404a.h != null) {
                                        this.f10404a.h.a(a3);
                                        return;
                                    }
                                    return;
                                }
                                if (a3 > a2) {
                                    if (this.f10404a.h != null) {
                                        this.f10404a.h.a(this.f10404a.a());
                                    }
                                    if (!this.f10404a.m) {
                                        return;
                                    }
                                    aVar = new com.tianmu.c.q.e.a();
                                    aVar.a(0, 0, (int) f, this.f10404a.k);
                                    z0Var = this.f10404a;
                                } else {
                                    if (this.f10404a.h != null) {
                                        this.f10404a.h.a(-this.f10404a.a());
                                    }
                                    if (!this.f10404a.m) {
                                        return;
                                    }
                                    aVar = new com.tianmu.c.q.e.a();
                                    aVar.a(0, 0, (int) f, this.f10404a.k);
                                    z0Var = this.f10404a;
                                }
                                z0Var.a(aVar);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                Log.e("SwayUtils", "Sensor processing error", e);
            }
        }
    }

    public interface b {
        void a(float f);

        void a(com.tianmu.c.q.e.a aVar);
    }

    public z0(Context context, double d, b bVar) {
        this.f10403a = context;
        this.i = d;
        this.h = bVar;
    }

    public static double a(double d) {
        double d2 = (d / 13.0d) * 24.0d;
        if (d2 < 12.0d || d2 > 48.0d) {
            return 24.0d;
        }
        return d2;
    }

    public static /* synthetic */ int d(z0 z0Var) {
        int i = z0Var.g;
        z0Var.g = i + 1;
        return i;
    }

    public float a() {
        double d = this.i;
        if (d > 0.0d) {
            return (float) d;
        }
        return 24.0f;
    }

    public void e() {
        Vibrator vibrator;
        Context context = this.f10403a;
        if (context == null || context.checkCallingOrSelfPermission("android.permission.VIBRATE") != 0 || (vibrator = this.d) == null || !this.b) {
            return;
        }
        vibrator.vibrate(new long[]{200, 300}, -1);
    }

    public void f() {
        this.b = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float a(float f) {
        if (this.q.size() >= 3) {
            this.q.poll();
        }
        this.q.offer(Float.valueOf(f));
        Iterator<Float> it = this.q.iterator();
        float f2 = 0.0f;
        while (it.hasNext()) {
            f2 += it.next().floatValue();
        }
        return f2 / this.q.size();
    }

    public void c() {
        this.j = -361.0f;
        this.g = 1;
        this.k = 0L;
        this.b = false;
        this.l = false;
        this.m = false;
        this.p = 0.0f;
        this.q.clear();
        this.r = 0.0f;
    }

    public void d() {
        this.e = new a(this);
        if (this.c == null) {
            this.c = (SensorManager) this.f10403a.getSystemService(bm.ac);
        }
        if (this.f10403a.checkCallingOrSelfPermission("android.permission.VIBRATE") == 0 && this.d == null) {
            this.d = (Vibrator) this.f10403a.getSystemService("vibrator");
        }
        Sensor defaultSensor = this.c.getDefaultSensor(3);
        this.f = defaultSensor;
        this.c.registerListener(this.e, defaultSensor, 2, 100000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float a(float f, float f2) {
        return ((f - f2) * 0.15f) + f2;
    }

    public void b() {
        SensorEventListener sensorEventListener;
        SensorManager sensorManager = this.c;
        if (sensorManager != null && (sensorEventListener = this.e) != null) {
            sensorManager.unregisterListener(sensorEventListener, this.f);
        }
        this.c = null;
        this.e = null;
        this.f = null;
        Vibrator vibrator = this.d;
        if (vibrator != null) {
            vibrator.cancel();
            this.d = null;
        }
        this.q.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.tianmu.c.q.e.a aVar) {
        this.b = true;
        b bVar = this.h;
        if (bVar != null) {
            bVar.a(aVar);
        }
    }
}
