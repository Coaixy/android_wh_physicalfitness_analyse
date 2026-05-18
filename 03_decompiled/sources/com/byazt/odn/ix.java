package com.byazt.odn;

import android.util.SparseArray;
import android.view.View;
import com.byazt.hd.ax;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 482, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends l {
    public ix(com.byazt.mn.ix ixVar, Function<SparseArray<Object>, Object> function) {
        super(ixVar, function);
    }

    @Override // com.byazt.esl.l
    public View lg() {
        return yj();
    }

    public View yj() {
        try {
            if (((l) this).lg != null) {
                Object apply = ((l) this).lg.apply(com.byazt.kz.k.st().st(8113).st(View.class).ix());
                if (apply instanceof View) {
                    return (View) apply;
                }
                return null;
            }
        } catch (Exception e) {
            ax.st(e);
        }
        return null;
    }
}
