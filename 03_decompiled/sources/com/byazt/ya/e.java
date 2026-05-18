package com.byazt.ya;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.animation.Interpolator;

@com.byazt.od.st(st = {0, 1, 50, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e implements Interpolator {
    public final float[] ix;
    public final float[] st;

    public e(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int i = (int) (length / 0.002f);
        int i2 = i + 1;
        this.st = new float[i2];
        this.ix = new float[i2];
        float[] fArr = new float[2];
        for (int i3 = 0; i3 < i2; i3++) {
            pathMeasure.getPosTan((i3 * length) / i, fArr, null);
            this.st[i3] = fArr[0];
            this.ix[i3] = fArr[1];
        }
    }

    private static Path st(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        return path;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int length = this.st.length - 1;
        int i = 0;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.st[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.st;
        float f2 = fArr[length];
        float f3 = fArr[i];
        float f4 = f2 - f3;
        if (f4 == 0.0f) {
            return this.ix[i];
        }
        float f5 = (f - f3) / f4;
        float[] fArr2 = this.ix;
        float f6 = fArr2[i];
        return f6 + (f5 * (fArr2[length] - f6));
    }

    public e(float f, float f2, float f3, float f4) {
        this(st(f, f2, f3, f4));
    }
}
