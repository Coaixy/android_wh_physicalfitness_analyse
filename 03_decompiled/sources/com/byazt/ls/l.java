package com.byazt.ls;

import android.util.SparseArray;
import com.byazt.hv.z;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1381, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public ix ix;
    public final Function<SparseArray<Object>, Object> st;

    public l(Function<SparseArray<Object>, Object> function) {
        this.st = function;
    }

    public void st(ix ixVar) {
        this.ix = ixVar;
    }

    public void st(int i, SparseArray<Object> sparseArray) {
        ix ixVar;
        if (com.byazt.n.st.st(sparseArray).ix().booleanValue(-999903) && i == 8001 && (ixVar = this.ix) != null) {
            ixVar.st(true);
        } else if (this.st != null) {
            this.st.apply(com.byazt.th.k.st(z.k) ? com.byazt.kz.k.st(sparseArray).st(i).st(Void.class).ix() : com.byazt.kz.k.st().st(i).st(Void.class).st(-99999979, sparseArray).ix());
        }
    }
}
