package com.byazt.ym;

import android.util.SparseArray;
import com.byazt.uj.v;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 726, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public final Function<SparseArray<Object>, Object> st;

    public k(Function<SparseArray<Object>, Object> function) {
        this.st = function == null ? com.byazt.n.st.ix : function;
    }

    public void ix(v vVar) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, vVar);
        sparseArray.put(-99999987, 132103);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

    public void st(int i, String str) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, str);
        sparseArray.put(-99999987, 132101);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

    public void st(v vVar) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, vVar);
        sparseArray.put(-99999987, 132102);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

    public void st() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 132104);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }
}
