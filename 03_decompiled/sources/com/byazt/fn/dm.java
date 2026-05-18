package com.byazt.fn;

import android.graphics.Path;
import android.graphics.PointF;
import com.byazt.kx.ax;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 503, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm {
    public static final PointF st = new PointF();

    private static int ix(int i, int i2) {
        int i3 = i / i2;
        return (((i ^ i2) >= 0) || i % i2 == 0) ? i3 : i3 - 1;
    }

    public static boolean l(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    public static float st(float f, float f2, @FloatRange(from = 0.0d, to = 1.0d) float f3) {
        return f + (f3 * (f2 - f));
    }

    public static int st(int i, int i2, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        return (int) (i + (f * (i2 - i)));
    }

    public static float ix(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static PointF st(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static void st(ax axVar, Path path) {
        path.reset();
        PointF st2 = axVar.st();
        path.moveTo(st2.x, st2.y);
        st.set(st2.x, st2.y);
        for (int i = 0; i < axVar.l().size(); i++) {
            com.byazt.ni.st stVar = axVar.l().get(i);
            PointF st3 = stVar.st();
            PointF ix = stVar.ix();
            PointF l = stVar.l();
            PointF pointF = st;
            if (st3.equals(pointF) && ix.equals(l)) {
                path.lineTo(l.x, l.y);
            } else {
                path.cubicTo(st3.x, st3.y, ix.x, ix.y, l.x, l.y);
            }
            pointF.set(l.x, l.y);
        }
        if (axVar.ix()) {
            path.close();
        }
    }

    public static int st(float f, float f2) {
        return st((int) f, (int) f2);
    }

    private static int st(int i, int i2) {
        return i - (i2 * ix(i, i2));
    }

    public static int st(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }
}
