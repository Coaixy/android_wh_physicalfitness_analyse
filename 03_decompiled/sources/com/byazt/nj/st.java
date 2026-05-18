package com.byazt.nj;

import android.util.SparseArray;
import com.byazt.kz.k;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 974, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static Function<SparseArray<Object>, Object> st;

    public static void st(Function<SparseArray<Object>, Object> function) {
        st = function;
    }

    public static void st(boolean z) {
        if (st != null) {
            k st2 = k.st();
            st2.st(10000).st(Void.class);
            st2.st(20000, Boolean.valueOf(z));
            st.apply(st2.ix());
        }
    }
}
