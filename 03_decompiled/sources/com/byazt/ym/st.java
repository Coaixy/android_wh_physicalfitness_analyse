package com.byazt.ym;

import android.util.SparseArray;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 726, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public final Function<SparseArray<Object>, Object> st;

    public st(Function<SparseArray<Object>, Object> function) {
        this.st = function == null ? com.byazt.n.st.ix : function;
    }

    public void ix(com.byazt.uj.ix ixVar) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, ixVar);
        sparseArray.put(-99999987, 114104);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

    public void st(com.byazt.uj.ix ixVar) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, ixVar);
        sparseArray.put(-99999987, 114102);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

    public void st(com.byazt.uj.st stVar) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, stVar);
        sparseArray.put(-99999987, 114103);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

    public void st(com.byazt.uj.ix ixVar, com.byazt.uj.st stVar) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, ixVar);
        sparseArray.put(1, stVar);
        sparseArray.put(-99999987, 114105);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }
}
