package com.byazt.rw;

import android.util.SparseArray;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 2343, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public final Function<SparseArray<Object>, Object> st;

    public l(Function<SparseArray<Object>, Object> function) {
        this.st = function == null ? com.byazt.n.st.ix : function;
    }

    public void st(String str, com.byazt.zs.ix ixVar) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, str);
        sparseArray.put(1, ixVar);
        sparseArray.put(-99999987, 270026);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

    public void st(int i, String str) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, str);
        sparseArray.put(-99999987, 270027);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }
}
