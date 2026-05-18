package com.byazt.gj;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import com.byazt.ya.jf;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 28, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ax extends mi {
    public Path dm;
    public int lg;
    public int m;

    public ax(com.byazt.ya.dm dmVar, dm dmVar2, Context context) {
        super(dmVar, dmVar2);
        this.dm = null;
        this.lg = -1;
        this.m = -1;
        if (((mi) this).mi != null) {
            float st = com.byazt.fn.lg.st();
            this.lg = (int) (((mi) this).mi.st() * st);
            this.m = (int) (((mi) this).mi.ix() * st);
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, this.lg, this.m);
            Path path = new Path();
            this.dm = path;
            float f = st * 40.0f;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        }
    }

    private static void st(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // com.byazt.gj.mi, com.byazt.gj.l
    public void ix(Canvas canvas, Matrix matrix, int i) {
        jf st = this.ix.st();
        View st2 = st != null ? st.st("videoview:", null) : null;
        if (this.lg <= 0 || st2 == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        st(i);
        float dm = dm();
        st(st2, this.lg, this.m);
        st2.setAlpha(dm);
        canvas.clipPath(this.dm);
        st2.draw(canvas);
        canvas.restore();
    }
}
