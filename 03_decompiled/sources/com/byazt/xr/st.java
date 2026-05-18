package com.byazt.xr;

import android.util.SparseArray;
import android.view.View;
import com.byazt.uj.t;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1000, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public final Function<SparseArray<Object>, Object> st;

    public st(Function<SparseArray<Object>, Object> function) {
        this.st = function == null ? com.byazt.n.st.ix : function;
    }

    public void ix(View view, t tVar) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, view);
        sparseArray.put(1, tVar);
        sparseArray.put(-99999987, 141102);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

    public void st(View view, t tVar) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, view);
        sparseArray.put(1, tVar);
        sparseArray.put(-99999987, 141101);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

    public void st(t tVar) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, tVar);
        sparseArray.put(-99999987, 141103);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }
}
