package com.byazt.pll;

import android.util.SparseArray;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1439, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public final Function<SparseArray<Object>, Object> st;

    public st(Object obj) {
        this.st = obj != null ? (Function) obj : com.byazt.n.st.ix;
    }

    public void st() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 223101);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }
}
