package com.byazt.hd;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.analytics.pro.bm;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

@com.byazt.od.st(st = {0, 1, 874, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class eb implements m {
    public static volatile eb st;
    public volatile Sensor eb;
    public final SensorManager ix;
    public volatile Sensor k;
    public volatile Sensor l;
    public volatile Sensor re;
    public final ConcurrentHashMap<Sensor, CopyOnWriteArraySet<SensorEventListener>> mi = new ConcurrentHashMap<>();
    public final SensorEventListener dm = new SensorEventListener() { // from class: com.byazt.hd.eb.1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            CopyOnWriteArraySet copyOnWriteArraySet;
            if (sensorEvent == null || sensorEvent.sensor == null || (copyOnWriteArraySet = (CopyOnWriteArraySet) eb.this.mi.get(sensorEvent.sensor)) == null) {
                return;
            }
            Iterator it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                SensorEventListener sensorEventListener = (SensorEventListener) it.next();
                if (sensorEventListener != null) {
                    sensorEventListener.onSensorChanged(sensorEvent);
                }
            }
        }
    };

    private eb(Context context) {
        this.ix = (SensorManager) context.getSystemService(bm.ac);
    }

    private Sensor eb() {
        if (this.re == null) {
            synchronized (eb.class) {
                try {
                    if (this.re == null) {
                        this.re = this.ix.getDefaultSensor(10);
                    }
                } finally {
                }
            }
        }
        return this.re;
    }

    private Sensor ix() {
        if (this.l == null) {
            synchronized (eb.class) {
                try {
                    if (this.l == null) {
                        this.l = this.ix.getDefaultSensor(1);
                    }
                } finally {
                }
            }
        }
        return this.l;
    }

    private Sensor k() {
        if (this.eb == null) {
            synchronized (eb.class) {
                try {
                    if (this.eb == null) {
                        this.eb = this.ix.getDefaultSensor(4);
                    }
                } finally {
                }
            }
        }
        return this.eb;
    }

    private Sensor l() {
        if (this.k == null) {
            synchronized (eb.class) {
                try {
                    if (this.k == null) {
                        this.k = this.ix.getDefaultSensor(15);
                    }
                } finally {
                }
            }
        }
        return this.k;
    }

    public static eb st(Context context) {
        if (st == null) {
            synchronized (eb.class) {
                try {
                    if (st == null) {
                        st = new eb(context);
                    }
                } finally {
                }
            }
        }
        return st;
    }

    @Override // com.byazt.hd.m
    public Sensor st(int i) {
        if (i == 1) {
            return ix();
        }
        if (i == 4) {
            return k();
        }
        if (i == 10) {
            return eb();
        }
        if (i != 15) {
            return null;
        }
        return l();
    }

    @Override // com.byazt.hd.m
    public boolean st(SensorEventListener sensorEventListener, Sensor sensor, int i) {
        boolean registerListener;
        if (sensorEventListener == null || sensor == null) {
            return false;
        }
        CopyOnWriteArraySet<SensorEventListener> copyOnWriteArraySet = this.mi.get(sensor);
        if (copyOnWriteArraySet == null || copyOnWriteArraySet.isEmpty()) {
            registerListener = this.ix.registerListener(this.dm, sensor, i);
            ax.st("TMe", "--==--- new reg sys: " + registerListener + ", " + sensor.getName() + ", " + sensorEventListener.hashCode());
        } else {
            registerListener = true;
        }
        if (registerListener) {
            if (copyOnWriteArraySet == null) {
                copyOnWriteArraySet = new CopyOnWriteArraySet<>();
                this.mi.put(sensor, copyOnWriteArraySet);
            }
            copyOnWriteArraySet.add(sensorEventListener);
            ax.st("TMe", "--==--- new reg: " + sensor.getName() + ", " + sensorEventListener.hashCode());
        }
        return registerListener;
    }

    @Override // com.byazt.hd.m
    public void st(SensorEventListener sensorEventListener) {
        if (sensorEventListener == null) {
            return;
        }
        for (Map.Entry<Sensor, CopyOnWriteArraySet<SensorEventListener>> entry : this.mi.entrySet()) {
            if (entry != null) {
                Sensor key = entry.getKey();
                CopyOnWriteArraySet<SensorEventListener> value = entry.getValue();
                if (value != null && value.contains(sensorEventListener)) {
                    value.remove(sensorEventListener);
                    StringBuilder sb = new StringBuilder("--==---- new unreg sensor: ");
                    sb.append(key != null ? key.getName() : "sensorNull");
                    sb.append(", ");
                    sb.append(sensorEventListener.hashCode());
                    ax.st("TMe", sb.toString());
                    if (value.isEmpty() && key != null) {
                        try {
                            this.ix.unregisterListener(this.dm, key);
                        } catch (Throwable th) {
                            ax.st(th);
                        }
                        ax.st("TMe", "--==---- new unreg sys sensor: " + key.getName());
                    }
                }
            }
        }
        ax.st("TMe", "--==---- new unreg shake size: " + st());
    }

    public int st() {
        CopyOnWriteArraySet<SensorEventListener> value;
        int i = 0;
        for (Map.Entry<Sensor, CopyOnWriteArraySet<SensorEventListener>> entry : this.mi.entrySet()) {
            if (entry != null && (value = entry.getValue()) != null) {
                i += value.size();
            }
        }
        return i;
    }
}
