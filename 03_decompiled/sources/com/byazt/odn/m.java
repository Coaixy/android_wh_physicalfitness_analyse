package com.byazt.odn;

import android.util.SparseArray;
import android.view.ViewGroup;
import com.byazt.hd.ax;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 482, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m extends l {
    public m(com.byazt.mn.ix ixVar, Function<SparseArray<Object>, Object> function) {
        super(ixVar, function);
    }

    public void ix(ViewGroup viewGroup) {
        com.byazt.mn.ix ixVar = ((l) this).dm;
        if (ixVar != null) {
            ixVar.re();
        }
        if (((l) this).lg != null) {
            ((l) this).lg.apply(com.byazt.kz.k.st().st(6152).st(20060, viewGroup).st(Void.class).ix());
        }
    }

    @Override // com.byazt.esl.l
    public void st(ViewGroup viewGroup) {
        try {
            ix(viewGroup);
        } catch (Exception e) {
            ax.st(e);
        }
    }
}
