package com.amap.api.col.p0003nsl;

import android.annotation.TargetApi;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.amap.api.col.p0003nsl.hm;
import com.umeng.analytics.pro.bm;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class hn {

    /* renamed from: a, reason: collision with root package name */
    private static volatile hn f2719a;
    private a b;
    private b c;
    private SensorManager d;
    private Context j;
    private hl k;
    private Sensor e = null;
    private long f = 0;
    private float g = 0.0f;
    private volatile int h = 0;
    private final SparseIntArray i = new SparseIntArray(5);
    private final SensorEventListener l = new SensorEventListener() { // from class: com.amap.api.col.3nsl.hn.1
        private final hj b = new hj();
        private long c = 0;
        private long d = 0;
        private float[] e = new float[3];
        private float[] f = new float[3];
        private float[] g = new float[6];
        private float[] h = new float[6];
        private float[] i = new float[6];
        private long j = System.currentTimeMillis();

        private void a(SensorEvent sensorEvent) {
            try {
                if (hk.a(hn.this.j)) {
                    if (sensorEvent.sensor.getType() == 1) {
                        this.e = sensorEvent.values;
                    } else if (sensorEvent.sensor.getType() == 2) {
                        this.f = sensorEvent.values;
                    }
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j = elapsedRealtime - hn.this.f;
                    if (hn.this.f == 0 || j >= 100) {
                        float a2 = hk.a(this.e, this.f);
                        try {
                            if (hn.this.k != null) {
                                hn.this.k.a(a2, elapsedRealtime);
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                            nv.c(th, "SensorProxy", "onCompassChange");
                        }
                        hn.this.f = elapsedRealtime;
                        return;
                    }
                    return;
                }
                if (sensorEvent.sensor.getType() == 3) {
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j2 = elapsedRealtime2 - hn.this.f;
                    if ((hn.this.f == 0 || j2 >= 100) && sensorEvent.values.length > 2) {
                        try {
                            if (hn.this.k != null) {
                                hn.this.k.a(sensorEvent.values[0], elapsedRealtime2);
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            nv.c(th2, "SensorProxy", "onCompassChange1");
                        }
                        hn.this.f = elapsedRealtime2;
                        hj hjVar = this.b;
                        float[] fArr = sensorEvent.values;
                        hj.a(hjVar, fArr[1], fArr[2], fArr[0]);
                        return;
                    }
                    return;
                }
                return;
            } catch (Throwable th3) {
                th3.printStackTrace();
                nv.c(th3, "SensorProxy", "dealWithOrientation");
            }
            th3.printStackTrace();
            nv.c(th3, "SensorProxy", "dealWithOrientation");
        }

        private void b(SensorEvent sensorEvent) {
            if (sensorEvent != null) {
                try {
                    if (sensorEvent.sensor == null || !d(sensorEvent)) {
                        return;
                    }
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int type = sensorEvent.sensor.getType();
                    if (type == 1) {
                        float[] fArr = this.g;
                        float[] fArr2 = sensorEvent.values;
                        fArr[0] = fArr2[0] / 9.80665f;
                        fArr[1] = fArr2[1] / 9.80665f;
                        fArr[2] = fArr2[2] / 9.80665f;
                        fArr[3] = 1000.0f;
                        fArr[4] = 1000.0f;
                        fArr[5] = 1000.0f;
                        hn.this.n.a(sensorEvent.timestamp, this.g);
                        this.d = sensorEvent.timestamp;
                    } else if (type == 2) {
                        float[] fArr3 = this.i;
                        float[] fArr4 = sensorEvent.values;
                        fArr3[0] = fArr4[0];
                        fArr3[1] = fArr4[1];
                        fArr3[2] = fArr4[2];
                        fArr3[3] = 1000.0f;
                        fArr3[4] = 1000.0f;
                        fArr3[5] = 1000.0f;
                        hn.this.p.a(sensorEvent.timestamp, this.i);
                    } else if (type == 4) {
                        float[] fArr5 = this.h;
                        float[] fArr6 = sensorEvent.values;
                        fArr5[0] = fArr6[0];
                        fArr5[1] = fArr6[1];
                        fArr5[2] = fArr6[2];
                        fArr5[3] = 1000.0f;
                        fArr5[4] = 1000.0f;
                        fArr5[5] = 1000.0f;
                        hn.this.o.a(sensorEvent.timestamp, this.h);
                    } else if (type == 16) {
                        float[] fArr7 = this.h;
                        float[] fArr8 = sensorEvent.values;
                        fArr7[0] = fArr8[0] - fArr8[3];
                        fArr7[1] = fArr8[1] - fArr8[4];
                        fArr7[2] = fArr8[2] - fArr8[5];
                        fArr7[3] = fArr8[0];
                        fArr7[4] = fArr8[1];
                        fArr7[5] = fArr8[2];
                        hn.this.o.a(sensorEvent.timestamp, this.h);
                    }
                    long j = this.c;
                    long j2 = elapsedRealtime - j;
                    if (j == 0 || j2 >= 37) {
                        this.c = elapsedRealtime;
                        int currentTimeMillis = (int) (System.currentTimeMillis() - this.j);
                        this.j = System.currentTimeMillis();
                        try {
                            if (hn.this.k != null) {
                                hl hlVar = hn.this.k;
                                hj hjVar = this.b;
                                hlVar.a(currentTimeMillis, (float) hjVar.f2714a, (float) hjVar.b, (float) hjVar.c, SystemClock.elapsedRealtime());
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                            nv.c(th, "SensorProxy", "onOrientationChange");
                        }
                    }
                } catch (Throwable th2) {
                    nv.c(th2, "SensorProxy", "dealWithAll");
                    th2.printStackTrace();
                }
            }
        }

        @TargetApi(20)
        private void c(SensorEvent sensorEvent) {
            try {
                String stringType = sensorEvent.sensor.getStringType();
                if (TextUtils.isEmpty(stringType) || stringType.toUpperCase().indexOf("TEMP") <= 0) {
                    return;
                }
                hn.this.g = sensorEvent.values[0];
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "SensorProxy", "dealWithTemperature");
            }
        }

        private static boolean d(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 16 && sensorEvent.values.length < 6) {
                return false;
            }
            if (sensorEvent.sensor.getType() != 4 && sensorEvent.sensor.getType() != 16) {
                if (sensorEvent.values.length < 3) {
                    return false;
                }
                if (r7[0] == 0.0d && r7[1] == 0.0d && r7[2] == 0.0d) {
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
            try {
                if (hn.this.b == null) {
                    return;
                }
                if (hn.this.b.b != 0) {
                    a(sensorEvent);
                }
                if (hn.this.b.b == 2) {
                    b(sensorEvent);
                }
                c(sensorEvent);
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "SensorProxy", "onSensorChanged");
            }
        }
    };
    private final SensorEventListener m = new SensorEventListener() { // from class: com.amap.api.col.3nsl.hn.2
        private long b = 0;

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent != null) {
                try {
                    Sensor sensor = sensorEvent.sensor;
                    if (sensor == null || 5 != sensor.getType()) {
                        return;
                    }
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j = this.b;
                    int i = j > 0 ? (int) (elapsedRealtime - j) : 0;
                    try {
                        if (hn.this.k != null) {
                            hn.this.k.a(sensorEvent.values[0], i, elapsedRealtime);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                        nv.c(th, "SensorProxy", "onLightChange");
                    }
                    this.b = elapsedRealtime;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    nv.c(th2, "SensorProxy", "onSensorChanged1");
                }
            }
        }
    };
    private final hm n = new hm(new hm.a() { // from class: com.amap.api.col.3nsl.hn.3
        @Override // com.amap.api.col.3nsl.hm.a
        public final void a(long j, float[] fArr) {
            if (fArr == null || fArr.length != 6) {
                return;
            }
            try {
                if (hn.this.k != null) {
                    hn.this.k.a(fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], j / 1000000);
                }
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "SensorProxy", "onAcce3DChange");
            }
        }
    });
    private final hm o = new hm(new hm.a() { // from class: com.amap.api.col.3nsl.hn.4
        @Override // com.amap.api.col.3nsl.hm.a
        public final void a(long j, float[] fArr) {
            if (fArr == null || fArr.length != 6) {
                return;
            }
            try {
                if (hn.this.k != null) {
                    hn.this.k.a(fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], hn.this.g, j / 1000000);
                }
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "SensorProxy", "onGyroChange");
            }
        }
    });
    private final hm p = new hm(new hm.a() { // from class: com.amap.api.col.3nsl.hn.5
        @Override // com.amap.api.col.3nsl.hm.a
        public final void a(long j, float[] fArr) {
            if (fArr == null || fArr.length != 6) {
                return;
            }
            try {
                if (hn.this.k != null) {
                    hn.this.k.a(fArr[0], fArr[1], fArr[2], j / 1000000);
                }
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "SensorProxy", "onMagneticChange");
            }
        }
    });

    public class a extends Handler {
        private int b;

        public a(Looper looper) {
            super(looper);
            this.b = 0;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                int i = message.what;
                if (i == 1) {
                    a(message.arg1);
                } else if (i == 2) {
                    a();
                }
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "SensorProxy", "handleMessage");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i) {
            try {
                if (i == this.b) {
                    return;
                }
                hn.this.d.unregisterListener(hn.this.l);
                if (i == 1) {
                    if (hk.a(hn.this.j) && hk.b(hn.this.j)) {
                        a(2, 2, hn.this.l);
                        a(1, 2, hn.this.l);
                    } else {
                        a(3, 2, hn.this.l);
                    }
                } else if (i == 2) {
                    if (!hk.a(hn.this.j) || !hk.b(hn.this.j)) {
                        a(3, 2, hn.this.l);
                    }
                    a(2, 1, hn.this.l);
                    a(1, 1, hn.this.l);
                    if (hn.this.d.getDefaultSensor(16) == null) {
                        a(4, 1, hn.this.l);
                    } else {
                        a(16, 1, hn.this.l);
                    }
                    a(7, 1, hn.this.l);
                }
                this.b = i;
            } catch (Exception e) {
                e.printStackTrace();
                nv.c(e, "SensorProxy", "updateLocationSensor");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            try {
                hn.this.d.unregisterListener(hn.this.m);
                if (hn.this.i.size() > 0) {
                    for (int i = 0; i < hn.this.i.size(); i++) {
                        int keyAt = hn.this.i.keyAt(i);
                        a(keyAt, hn.this.i.get(keyAt), hn.this.m);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                nv.c(e, "SensorProxy", "updateSceneSensor");
            }
        }

        private void a(int i, int i2, SensorEventListener sensorEventListener) {
            try {
                Sensor a2 = hn.this.a(i);
                if (a2 != null) {
                    hn.this.d.registerListener(sensorEventListener, a2, i2, hn.this.b);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public class b extends HandlerThread {
        public b(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            try {
                hn.this.b = hn.this.new a(getLooper());
                hn.this.b.a(hn.this.h);
                hn.this.b.a();
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "SensorProxy", "onLooperPrepared");
            }
        }
    }

    private hn(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            this.j = applicationContext;
            this.d = (SensorManager) applicationContext.getSystemService(bm.ac);
            b bVar = new b("AchSensorThread");
            this.c = bVar;
            bVar.start();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void b() {
        a aVar = this.b;
        if (aVar != null) {
            aVar.obtainMessage(1, 2, 0).sendToTarget();
        } else {
            this.h = 2;
        }
    }

    public static hn a(Context context) {
        if (f2719a == null) {
            synchronized (hn.class) {
                try {
                    if (f2719a == null) {
                        f2719a = new hn(context);
                    }
                } finally {
                }
            }
        }
        return f2719a;
    }

    public final void a() {
        try {
            this.d.unregisterListener(this.l);
            this.d.unregisterListener(this.m);
            a aVar = this.b;
            if (aVar != null) {
                aVar.removeCallbacksAndMessages(null);
            }
            b bVar = this.c;
            if (bVar != null) {
                bVar.quitSafely();
            }
            this.k = null;
            f2719a = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void a(hl hlVar) {
        this.k = hlVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Sensor a(int i) {
        if (i == 7) {
            if (this.e == null) {
                Iterator<Sensor> it = this.d.getSensorList(-1).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Sensor next = it.next();
                    String stringType = next.getStringType();
                    if (!TextUtils.isEmpty(stringType) && stringType.toUpperCase().indexOf("TEMP") > 0) {
                        this.e = next;
                        break;
                    }
                }
            }
            return this.e;
        }
        return this.d.getDefaultSensor(i);
    }
}
