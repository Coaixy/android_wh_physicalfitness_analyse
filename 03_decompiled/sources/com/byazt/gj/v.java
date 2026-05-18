package com.byazt.gj;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

@com.byazt.od.st(st = {0, 1, 28, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class v extends l {
    public final Paint dm;
    public final float[] lg;
    public final Path m;
    public final RectF mi;
    public com.byazt.pva.st<ColorFilter, ColorFilter> sl;
    public final dm v;

    public v(com.byazt.ya.dm dmVar, dm dmVar2) {
        super(dmVar, dmVar2);
        this.mi = new RectF();
        com.byazt.fr.st stVar = new com.byazt.fr.st();
        this.dm = stVar;
        this.lg = new float[8];
        this.m = new Path();
        this.v = dmVar2;
        stVar.setAlpha(0);
        stVar.setStyle(Paint.Style.FILL);
        stVar.setColor(dmVar2.e());
    }

    @Override // com.byazt.gj.l
    public void ix(Canvas canvas, Matrix matrix, int i) {
        super.ix(canvas, matrix, i);
        int alpha = Color.alpha(this.v.e());
        if (alpha == 0) {
            return;
        }
        int intValue = (int) ((i / 255.0f) * (((alpha / 255.0f) * (this.k.st() == null ? 100 : this.k.st().mi().intValue())) / 100.0f) * 255.0f);
        this.dm.setAlpha(intValue);
        com.byazt.pva.st<ColorFilter, ColorFilter> stVar = this.sl;
        if (stVar != null) {
            this.dm.setColorFilter(stVar.mi());
        }
        if (intValue > 0) {
            float[] fArr = this.lg;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.v.f();
            float[] fArr2 = this.lg;
            fArr2[3] = 0.0f;
            fArr2[4] = this.v.f();
            this.lg[5] = this.v.iy();
            float[] fArr3 = this.lg;
            fArr3[6] = 0.0f;
            fArr3[7] = this.v.iy();
            matrix.mapPoints(this.lg);
            this.m.reset();
            Path path = this.m;
            float[] fArr4 = this.lg;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.m;
            float[] fArr5 = this.lg;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.m;
            float[] fArr6 = this.lg;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.m;
            float[] fArr7 = this.lg;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.m;
            float[] fArr8 = this.lg;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.m.close();
            canvas.drawPath(this.m, this.dm);
        }
    }

    @Override // com.byazt.gj.l, com.byazt.tj.eb
    public void st(RectF rectF, Matrix matrix, boolean z) {
        super.st(rectF, matrix, z);
        this.mi.set(0.0f, 0.0f, this.v.f(), this.v.iy());
        this.st.mapRect(this.mi);
        rectF.set(this.mi);
    }
}
