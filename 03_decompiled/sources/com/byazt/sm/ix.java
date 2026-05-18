package com.byazt.sm;

import android.util.SparseArray;
import com.byazt.sm.st;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1055, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements st.InterfaceC0271st {
    public Function<SparseArray<Object>, Object> st;

    public ix(Function<SparseArray<Object>, Object> function) {
        this.st = function;
    }

    @Override // com.byazt.sm.st.InterfaceC0271st
    public void ix() {
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, 1);
        Function<SparseArray<Object>, Object> function = this.st;
        if (function != null) {
            function.apply(sparseArray);
        }
    }

    @Override // com.byazt.sm.st.InterfaceC0271st
    public void st() {
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, 0);
        Function<SparseArray<Object>, Object> function = this.st;
        if (function != null) {
            function.apply(sparseArray);
        }
    }
}
