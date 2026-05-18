package com.byazt.mz;

import android.util.SparseArray;
import com.byazt.n.l;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1603, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends st {
    private final Bridge st;

    public ix(Bridge bridge) {
        this.st = bridge == null ? l.ix : bridge;
    }

    public static Function<SparseArray<Object>, Object> st(Object obj) {
        if (obj instanceof Function) {
            return (Function) obj;
        }
        if (obj instanceof Bridge) {
            return new ix((Bridge) obj);
        }
        return null;
    }

    @Override // com.byazt.mz.st
    public <T> T applyFunction(int i, ValueSet valueSet, Class<T> cls) {
        return (T) this.st.call(i, valueSet, cls);
    }

    @Override // com.byazt.mz.st
    public SparseArray<Object> get() {
        if (this.st.values() == null) {
            return null;
        }
        SparseArray<Object> sparseArray = this.st.values().sparseArray();
        return sparseArray == null ? new SparseArray<>() : sparseArray;
    }
}
