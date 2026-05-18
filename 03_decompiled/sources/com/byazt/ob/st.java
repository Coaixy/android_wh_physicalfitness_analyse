package com.byazt.ob;

import android.util.SparseArray;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1328, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends ix {
    public final Function<SparseArray<Object>, Object> st;

    public st(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.st = function == null ? com.byazt.n.st.ix : function;
    }

    public void st() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 151105);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }
}
