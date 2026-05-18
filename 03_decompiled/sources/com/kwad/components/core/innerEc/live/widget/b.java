package com.kwad.components.core.innerEc.live.widget;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements Interpolator {
    private int XE = 0;
    private final PointF XF;
    private final PointF XG;

    public b(float f, float f2, float f3, float f4) {
        PointF pointF = new PointF();
        this.XF = pointF;
        PointF pointF2 = new PointF();
        this.XG = pointF2;
        pointF.x = 0.42f;
        pointF.y = 0.0f;
        pointF2.x = 0.58f;
        pointF2.y = 1.0f;
    }

    private static double a(double d, double d2, double d3, double d4, double d5) {
        double d6 = 1.0d - d;
        double d7 = d * d;
        double d8 = d6 * d6;
        return (d8 * d6 * 0.0d) + (d8 * 3.0d * d * d3) + (d6 * 3.0d * d7 * d4) + (d7 * d * 1.0d);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        int i = this.XE;
        float f2 = f;
        while (true) {
            if (i >= 4096) {
                break;
            }
            f2 = (i * 1.0f) / 4096.0f;
            if (a(f2, 0.0d, this.XF.x, this.XG.x, 1.0d) >= f) {
                this.XE = i;
                break;
            }
            i++;
        }
        double a2 = a(f2, 0.0d, this.XF.y, this.XG.y, 1.0d);
        if (a2 > 0.999d) {
            this.XE = 0;
            a2 = 1.0d;
        }
        return (float) a2;
    }
}
