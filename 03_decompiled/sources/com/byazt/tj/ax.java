package com.byazt.tj;

import android.graphics.Path;
import android.graphics.PointF;
import com.byazt.kx.m;
import com.byazt.kx.q;
import com.byazt.pva.st;
import com.tencent.smtt.sdk.TbsListener;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 184, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax implements st.InterfaceC0251st, t, v {
    public final com.byazt.pva.st<?, PointF> dm;
    public final boolean eb;
    public boolean ek;
    public final String ix;
    public final m.st k;
    public final com.byazt.ya.dm l;
    public final com.byazt.pva.st<?, Float> lg;
    public final com.byazt.pva.st<?, Float> m;
    public final com.byazt.pva.st<?, Float> mi;
    public final boolean re;
    public final com.byazt.pva.st<?, Float> sl;
    public final com.byazt.pva.st<?, Float> t;
    public final com.byazt.pva.st<?, Float> v;
    public final Path st = new Path();
    public final ix ax = new ix();

    @com.byazt.od.st(st = {0, 1, 184, 222})
    /* renamed from: com.byazt.tj.ax$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[m.st.values().length];
            st = iArr;
            try {
                iArr[m.st.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[m.st.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ax(com.byazt.ya.dm dmVar, com.byazt.gj.l lVar, com.byazt.kx.m mVar) {
        this.l = dmVar;
        this.ix = mVar.st();
        m.st type = mVar.getType();
        this.k = type;
        this.eb = mVar.lg();
        this.re = mVar.m();
        com.byazt.pva.st<Float, Float> st = mVar.ix().st();
        this.mi = st;
        com.byazt.pva.st<PointF, PointF> st2 = mVar.l().st();
        this.dm = st2;
        com.byazt.pva.st<Float, Float> st3 = mVar.k().st();
        this.lg = st3;
        com.byazt.pva.st<Float, Float> st4 = mVar.re().st();
        this.v = st4;
        com.byazt.pva.st<Float, Float> st5 = mVar.dm().st();
        this.t = st5;
        m.st stVar = m.st.STAR;
        if (type == stVar) {
            this.m = mVar.eb().st();
            this.sl = mVar.mi().st();
        } else {
            this.m = null;
            this.sl = null;
        }
        lVar.st(st);
        lVar.st(st2);
        lVar.st(st3);
        lVar.st(st4);
        lVar.st(st5);
        if (type == stVar) {
            lVar.st(this.m);
            lVar.st(this.sl);
        }
        st.st(this);
        st2.st(this);
        st3.st(this);
        st4.st(this);
        st5.st(this);
        if (type == stVar) {
            this.m.st(this);
            this.sl.st(this);
        }
    }

    private void eb() {
        int i;
        double d;
        double d2;
        double d3;
        int floor = (int) Math.floor(this.mi.mi().floatValue());
        double radians = Math.toRadians((this.lg == null ? 0.0d : r2.mi().floatValue()) - 90.0d);
        double d4 = floor;
        float floatValue = this.t.mi().floatValue() / 100.0f;
        float floatValue2 = this.v.mi().floatValue();
        double d5 = floatValue2;
        float cos = (float) (Math.cos(radians) * d5);
        float sin = (float) (Math.sin(radians) * d5);
        this.st.moveTo(cos, sin);
        double d6 = (float) (6.283185307179586d / d4);
        double d7 = radians + d6;
        double ceil = Math.ceil(d4);
        int i2 = 0;
        while (i2 < ceil) {
            float cos2 = (float) (Math.cos(d7) * d5);
            double d8 = ceil;
            float sin2 = (float) (d5 * Math.sin(d7));
            if (floatValue != 0.0f) {
                d2 = d5;
                i = i2;
                d = d7;
                double atan2 = (float) (Math.atan2(sin, cos) - 1.5707963267948966d);
                float cos3 = (float) Math.cos(atan2);
                float sin3 = (float) Math.sin(atan2);
                d3 = d6;
                double atan22 = (float) (Math.atan2(sin2, cos2) - 1.5707963267948966d);
                float f = floatValue2 * floatValue * 0.25f;
                this.st.cubicTo(cos - (cos3 * f), sin - (sin3 * f), cos2 + (((float) Math.cos(atan22)) * f), sin2 + (f * ((float) Math.sin(atan22))), cos2, sin2);
            } else {
                i = i2;
                d = d7;
                d2 = d5;
                d3 = d6;
                this.st.lineTo(cos2, sin2);
            }
            d7 = d + d3;
            i2 = i + 1;
            sin = sin2;
            cos = cos2;
            ceil = d8;
            d5 = d2;
            d6 = d3;
        }
        PointF mi = this.dm.mi();
        this.st.offset(mi.x, mi.y);
        this.st.close();
    }

    private void ix() {
        this.ek = false;
        this.l.invalidateSelf();
    }

    private void l() {
        int i;
        float f;
        float f2;
        double d;
        float f3;
        float f4;
        float f5;
        float f6;
        double d2;
        float f7;
        float f8;
        float f9;
        double d3;
        float floatValue = this.mi.mi().floatValue();
        double radians = Math.toRadians((this.lg == null ? 0.0d : r2.mi().floatValue()) - 90.0d);
        double d4 = floatValue;
        float f10 = (float) (6.283185307179586d / d4);
        if (this.re) {
            f10 *= -1.0f;
        }
        float f11 = f10 / 2.0f;
        float f12 = floatValue - ((int) floatValue);
        int i2 = (f12 > 0.0f ? 1 : (f12 == 0.0f ? 0 : -1));
        if (i2 != 0) {
            radians += (1.0f - f12) * f11;
        }
        float floatValue2 = this.v.mi().floatValue();
        float floatValue3 = this.m.mi().floatValue();
        com.byazt.pva.st<?, Float> stVar = this.sl;
        float floatValue4 = stVar != null ? stVar.mi().floatValue() / 100.0f : 0.0f;
        com.byazt.pva.st<?, Float> stVar2 = this.t;
        float floatValue5 = stVar2 != null ? stVar2.mi().floatValue() / 100.0f : 0.0f;
        if (i2 != 0) {
            f4 = ((floatValue2 - floatValue3) * f12) + floatValue3;
            i = i2;
            double d5 = f4;
            float cos = (float) (d5 * Math.cos(radians));
            f3 = (float) (d5 * Math.sin(radians));
            this.st.moveTo(cos, f3);
            d = radians + ((f10 * f12) / 2.0f);
            f = cos;
            f2 = f11;
        } else {
            i = i2;
            double d6 = floatValue2;
            float cos2 = (float) (Math.cos(radians) * d6);
            float sin = (float) (d6 * Math.sin(radians));
            this.st.moveTo(cos2, sin);
            f = cos2;
            f2 = f11;
            d = radians + f2;
            f3 = sin;
            f4 = 0.0f;
        }
        double ceil = Math.ceil(d4) * 2.0d;
        int i3 = 0;
        float f13 = f2;
        float f14 = f;
        boolean z = false;
        while (true) {
            double d7 = i3;
            if (d7 >= ceil) {
                PointF mi = this.dm.mi();
                this.st.offset(mi.x, mi.y);
                this.st.close();
                return;
            }
            float f15 = z ? floatValue2 : floatValue3;
            if (f4 == 0.0f || d7 != ceil - 2.0d) {
                f5 = f10;
                f6 = f13;
            } else {
                f5 = f10;
                f6 = (f10 * f12) / 2.0f;
            }
            if (f4 == 0.0f || d7 != ceil - 1.0d) {
                d2 = d7;
                f7 = f4;
                f4 = f15;
            } else {
                d2 = d7;
                f7 = f4;
            }
            double d8 = f4;
            double d9 = ceil;
            float cos3 = (float) (d8 * Math.cos(d));
            float sin2 = (float) (d8 * Math.sin(d));
            if (floatValue4 == 0.0f && floatValue5 == 0.0f) {
                this.st.lineTo(cos3, sin2);
                d3 = d;
                f8 = floatValue4;
                f9 = floatValue5;
            } else {
                f8 = floatValue4;
                double atan2 = (float) (Math.atan2(f3, f14) - 1.5707963267948966d);
                float cos4 = (float) Math.cos(atan2);
                float sin3 = (float) Math.sin(atan2);
                f9 = floatValue5;
                d3 = d;
                double atan22 = (float) (Math.atan2(sin2, cos3) - 1.5707963267948966d);
                float cos5 = (float) Math.cos(atan22);
                float sin4 = (float) Math.sin(atan22);
                float f16 = z ? f8 : f9;
                float f17 = z ? f9 : f8;
                float f18 = (z ? floatValue3 : floatValue2) * f16 * 0.47829f;
                float f19 = cos4 * f18;
                float f20 = f18 * sin3;
                float f21 = (z ? floatValue2 : floatValue3) * f17 * 0.47829f;
                float f22 = cos5 * f21;
                float f23 = f21 * sin4;
                if (i != 0) {
                    if (i3 == 0) {
                        f19 *= f12;
                        f20 *= f12;
                    } else if (d2 == d9 - 1.0d) {
                        f22 *= f12;
                        f23 *= f12;
                    }
                }
                this.st.cubicTo(f14 - f19, f3 - f20, cos3 + f22, sin2 + f23, cos3, sin2);
            }
            d = d3 + f6;
            z = !z;
            i3++;
            f14 = cos3;
            f3 = sin2;
            floatValue5 = f9;
            floatValue4 = f8;
            f4 = f7;
            f10 = f5;
            ceil = d9;
        }
    }

    @Override // com.byazt.tj.t
    public Path k() {
        if (this.ek) {
            return this.st;
        }
        this.st.reset();
        if (this.eb) {
            this.ek = true;
            return this.st;
        }
        int i = AnonymousClass1.st[this.k.ordinal()];
        if (i == 1) {
            l();
        } else if (i == 2) {
            eb();
        }
        this.st.close();
        this.ax.st(this.st);
        this.ek = true;
        return this.st;
    }

    @Override // com.byazt.pva.st.InterfaceC0251st
    public void st() {
        ix();
    }

    @Override // com.byazt.tj.l
    public void st(List<l> list, List<l> list2) {
        for (int i = 0; i < list.size(); i++) {
            l lVar = list.get(i);
            if (lVar instanceof jf) {
                jf jfVar = (jf) lVar;
                if (jfVar.getType() == q.st.SIMULTANEOUSLY) {
                    this.ax.st(jfVar);
                    jfVar.st(this);
                }
            }
        }
    }
}
