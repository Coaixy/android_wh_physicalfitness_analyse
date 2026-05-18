package com.byazt.nk;

import android.util.SparseArray;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 774, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public final Function<SparseArray<Object>, Object> st;

    public re(Function<SparseArray<Object>, Object> function) {
        this.st = function == null ? com.byazt.n.st.ix : function;
    }

    public void st() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 270032);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

    public void st(l lVar) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, lVar);
        sparseArray.put(-99999987, 270033);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }
}
