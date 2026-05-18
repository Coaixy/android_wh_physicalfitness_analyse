package com.byazt.gj;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;

@com.byazt.od.st(st = {0, 1, 28, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg extends l {
    public lg(com.byazt.ya.dm dmVar, dm dmVar2) {
        super(dmVar, dmVar2);
    }

    @Override // com.byazt.gj.l
    public void ix(Canvas canvas, Matrix matrix, int i) {
        super.ix(canvas, matrix, i);
    }

    @Override // com.byazt.gj.l, com.byazt.tj.eb
    public void st(RectF rectF, Matrix matrix, boolean z) {
        super.st(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
