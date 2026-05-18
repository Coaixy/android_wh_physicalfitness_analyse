package com.byazt.gj;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

@com.byazt.od.st(st = {0, 1, 28, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi extends l {
    public final Paint dm;
    public final Rect lg;
    public final Rect m;
    public final com.byazt.ya.lg mi;
    public com.byazt.pva.st<Bitmap, Bitmap> sl;
    public com.byazt.pva.st<ColorFilter, ColorFilter> v;

    public mi(com.byazt.ya.dm dmVar, dm dmVar2) {
        super(dmVar, dmVar2);
        this.dm = new com.byazt.fr.st(3);
        this.lg = new Rect();
        this.m = new Rect();
        this.mi = dmVar.re(dmVar2.mi());
    }

    private Bitmap ax() {
        Bitmap mi;
        com.byazt.pva.st<Bitmap, Bitmap> stVar = this.sl;
        if (stVar != null && (mi = stVar.mi()) != null) {
            return mi;
        }
        Bitmap eb = this.ix.eb(this.l.mi());
        if (eb != null) {
            return eb;
        }
        com.byazt.ya.lg lgVar = this.mi;
        if (lgVar != null) {
            return lgVar.ek();
        }
        return null;
    }

    @Override // com.byazt.gj.l
    public void ix(Canvas canvas, Matrix matrix, int i) {
        super.ix(canvas, matrix, i);
        Bitmap ax = ax();
        if (ax == null || ax.isRecycled() || this.mi == null) {
            return;
        }
        float st = com.byazt.fn.lg.st();
        this.dm.setAlpha(i);
        com.byazt.pva.st<ColorFilter, ColorFilter> stVar = this.v;
        if (stVar != null) {
            this.dm.setColorFilter(stVar.mi());
        }
        canvas.save();
        canvas.concat(matrix);
        this.lg.set(0, 0, ax.getWidth(), ax.getHeight());
        if (this.ix.re()) {
            this.m.set(0, 0, (int) (this.mi.st() * st), (int) (this.mi.ix() * st));
        } else {
            this.m.set(0, 0, (int) (ax.getWidth() * st), (int) (ax.getHeight() * st));
        }
        canvas.drawBitmap(ax, this.lg, this.m, this.dm);
        canvas.restore();
    }

    @Override // com.byazt.gj.l, com.byazt.tj.eb
    public void st(RectF rectF, Matrix matrix, boolean z) {
        super.st(rectF, matrix, z);
        if (this.mi != null) {
            float st = com.byazt.fn.lg.st();
            rectF.set(0.0f, 0.0f, this.mi.st() * st, this.mi.ix() * st);
            this.st.mapRect(rectF);
        }
    }
}
