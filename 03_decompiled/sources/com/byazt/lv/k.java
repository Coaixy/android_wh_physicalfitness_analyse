package com.byazt.lv;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.byazt.eg.re;
import com.byazt.hd.e;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.stf.ax;
import com.umeng.analytics.pro.bm;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 982, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements SensorEventListener {
    public static volatile k st;
    public Sensor ax;
    public Sensor ek;
    public volatile st q;
    public volatile boolean ix = false;
    public final List<Float> l = new ArrayList(1);
    public final List<Float> k = new ArrayList(1);
    public final List<Float> eb = new ArrayList(1);
    public final List<Float> re = new ArrayList(1);
    public final List<Float> mi = new ArrayList(1);
    public final List<Float> dm = new ArrayList(1);
    public final int lg = 0;
    public final int m = 1;
    public final int v = 2;
    public final int sl = 16;
    public final int t = 32;
    public long e = 0;
    public volatile boolean iy = false;
    public volatile AtomicInteger f = new AtomicInteger(0);
    public volatile int g = 0;

    public interface st {
        void st(JSONObject jSONObject);
    }

    private k() {
        this.ax = null;
        this.ek = null;
        SensorManager sensorManager = (SensorManager) re.l().getApplicationContext().getSystemService(bm.ac);
        if (sensorManager != null) {
            try {
                this.ax = sensorManager.getDefaultSensor(1);
                this.ek = sensorManager.getDefaultSensor(2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        Sensor sensor;
        this.f.incrementAndGet();
        if (sensorEvent == null || (sensor = sensorEvent.sensor) == null) {
            return;
        }
        int type = sensor.getType();
        float[] fArr = sensorEvent.values;
        if (fArr == null || fArr.length < 3) {
            return;
        }
        if (type == 1) {
            if (this.l.size() > 0) {
                re();
                return;
            }
            this.l.add(Float.valueOf(sensorEvent.values[0]));
            this.k.add(Float.valueOf(sensorEvent.values[1]));
            this.eb.add(Float.valueOf(sensorEvent.values[2]));
            return;
        }
        if (type != 2) {
            return;
        }
        if (this.re.size() > 0) {
            re();
            return;
        }
        this.re.add(Float.valueOf(sensorEvent.values[0]));
        this.mi.add(Float.valueOf(sensorEvent.values[1]));
        this.dm.add(Float.valueOf(sensorEvent.values[2]));
    }

    private void eb() {
        this.f = new AtomicInteger(0);
        SensorManager sensorManager = (SensorManager) re.l().getApplicationContext().getSystemService(bm.ac);
        if (sensorManager != null) {
            Sensor sensor = this.ax;
            if (sensor != null) {
                sensorManager.unregisterListener(this, sensor);
            }
            Sensor sensor2 = this.ek;
            if (sensor2 != null) {
                sensorManager.unregisterListener(this, sensor2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mi() {
        this.l.clear();
        this.k.clear();
        this.eb.clear();
        this.re.clear();
        this.mi.clear();
        this.dm.clear();
    }

    private synchronized void re() {
        if (!this.ix && this.l.size() > 0 && this.re.size() > 0) {
            this.ix = true;
            eb();
            mi.ix(new lg("har") { // from class: com.byazt.lv.k.1
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        float[] st2 = l.st(k.this.l, k.this.k, k.this.eb, k.this.re, k.this.mi, k.this.dm);
                        k.this.st(st2);
                        long currentTimeMillis = System.currentTimeMillis();
                        long re = eb.st().re();
                        long mi = eb.st().mi();
                        int l = (int) (((eb.st().l() / 1000) / 60) / 60);
                        if (l <= 0) {
                            l = 1;
                        }
                        jSONObject.put("azimuth_unit", re);
                        jSONObject.put("angle_unit", mi);
                        LinkedList<JSONObject> st3 = ix.st().st(0L);
                        jSONObject.put("active", Arrays.toString(l.st(st3, l)));
                        com.byazt.lv.st.st().st(l);
                        jSONObject.put("screen", Arrays.toString(com.byazt.lv.st.st().l()));
                        jSONObject.put("network", Arrays.toString(com.byazt.lv.st.st().ix()));
                        jSONObject.put("support_net", com.byazt.lv.st.st().k());
                        jSONObject.put("sim_status", com.byazt.lv.st.st().eb());
                        int[][] st4 = l.st(st3, re, mi);
                        jSONObject.put(ax.eb, Arrays.toString(st4[0]));
                        jSONObject.put("ay", Arrays.toString(st4[1]));
                        jSONObject.put("az", Arrays.toString(st4[2]));
                        int[][] st5 = l.st(ix.st().st(10800000L), re, mi);
                        jSONObject.put("ax3", Arrays.toString(st5[0]));
                        jSONObject.put("ay3", Arrays.toString(st5[1]));
                        jSONObject.put("az3", Arrays.toString(st5[2]));
                        int[][] st6 = l.st(ix.st().st(21600000L), re, mi);
                        jSONObject.put("ax6", Arrays.toString(st6[0]));
                        jSONObject.put("ay6", Arrays.toString(st6[1]));
                        jSONObject.put("az6", Arrays.toString(st6[2]));
                        jSONObject.put("angleAvg", Arrays.toString(st2));
                        jSONObject.put("timestamp", currentTimeMillis);
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    if (k.this.q != null) {
                        k.this.q.st(jSONObject);
                    }
                    k.this.mi();
                    k.this.iy = false;
                }
            });
        } else {
            if (this.f.get() > 3) {
                eb();
                mi();
                this.iy = false;
            }
        }
    }

    public synchronized boolean ix() {
        int i;
        int i2;
        boolean registerListener;
        boolean registerListener2;
        try {
            this.g = 0;
            if (this.iy) {
                return false;
            }
            if (this.ax == null || this.ek == null) {
                this.g |= this.ax == null ? 2 : 0;
                int i3 = this.g;
                i = this.ek == null ? 16 : 0;
                i2 = i3;
            } else {
                this.iy = false;
                SensorManager sensorManager = (SensorManager) re.l().getApplicationContext().getSystemService(bm.ac);
                i = 1;
                if (sensorManager != null) {
                    try {
                        registerListener = sensorManager.registerListener(this, this.ax, 1);
                        registerListener2 = sensorManager.registerListener(this, this.ek, 1);
                    } catch (Exception unused) {
                        i2 = this.g;
                        i = 32;
                    }
                    if (registerListener && registerListener2) {
                        this.iy = true;
                        this.ix = false;
                        return this.iy;
                    }
                    this.g |= 32;
                    eb();
                    mi();
                    return this.iy;
                }
                i2 = this.g;
            }
            this.g = i2 | i;
            return this.iy;
        } catch (Throwable th) {
            throw th;
        }
    }

    public long k() {
        return this.e;
    }

    public boolean l() {
        return this.iy;
    }

    public static k st() {
        if (st == null) {
            synchronized (k.class) {
                try {
                    if (st == null) {
                        st = new k();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void st(st stVar) {
        this.q = stVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(float[] fArr) {
        this.e = System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("t", k());
            jSONObject.put("val", new JSONArray(fArr));
            ix.st().st(jSONObject, "sp_angle");
            ix.st().st(e.l(re.l()));
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}
