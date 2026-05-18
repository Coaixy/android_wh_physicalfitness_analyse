package com.miui.zeus.mimo.sdk;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.b8;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class l5 implements SensorEventListener {
    public static final String M = "l5";
    public int B;
    public int C;
    public int D;
    public double E;
    public b e;
    public SensorManager f;
    public Sensor g;
    public TimerTask l;
    public Sensor m;
    public int[] u;
    public int[] v;
    public int[] w;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedBlockingDeque<Float> f6788a = new LinkedBlockingDeque<>(5);
    public final LinkedBlockingDeque<Boolean> b = new LinkedBlockingDeque<>(10);
    public int c = 500;
    public long d = -1;
    public int h = 15;
    public long i = 3000;
    public boolean j = false;
    public Timer k = new Timer();
    public float[] n = new float[9];
    public float[] o = new float[3];
    public boolean p = false;
    public double q = 0.0d;
    public double r = 0.0d;
    public double s = 0.0d;
    public int t = 35;
    public int x = 100;
    public int y = 0;
    public int z = 0;
    public int A = 0;
    public long F = 0;
    public Timer G = new Timer();
    public boolean H = false;
    public boolean I = false;
    public boolean J = false;
    public boolean K = false;
    public int L = 3;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l5.a(l5.this);
        }
    }

    public interface b {
    }

    public final void a() {
        if (c()) {
            o8.d(new a());
        }
    }

    public void b() {
        SensorManager sensorManager;
        Sensor sensor = this.g;
        if (sensor != null && this.m != null && (sensorManager = this.f) != null) {
            sensorManager.unregisterListener(this, sensor);
            this.f.unregisterListener(this, this.m);
            this.g = null;
            this.m = null;
        }
        TimerTask timerTask = this.l;
        if (timerTask != null) {
            timerTask.cancel();
            this.l = null;
        }
        Timer timer = this.k;
        if (timer != null) {
            timer.cancel();
            this.k = null;
        }
        Timer timer2 = this.G;
        if (timer2 != null) {
            timer2.cancel();
            this.G = null;
        }
    }

    public final boolean c() {
        int i = this.L;
        return i == 1 ? this.J || this.I || a(this.f6788a) || b(this.b) : i == 2 ? this.J || this.I : this.J && this.I;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x023a, code lost:
    
        if (r1 != false) goto L127;
     */
    @Override // android.hardware.SensorEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSensorChanged(android.hardware.SensorEvent r18) {
        /*
            Method dump skipped, instructions count: 729
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.l5.onSensorChanged(android.hardware.SensorEvent):void");
    }

    public final boolean a(int i, int[] iArr) {
        if (iArr != null) {
            return iArr[2] == 0 ? (i >= 0 && i <= iArr[0]) || (i >= iArr[1] && i <= 360) : i >= iArr[0] && i <= iArr[1];
        }
        return false;
    }

    public final boolean b(LinkedBlockingDeque<Boolean> linkedBlockingDeque) {
        Iterator<Boolean> it = linkedBlockingDeque.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().booleanValue()) {
                i++;
            }
        }
        return i >= ((int) (((float) linkedBlockingDeque.size()) * 0.3f));
    }

    public final boolean a(LinkedBlockingDeque<Float> linkedBlockingDeque) {
        Iterator<Float> it = linkedBlockingDeque.iterator();
        float f = Float.MAX_VALUE;
        float f2 = Float.MIN_VALUE;
        while (it.hasNext()) {
            float floatValue = it.next().floatValue();
            if (floatValue < f) {
                f = floatValue;
            }
            if (floatValue > f2) {
                f2 = floatValue;
            }
        }
        return (f == Float.MAX_VALUE || f2 == Float.MIN_VALUE || f2 - f <= 2.0f) ? false : true;
    }

    public final int[] a(int i, int i2) {
        int i3;
        int i4;
        int i5;
        if (i2 >= 180) {
            i2 = 179;
        }
        int i6 = i - i2;
        int i7 = 0;
        int i8 = 360;
        if (i6 >= 0 && (i5 = i + i2) <= 360) {
            i8 = i5;
        } else if (i6 <= 0 && (i4 = i + i2) <= 360) {
            i8 = i6 + 360;
            i7 = 1;
            i6 = i4;
        } else if (i6 < 0 || (i3 = i + i2) < 360) {
            i6 = 0;
        } else {
            i8 = i6;
            i7 = 1;
            i6 = i3 - 360;
        }
        return new int[]{i6, i8, i7};
    }

    public static void a(l5 l5Var) {
        if (l5Var.j) {
            return;
        }
        l5Var.j = true;
        long currentTimeMillis = System.currentTimeMillis() - l5Var.d;
        b bVar = l5Var.e;
        int i = l5Var.B;
        int i2 = l5Var.C;
        int i3 = l5Var.D;
        double d = l5Var.E;
        b8.b bVar2 = (b8.b) bVar;
        b8.this.a();
        if (b8.this.g != null) {
            System.out.println(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 89, 7, 93, 87, Ascii.ETB, Ascii.EM, 36, 92, 87, 91, 3, 94}, "d1f627") + i + ijiami_1011.s.s.s.d(new byte[]{67, Ascii.US, 113, 10, 83, 95, 4, 95}, "cf0d43") + i2 + ijiami_1011.s.s.s.d(new byte[]{70, 74, 116, 93, 82, 91, 4, 95}, "f05357") + i3 + ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 5, SignedBytes.MAX_POWER_OF_TWO, 69, 5, 17, 8, 10, 92, 10}, "5a57de") + currentTimeMillis);
            b8 b8Var = b8.this;
            String str = i + "";
            String str2 = d + "";
            g6 g6Var = new g6();
            g6Var.d = str;
            g6Var.e = i2 + "";
            g6Var.f = i3 + "";
            g6Var.h = currentTimeMillis;
            g6Var.g = str2;
            g6Var.i = ijiami_1011.s.s.s.d(new byte[]{99, 71, SignedBytes.MAX_POWER_OF_TWO, 86}, "72285a");
            b8Var.h = g6Var;
            b8 b8Var2 = b8.this;
            b8Var2.g.onClick(b8Var2, b8Var2.getClickAreaType());
        }
        l5Var.b();
    }
}
