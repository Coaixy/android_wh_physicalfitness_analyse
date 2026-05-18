package com.byazt.th;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bykv.vk.openvk.api.proto.ValueSet;
import java.util.function.Function;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 1554, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static boolean ix(int i) {
        return i >= 7000;
    }

    public static boolean st(int i) {
        return i >= 6803 && i < 7000;
    }

    public static <T> Object st(final Supplier<T> supplier) {
        return st(com.byazt.m.st.st().ix()) ? new ValueSet.ValueGetter<Object>() { // from class: com.byazt.th.k.1
            /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
            @Override // com.bykv.vk.openvk.api.proto.ValueSet.ValueGetter, java.util.function.Supplier
            public T get() {
                return supplier.get();
            }
        } : supplier;
    }

    public static Object st(SparseArray<Object> sparseArray) {
        return st(com.byazt.m.st.st().ix()) ? com.byazt.n.l.st(sparseArray).ix() : sparseArray;
    }

    public static PluginValueSet st(int i, PluginValueSet pluginValueSet) {
        if (st(com.byazt.m.st.st().ix())) {
            return com.byazt.n.st.st(((ValueSet) pluginValueSet.objectValue(i, ValueSet.class)).sparseArray()).ix();
        }
        return com.byazt.n.st.st((SparseArray<Object>) pluginValueSet.objectValue(i, SparseArray.class)).ix();
    }

    public static Object st(Object obj) {
        return (com.byazt.m.st.st().ix() < 6803 || com.byazt.m.st.st().ix() >= 6900 || !(obj instanceof Function)) ? obj : new com.byazt.yh.st((Function) obj);
    }
}
