package com.byazt.gj;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import com.byazt.ya.jf;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 28, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class t extends mi {
    public int dm;
    public int lg;
    public final Map<String, Object> m;

    public t(com.byazt.ya.dm dmVar, dm dmVar2, Context context) {
        super(dmVar, dmVar2);
        this.dm = -1;
        this.lg = -1;
        HashMap hashMap = new HashMap();
        this.m = hashMap;
        if (((mi) this).mi != null) {
            float st = com.byazt.fn.lg.st();
            this.dm = (int) (((mi) this).mi.st() * st);
            this.lg = (int) (((mi) this).mi.ix() * st);
            hashMap.put("ugen_url", ((mi) this).mi.k());
            hashMap.put("ugen_md5", ((mi) this).mi.eb());
            hashMap.put("ugen_v", ((mi) this).mi.re());
            hashMap.put("ugen_w", Integer.valueOf(this.dm));
            hashMap.put("ugen_h", Integer.valueOf(this.lg));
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
        View st2 = st != null ? st.st("view:", this.m) : null;
        if (this.dm <= 0 || st2 == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        st(i);
        float dm = dm();
        st(st2, this.dm, this.lg);
        st2.setAlpha(dm);
        st2.draw(canvas);
        canvas.restore();
    }
}
