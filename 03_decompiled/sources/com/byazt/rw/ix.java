package com.byazt.rw;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 2343, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends com.byazt.vj.st {
    public final Function<SparseArray<Object>, Object> st;

    public ix(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.st = function == null ? com.byazt.n.st.ix : function;
    }

    public void eb() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 131107);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

    public void ix(Bundle bundle) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, bundle);
        sparseArray.put(-99999987, 131110);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

    public void mi() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 131109);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

    public void re() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 131108);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

    public void st(int i, String str) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, str);
        sparseArray.put(-99999987, 131106);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }
}
