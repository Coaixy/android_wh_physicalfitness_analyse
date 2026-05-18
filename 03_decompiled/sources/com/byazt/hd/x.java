package com.byazt.hd;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.ExoPlayer;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 874, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class x implements SensorEventListener {
    public static c ds;
    public Context au;
    public Sensor ax;
    public int d;
    public float dw;
    public Sensor e;
    public float eb;
    public Sensor ek;
    public float f;
    public volatile long ix;
    public Sensor iy;
    public float j;
    public float k;
    public float l;
    public volatile long mi;
    public boolean px;
    public int q;
    public l sp;
    public float uh;
    public m v;
    public JSONObject vr;
    public int x;
    public float zw;
    public final long st = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
    public boolean re = false;
    public float dm = 13.0f;
    public float lg = 50.0f;
    public int m = 0;
    public st sl = null;
    public ix t = null;
    public final long g = 500;
    public volatile long jf = 0;
    public volatile boolean i = false;
    public volatile boolean p = false;
    public final float c = 1.0E-9f;
    public float[] gi = new float[3];
    public long qj = 0;
    public float z = 0.0f;
    public float ab = 4.0f;
    public float wy = 0.0f;
    public float[] mp = new float[3];
    public final float y = 0.0f;
    public boolean ut = false;
    public boolean by = false;
    public boolean yq = false;
    public boolean tp = false;
    public int gu = 0;
    public int rt = 0;
    public int oj = 0;
    public int jz = 0;
    public int b = 0;

    /* renamed from: a, reason: collision with root package name */
    public int f3789a = 0;
    public boolean ja = false;
    public int an = 0;
    public int nh = 0;
    public float s = 0.0f;

    public interface ix {
        void st(float f, float f2, float f3);
    }

    public interface l {
        void st();
    }

    public interface st {
        void st(int i);
    }

    public x(Context context, int i, boolean z) {
        this.v = null;
        this.px = z;
        this.x = i;
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        this.au = applicationContext;
        if (applicationContext == null) {
            return;
        }
        ax.st("xgc_cus", "cus:" + z);
        if (z) {
            this.v = eb.st(context);
        }
    }

    private boolean dm() {
        return this.f > this.dm;
    }

    private void eb() {
        m mVar = this.v;
        if (mVar == null) {
            return;
        }
        mVar.st(this);
    }

    private int getType() {
        return this.x == 2 ? 2 : 1;
    }

    private boolean ix() {
        m mVar = this.v;
        if (mVar == null) {
            return false;
        }
        try {
            if (this.m == 4) {
                return l();
            }
            if (this.ax == null) {
                this.ax = mVar.st(1);
            }
            boolean st2 = this.v.st(this, this.ax, 3);
            re();
            return st2;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k() {
        if (this.v == null || this.ja) {
            return false;
        }
        int i = this.x;
        if (i == 1) {
            return ix();
        }
        if (i == 2) {
            return l();
        }
        return false;
    }

    private boolean l() {
        int i;
        m mVar = this.v;
        boolean z = false;
        if (mVar == null) {
            return false;
        }
        try {
            if (this.q == 0) {
                if (this.ek == null) {
                    this.ek = mVar.st(15);
                }
                this.re = false;
                z = this.v.st(this, this.ek, 1);
            }
            int i2 = this.q;
            if (i2 == 3 || i2 == 2 || i2 == 4 || i2 == 7) {
                if (this.e == null) {
                    this.e = this.v.st(4);
                }
                float f = this.ab;
                if (f != 0.0f && ((i = this.q) == 2 || i == 4)) {
                    this.s = (float) Math.pow(f, 2.0d);
                    if (this.iy == null) {
                        this.iy = this.v.st(10);
                    }
                    this.v.st(this, this.iy, 1);
                }
                z = this.v.st(this, this.e, 1);
            }
            mi();
        } catch (Throwable unused) {
        }
        return z;
    }

    private void lg() {
        mi(1);
        this.jf = 0L;
        this.p = false;
    }

    private void m() {
        p.st().l(this.d);
    }

    private void mi() {
        this.gu = 0;
        this.rt = 0;
        this.oj = 0;
    }

    private int re(float f) {
        return f < 0.0f ? 1 : 2;
    }

    private float st(double d) {
        if (d <= 0.0d || d > 180.0d) {
            d = 50.0d;
        }
        return (float) d;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        l lVar = this.sp;
        if (lVar != null) {
            lVar.st();
        }
        int type = sensorEvent.sensor.getType();
        float[] fArr = sensorEvent.values;
        if (fArr == null || fArr.length < 3) {
            return;
        }
        float abs = Math.abs(fArr[0]);
        float abs2 = Math.abs(fArr[1]);
        float abs3 = Math.abs(fArr[2]);
        if (type == 1) {
            if (this.sl == null || System.currentTimeMillis() - this.ix <= ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                return;
            }
            int i = this.m;
            if (i == 1) {
                double sqrt = Math.sqrt(Math.pow(abs, 2.0d) + Math.pow(abs2, 2.0d) + Math.pow(abs3, 2.0d));
                st(sqrt > ((double) this.dm), sqrt, sensorEvent);
                return;
            } else if (i == 2) {
                ix(Math.sqrt((Math.pow((double) abs, 2.0d) + Math.pow((double) abs2, 2.0d)) + Math.pow((double) abs3, 2.0d)) > ((double) this.dm), sensorEvent);
                return;
            } else if (i == 3) {
                st(Math.sqrt((Math.pow((double) abs, 2.0d) + Math.pow((double) abs2, 2.0d)) + Math.pow((double) abs3, 2.0d)) > ((double) this.dm), sensorEvent);
                return;
            } else {
                double st2 = st(abs, abs2, abs3);
                st(st2 > ((double) this.dm), st2, sensorEvent);
                return;
            }
        }
        if (type == 4) {
            int i2 = this.q;
            if (i2 == 3) {
                ix(sensorEvent);
                return;
            } else {
                if (i2 == 2 || i2 == 4 || i2 == 7) {
                    st(sensorEvent);
                    return;
                }
                return;
            }
        }
        if (type == 10) {
            float[] fArr2 = sensorEvent.values;
            this.wy = (float) (Math.pow(fArr2[0], 2.0d) + Math.pow(fArr2[1], 2.0d) + Math.pow(fArr2[2], 2.0d));
            return;
        }
        if (type != 15) {
            return;
        }
        float abs4 = Math.abs(fArr[0]);
        float abs5 = Math.abs(fArr[1]);
        float abs6 = Math.abs(fArr[2]);
        ix ixVar = this.t;
        if (ixVar != null) {
            ixVar.st(fArr[0], fArr[1], fArr[2]);
        }
        if (abs4 == 0.0f && abs5 == 0.0f && abs6 == 0.0f) {
            return;
        }
        if (!this.re) {
            this.re = true;
            this.l = abs4;
            this.k = abs5;
            this.eb = abs6;
            return;
        }
        float abs7 = Math.abs(abs4 - this.l) * 180.0f;
        float abs8 = Math.abs(abs5 - this.k) * 180.0f;
        float abs9 = Math.abs(abs6 - this.eb) * 180.0f;
        float[] fArr3 = {abs7, abs8, abs9};
        if (!this.ut) {
            float f = this.lg;
            if ((abs7 > f || abs8 > f || abs9 > f) && this.sl != null && System.currentTimeMillis() - this.mi > ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                st(2, fArr3);
                dm(11);
                this.sl.st(getType());
                this.mi = System.currentTimeMillis();
                this.re = false;
                return;
            }
            return;
        }
        boolean z = this.by && abs7 > this.j;
        boolean z2 = this.yq && abs8 > this.uh;
        boolean z3 = this.tp && abs9 > this.zw;
        if ((z || z2 || z3) && this.sl != null && System.currentTimeMillis() - this.mi > ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
            st(2, fArr3);
            dm(11);
            this.sl.st(getType());
            this.mi = System.currentTimeMillis();
            this.re = false;
        }
    }

    private void dm(int i) {
        p.st().st(this.d, i);
    }

    private void re() {
        this.jf = 0L;
        this.i = false;
        this.p = false;
        this.gu = 0;
        this.rt = 0;
        this.oj = 0;
        this.jz = 0;
        this.b = 0;
        this.f3789a = 0;
    }

    private boolean st(float f, float f2) {
        return f2 > 0.0f && f > f2;
    }

    private boolean st(int i, int i2) {
        return (i | i2) == 3;
    }

    public void eb(int i) {
        this.m = i;
    }

    private void eb(float f) {
        if (System.currentTimeMillis() - this.jf >= 500) {
            this.i = false;
            lg();
        } else if (f >= this.f) {
            this.i = true;
            lg();
        }
    }

    private void lg(int i) {
        try {
            this.d = i;
            p.st().st(this.d, "calculation_method", Integer.valueOf(this.m));
            p.st().st(this.d, "calculation_method_twist", Integer.valueOf(this.q));
            p.st().st(this.d, "shake_threshold", Float.valueOf(this.dm));
            p.st().st(this.d, "twist_threshold", Float.valueOf(this.lg));
            p.st().st(this.d, "twist_single_threshold", Boolean.valueOf(this.ut));
            p.st().st(this.d, "twist_x_threshold", Float.valueOf(this.j));
            p.st().st(this.d, "twist_y_threshold", Float.valueOf(this.uh));
            p.st().st(this.d, "twist_z_threshold", Float.valueOf(this.zw));
        } catch (Throwable unused) {
        }
    }

    private void mi(int i) {
        if (this.sl != null) {
            dm(i);
            this.sl.st(getType());
        }
        this.ix = System.currentTimeMillis();
    }

    private boolean st(int i, int i2, int i3) {
        return i2 == 3 && (i | i3) == 3;
    }

    public void k(int i) {
        this.ja = true;
        ix(i);
    }

    public void st(boolean z) {
        Context context;
        StringBuilder sb = new StringBuilder("cus:");
        sb.append(z);
        sb.append(" m:");
        sb.append(this.px);
        sb.append(" equ:");
        sb.append(this.v != null);
        ax.st("xgcc", sb.toString());
        if (!z) {
            m mVar = this.v;
            if (mVar != null) {
                mVar.st(this);
                this.v = null;
                return;
            }
            return;
        }
        if (this.px || this.v != null || (context = this.au) == null) {
            return;
        }
        this.v = eb.st(context);
    }

    private void k(float f) {
        boolean z = this.q == 4;
        if (!st(z, f) || System.currentTimeMillis() - this.mi <= ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
            return;
        }
        if (this.sl != null) {
            dm(z ? 12 : 11);
            this.sl.st(getType());
        }
        this.mi = System.currentTimeMillis();
    }

    private void mi(float f) {
        if (!st(this.q == 7, f) || System.currentTimeMillis() - this.mi <= ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
            return;
        }
        ix(false);
        if (this.sl != null) {
            dm(13);
            this.sl.st(getType());
        }
        this.mi = System.currentTimeMillis();
    }

    public void ix(int i) {
        eb();
        this.d = i;
        c cVar = ds;
        if (cVar != null) {
            cVar.st(i, hashCode());
        }
        m();
    }

    public void re(int i) {
        m mVar = this.v;
        if (mVar == null) {
            return;
        }
        if (i == 3 || i == 2 || i == 4 || i == 7) {
            if (this.e == null && mVar != null) {
                this.e = mVar.st(4);
            }
            if (this.e != null) {
                this.q = i;
                return;
            }
        }
        this.q = 0;
    }

    public void st(st stVar) {
        this.sl = stVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void ix(android.hardware.SensorEvent r10) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hd.x.ix(android.hardware.SensorEvent):void");
    }

    public void st(ix ixVar) {
        this.t = ixVar;
    }

    public static void st(c cVar) {
        ds = cVar;
    }

    public boolean st(int i) {
        c cVar;
        lg(i);
        if (i > 0 && (cVar = ds) != null && !cVar.st(i)) {
            ds.st(i, hashCode(), new Runnable() { // from class: com.byazt.hd.x.1
                @Override // java.lang.Runnable
                public void run() {
                    x.this.k();
                }
            });
            return true;
        }
        return k();
    }

    public void l(int i) {
        this.ja = false;
        st(i);
    }

    private void st(SensorEvent sensorEvent) {
        if (this.qj != 0) {
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            float f4 = (sensorEvent.timestamp - r0) * 1.0E-9f;
            float f5 = this.z;
            if (f5 != 0.0f) {
                if (ix(f5, f) && ix(this.z, f2) && ix(this.z, f3)) {
                    st(f, f2, f3, f4);
                } else {
                    ix(true);
                }
            } else {
                float f6 = this.s;
                if (f6 != 0.0f && this.wy >= f6) {
                    ix(true);
                } else {
                    st(f, f2, f3, f4);
                }
            }
            if (this.q == 7) {
                mi(this.lg);
            } else {
                k(this.lg);
            }
            ix ixVar = this.t;
            if (ixVar != null) {
                float[] fArr2 = this.mp;
                ixVar.st(fArr2[0], fArr2[1], fArr2[2]);
            }
        }
        this.qj = sensorEvent.timestamp;
    }

    public void l(JSONObject jSONObject) {
        if (this.x != 1) {
            return;
        }
        if (jSONObject == null) {
            this.an = 0;
            this.nh = 0;
        } else {
            this.an = jSONObject.optInt("double_direct_conf", 0);
            this.nh = jSONObject.optInt("double_direct_match", 0);
        }
    }

    public void l(float f) {
        this.f = f;
    }

    private boolean st(boolean z, float f) {
        float abs = Math.abs((float) Math.toDegrees(this.mp[0]));
        float abs2 = Math.abs((float) Math.toDegrees(this.mp[1]));
        float abs3 = Math.abs((float) Math.toDegrees(this.mp[2]));
        if (this.ut) {
            boolean z2 = this.by && st(abs, this.j);
            boolean z3 = this.yq && st(abs2, this.uh);
            boolean z4 = this.tp && st(abs3, this.zw);
            if (!z2 && !z3 && !z4) {
                return false;
            }
            st(2, this.mp);
            return st(z, z2, z3, z4);
        }
        boolean st2 = st(abs, f);
        boolean st3 = st(abs2, f);
        boolean st4 = st(abs3, f);
        if (!st2 && !st3 && !st4) {
            return false;
        }
        st(2, this.mp);
        return st(z, st2, st3, st4);
    }

    private boolean ix(float f, float f2) {
        return Math.abs(f2) < f;
    }

    private void ix(boolean z) {
        float[] fArr = this.mp;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
    }

    public void ix(float f) {
        this.lg = f;
    }

    public void ix(JSONObject jSONObject) {
        if (this.x != 2) {
            return;
        }
        if (jSONObject == null) {
            this.nh = 0;
        } else {
            this.nh = jSONObject.optInt("double_direct_match", 0);
        }
    }

    private void ix(boolean z, SensorEvent sensorEvent) {
        if (z) {
            float[] fArr = sensorEvent.values;
            int st2 = st(fArr[0], this.gu);
            int st3 = st(fArr[1], this.rt);
            int st4 = st(fArr[2], this.oj);
            if (ix(st2, st3, st4, true)) {
                st(st2, st3, st4, true);
                mi(2);
            } else if (this.nh == 1) {
                this.gu = st2;
                this.rt = st3;
                this.oj = st4;
            } else {
                this.gu = st2 | this.gu;
                this.rt |= st3;
                this.oj = st4 | this.oj;
            }
            st(1, sensorEvent.values);
        }
    }

    private void st(float f, float f2, float f3, float f4) {
        float[] fArr = this.mp;
        fArr[0] = fArr[0] + (f * f4);
        fArr[1] = fArr[1] + (f2 * f4);
        fArr[2] = fArr[2] + (f3 * f4);
    }

    public void st(float f) {
        this.dm = f;
    }

    public void st(l lVar) {
        this.sp = lVar;
    }

    public void st(JSONObject jSONObject) {
        if (this.x != 2) {
            return;
        }
        this.vr = jSONObject;
        if (jSONObject == null) {
            this.by = false;
            this.yq = false;
            this.tp = false;
        } else {
            this.by = jSONObject.has("x_threshold");
            this.j = st(this.vr.optDouble("x_threshold", 50.0d));
            this.yq = this.vr.has("y_threshold");
            this.uh = st(this.vr.optDouble("y_threshold", 50.0d));
            this.tp = this.vr.has("z_threshold");
            this.zw = st(this.vr.optDouble("z_threshold", 50.0d));
        }
        this.ut = this.by || this.yq || this.tp;
    }

    private boolean ix(int i, int i2, int i3, boolean z) {
        boolean st2;
        boolean st3;
        boolean st4;
        boolean st5;
        int i4 = this.an;
        if (i4 == 1) {
            int i5 = this.oj;
            st2 = z ? st(i3, i5) : st(i3, i5, this.f3789a);
        } else if (i4 == 2) {
            int i6 = this.rt;
            st2 = z ? st(i2, i6) : st(i2, i6, this.b);
        } else {
            if (i4 != 4) {
                if (i4 != 7) {
                    if (z) {
                        st3 = st(i, this.gu);
                        st4 = st(i2, this.rt);
                        st5 = st(i3, this.oj);
                    } else {
                        st3 = st(i, this.gu, this.jz);
                        st4 = st(i2, this.rt, this.b);
                        st5 = st(i3, this.oj, this.f3789a);
                    }
                    if (st3 || st4 || st5) {
                        return true;
                    }
                } else if (z) {
                    if (st(i, this.gu) && st(i2, this.rt) && st(i3, this.oj)) {
                        return true;
                    }
                } else if (st(i, this.gu, this.jz) && st(i2, this.rt, this.b) && st(i3, this.oj, this.f3789a)) {
                    return true;
                }
                return false;
            }
            int i7 = this.gu;
            st2 = z ? st(i, i7) : st(i, i7, this.jz);
        }
        return st2;
    }

    public boolean st() {
        return this.i;
    }

    private float st(float f, float f2, float f3) {
        return Math.max(Math.max(f2, f), f3);
    }

    private void st(boolean z, double d, SensorEvent sensorEvent) {
        if (!dm() && z) {
            mi(1);
        } else if (z) {
            this.jf = System.currentTimeMillis();
            this.p = true;
            eb((float) d);
        } else if (this.p && System.currentTimeMillis() - this.jf >= 500) {
            this.i = false;
            lg();
        }
        if (z) {
            st(1, sensorEvent.values);
        }
    }

    private void st(boolean z, SensorEvent sensorEvent) {
        if (z) {
            float[] fArr = sensorEvent.values;
            int st2 = st(fArr[0], this.gu);
            int st3 = st(fArr[1], this.rt);
            int st4 = st(fArr[2], this.oj);
            if (ix(st2, st3, st4, false)) {
                st(st2, st3, st4, true);
                mi(3);
            } else {
                this.gu |= st2;
                if (st2 <= 0) {
                    st2 = this.jz;
                }
                this.jz = st2;
                this.rt |= st3;
                if (st3 <= 0) {
                    st3 = this.b;
                }
                this.b = st3;
                this.oj |= st4;
                if (st4 <= 0) {
                    st4 = this.f3789a;
                }
                this.f3789a = st4;
            }
            st(1, sensorEvent.values);
        }
    }

    private boolean st(boolean z, boolean z2, boolean z3, boolean z4) {
        if (!z) {
            ix(false);
            return true;
        }
        int re = z2 ? re(this.mp[0]) : 0;
        int re2 = z3 ? re(this.mp[1]) : 0;
        int re3 = z4 ? re(this.mp[2]) : 0;
        if (this.q != 7) {
            ix(false);
        }
        if (!st(re, this.gu) && !st(re2, this.rt) && !st(re3, this.oj)) {
            if (this.nh != 1) {
                st(re, re2, re3, false);
            } else if (z2 || z3 || z4) {
                this.gu = re;
                this.rt = re2;
                this.oj = re3;
            }
            return false;
        }
        st(re, re2, re3, true);
        return true;
    }

    private void st(int i, int i2, int i3, boolean z) {
        if (z) {
            this.gu = 0;
            this.rt = 0;
            this.oj = 0;
            this.jz = 0;
            this.b = 0;
            this.f3789a = 0;
            return;
        }
        if (i == 0) {
            i = this.gu;
        }
        this.gu = i;
        if (i2 == 0) {
            i2 = this.rt;
        }
        this.rt = i2;
        if (i3 == 0) {
            i3 = this.oj;
        }
        this.oj = i3;
    }

    private int st(float f, int i) {
        if (f != 0.0f) {
            return re(f);
        }
        if (i == 0) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    private void st(int i, float[] fArr) {
        p.st().st(this.d, i, fArr);
    }
}
