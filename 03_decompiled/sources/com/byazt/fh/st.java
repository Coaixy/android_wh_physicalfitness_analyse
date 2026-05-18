package com.byazt.fh;

import android.util.SparseArray;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1255, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements Function<SparseArray<Object>, Object> {
    public static Function<SparseArray<Object>, Object> ix;
    public static volatile st st;

    private st() {
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        return null;
    }

    public static void st(Function<SparseArray<Object>, Object> function) {
        ix = function;
    }

    public static st st() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void st(String str, String str2) {
        if (ix != null) {
            com.byazt.n.st st2 = com.byazt.n.st.st();
            st2.st(20000, str);
            st2.st(20001, str2);
            st2.st(-99999987, 10000);
            st2.st(-99999985, Void.class);
            ix.apply(st2.ix().sparseArray());
        }
    }
}
