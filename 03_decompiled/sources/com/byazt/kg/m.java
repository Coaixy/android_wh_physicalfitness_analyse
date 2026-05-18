package com.byazt.kg;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Vibrator;
import com.umeng.analytics.pro.bm;

@com.byazt.od.st(st = {0, 1, 152, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m {
    public static SensorManager re;
    public static st st;
    public static final float[] ix = new float[3];
    public static final float[] l = new float[3];
    public static final float[] k = new float[9];
    public static final float[] eb = new float[3];

    public static void ix(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            if (st()) {
                return;
            }
            st stVar = st;
            if (stVar != null && stVar.l()) {
                return;
            }
            SensorManager st2 = st(context);
            st2.registerListener(sensorEventListener, st2.getDefaultSensor(4), st(i));
        } catch (Throwable th) {
            mi.st("SensorHub", "startListenGyroscope error", th);
        }
    }

    public static void k(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            if (st()) {
                return;
            }
            st stVar = st;
            if (stVar != null && stVar.l()) {
                return;
            }
            SensorManager st2 = st(context);
            st2.registerListener(sensorEventListener, st2.getDefaultSensor(1), st(i));
            st2.registerListener(sensorEventListener, st2.getDefaultSensor(2), st(i));
        } catch (Throwable th) {
            mi.st("SensorHub", "startListenRotationVector err", th);
        }
    }

    public static void l(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            if (st()) {
                return;
            }
            st stVar = st;
            if (stVar != null && stVar.l()) {
                return;
            }
            SensorManager st2 = st(context);
            st2.registerListener(sensorEventListener, st2.getDefaultSensor(10), st(i));
        } catch (Throwable th) {
            mi.st("SensorHub", "startListenLinearAcceleration error", th);
        }
    }

    private static int st(int i) {
        if (i == 0 || i == 1 || i == 2 || i == 3) {
            return i;
        }
        return 2;
    }

    public static void st(st stVar) {
        st = stVar;
    }

    private static SensorManager st(Context context) {
        if (re == null) {
            synchronized (m.class) {
                try {
                    if (re == null) {
                        re = (SensorManager) context.getSystemService(bm.ac);
                    }
                } finally {
                }
            }
        }
        return re;
    }

    private static boolean st() {
        st stVar = st;
        return stVar == null || !stVar.ix();
    }

    public static void st(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            if (st()) {
                return;
            }
            st stVar = st;
            if (stVar != null && stVar.l()) {
                return;
            }
            SensorManager st2 = st(context);
            st2.registerListener(sensorEventListener, st2.getDefaultSensor(1), st(i));
        } catch (Throwable th) {
            mi.st("SensorHub", "startListenAccelerometer error", th);
        }
    }

    public static void st(Context context, SensorEventListener sensorEventListener) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            st(context).unregisterListener(sensorEventListener);
        } catch (Throwable th) {
            mi.st("SensorHub", "stopListen error", th);
        }
    }

    public static void st(Context context, long j) {
        if (context == null) {
            return;
        }
        ((Vibrator) context.getSystemService("vibrator")).vibrate(j);
    }
}
