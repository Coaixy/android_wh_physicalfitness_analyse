package com.byazt.ml;

import android.util.SparseArray;
import android.view.View;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1027, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public final Function<SparseArray<Object>, Object> st;

    public ix(Function<SparseArray<Object>, Object> function) {
        this.st = function == null ? com.byazt.n.st.ix : function;
    }

    public View st(com.byazt.uh.st stVar) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, stVar);
        sparseArray.put(-99999987, 266013);
        sparseArray.put(-99999985, View.class);
        return (View) this.st.apply(sparseArray);
    }
}
