package com.byazt.pll;

import android.util.SparseArray;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1439, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public final Function<SparseArray<Object>, Object> st;

    public ix(Function<SparseArray<Object>, Object> function) {
        this.st = function == null ? com.byazt.n.st.ix : function;
    }

    public void st(int i, Map map) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, map);
        sparseArray.put(-99999987, 100101);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }
}
