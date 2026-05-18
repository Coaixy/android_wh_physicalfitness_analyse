package com.byazt.kz;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 1094, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static PluginValueSet ix(Function<SparseArray<Object>, Object> function) {
        if (function == null) {
            return com.byazt.n.st.st().ix();
        }
        Object apply = ((function instanceof Supplier) && st(com.byazt.m.st.st().ix())) ? ((Supplier) function).get() : function.apply(k.st().st(-99999986).st(SparseArray.class).ix());
        return apply instanceof SparseArray ? com.byazt.n.st.st((SparseArray<Object>) apply).ix() : com.byazt.n.st.st().ix();
    }

    public static boolean st(int i) {
        return i >= 6803 && i < 7000;
    }

    public static SparseArray<Object> st(Function<SparseArray<Object>, Object> function) {
        if (function == null) {
            return new SparseArray<>();
        }
        Object apply = function.apply(k.st().st(-99999986).st(SparseArray.class).ix());
        return apply instanceof SparseArray ? (SparseArray) apply : new SparseArray<>();
    }
}
