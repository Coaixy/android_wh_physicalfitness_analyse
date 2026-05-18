package com.byazt.ff;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1835, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements Bridge {
    public final Function<SparseArray<Object>, Object> st;

    public ix(Function<SparseArray<Object>, Object> function) {
        this.st = function;
    }

    @Override // com.bykv.vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        if (i == -99999977) {
            if (this.st instanceof l) {
                T t = (T) this.st.apply(com.byazt.kz.k.st().st(-99999977).st(Bridge.class).ix());
                if (t instanceof Bridge) {
                    return t;
                }
            }
            return (T) this.st;
        }
        if (this.st == null) {
            return null;
        }
        st stVar = new st(valueSet);
        stVar.put(-99999987, Integer.valueOf(i));
        stVar.put(-99999985, cls);
        T t2 = (T) com.byazt.gzg.st.ix(this.st.apply(stVar));
        return t2 != null ? t2 : (T) com.byazt.n.l.l.apply(stVar);
    }

    @Override // com.bykv.vk.openvk.api.proto.Bridge
    public ValueSet values() {
        Function<SparseArray<Object>, Object> function = this.st;
        if (function != null) {
            return com.byazt.gzg.st.ix(com.byazt.gzg.st.st(function));
        }
        return null;
    }
}
