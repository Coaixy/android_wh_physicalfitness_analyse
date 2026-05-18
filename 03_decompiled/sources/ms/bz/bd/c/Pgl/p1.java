package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.google.common.base.Ascii;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class p1 implements SensorEventListener {
    private static volatile p1 st;
    private SensorManager ix;
    private int l;
    private int k = 0;
    private float[] eb = new float[3];
    private ArrayList re = new ArrayList();

    static {
        new DecimalFormat((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "798ae3", new byte[]{118, 117, Ascii.ESC}));
        st = null;
    }

    private p1(Context context) {
        this.ix = null;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            this.ix = (SensorManager) applicationContext.getSystemService((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "e754d9", new byte[]{103, 48, 72, 83, 84, 60}));
        }
    }

    private synchronized void eb() {
        try {
            SensorManager sensorManager = this.ix;
            if (sensorManager != null) {
                int i = this.l - 1;
                this.l = i;
                if (i == 0) {
                    sensorManager.unregisterListener(this);
                }
            }
        } catch (Exception unused) {
            com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "802a38", new byte[]{58, 33, 66, 42, Ascii.EM});
        }
    }

    private synchronized void k() {
        try {
            SensorManager sensorManager = this.ix;
            if (sensorManager != null) {
                if (this.l == 0) {
                    if (!this.ix.registerListener(this, sensorManager.getDefaultSensor(1), 3)) {
                        return;
                    }
                }
                this.l++;
            }
        } catch (Exception unused) {
        }
    }

    public static p1 st(Context context) {
        if (st == null) {
            synchronized (p1.class) {
                try {
                    if (st == null) {
                        st = new p1(context);
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public final synchronized void ix() {
        JSONArray st2 = st();
        if (st2 == null) {
            return;
        }
        this.re.add(st2);
        try {
            int size = this.re.size();
            if (size > 100) {
                ArrayList arrayList = new ArrayList(this.re.subList(size - 50, size));
                this.re.clear();
                this.re = arrayList;
            }
        } catch (Throwable unused) {
        }
    }

    public final synchronized String l() {
        StringBuilder sb = new StringBuilder();
        int size = this.re.size();
        if (size <= 0) {
            return null;
        }
        try {
            ArrayList arrayList = this.re;
            int i = size - 50;
            if (i <= 0) {
                i = 0;
            }
            List<JSONArray> subList = arrayList.subList(i, size);
            if (subList.size() > 0) {
                for (JSONArray jSONArray : subList) {
                    if (jSONArray != null) {
                        sb.append(jSONArray.get(0).toString());
                        sb.append((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "85f56d", new byte[]{101}));
                        sb.append(jSONArray.get(1).toString());
                        sb.append((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "142404", new byte[]{108}));
                        sb.append(jSONArray.get(2).toString());
                        sb.append((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "8435e7", new byte[]{53}));
                    }
                }
            }
            if (sb.length() > 0) {
                sb.delete(sb.length() - 1, sb.length());
            }
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        this.eb = sensorEvent.values;
        this.k = 1;
    }

    public final JSONArray st() {
        JSONArray jSONArray;
        BigDecimal bigDecimal;
        try {
            if (pble.st() == null) {
                return null;
            }
            k();
            try {
                try {
                    synchronized (this) {
                        int i = 0;
                        while (this.k == 0 && i < 10) {
                            try {
                                i++;
                                wait(1000L);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    jSONArray = new JSONArray();
                    jSONArray.put(new BigDecimal(this.eb[0]).setScale(2, 4));
                    jSONArray.put(new BigDecimal(this.eb[1]).setScale(2, 4));
                    bigDecimal = new BigDecimal(this.eb[2]);
                } catch (Throwable th2) {
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put(new BigDecimal(this.eb[0]).setScale(2, 4));
                    jSONArray2.put(new BigDecimal(this.eb[1]).setScale(2, 4));
                    jSONArray2.put(new BigDecimal(this.eb[2]).setScale(2, 4));
                    eb();
                    this.k = 0;
                    throw th2;
                }
            } catch (Exception unused) {
                com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "367a0c", new byte[]{49, 39, 71, 42, 8});
                jSONArray = new JSONArray();
                jSONArray.put(new BigDecimal(this.eb[0]).setScale(2, 4));
                jSONArray.put(new BigDecimal(this.eb[1]).setScale(2, 4));
                bigDecimal = new BigDecimal(this.eb[2]);
            }
            jSONArray.put(bigDecimal.setScale(2, 4));
            eb();
            this.k = 0;
            return jSONArray;
        } catch (Throwable unused2) {
            return null;
        }
    }
}
