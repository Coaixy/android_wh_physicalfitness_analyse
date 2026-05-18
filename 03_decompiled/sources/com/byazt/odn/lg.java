package com.byazt.odn;

import android.app.Activity;
import android.util.SparseArray;
import com.byazt.hd.ax;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 482, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg extends l {
    public lg(com.byazt.mn.ix ixVar, Function<SparseArray<Object>, Object> function) {
        super(ixVar, function);
    }

    public void l(Activity activity) {
        com.byazt.mn.ix ixVar = ((l) this).dm;
        if (ixVar != null) {
            ixVar.re();
        }
        if (((l) this).lg != null) {
            ((l) this).lg.apply(com.byazt.kz.k.st().st(8113).st(20033, activity).st(Void.class).ix());
        }
    }

    @Override // com.byazt.esl.l
    public void st(Activity activity, Object obj, String str) {
        try {
            l(activity);
        } catch (Exception e) {
            ax.st(e);
        }
    }
}
