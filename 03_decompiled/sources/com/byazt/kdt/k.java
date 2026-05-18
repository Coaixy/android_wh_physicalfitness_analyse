package com.byazt.kdt;

import android.content.Context;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.Loader;
import com.bykv.vk.openvk.api.proto.Manager;
import com.bykv.vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1699, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements Bridge, Manager {
    public final Function<SparseArray<Object>, Object> st;

    public k(Function<SparseArray<Object>, Object> function) {
        this.st = function;
    }

    @Override // com.bykv.vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        if (this.st == null) {
            return null;
        }
        com.byazt.ff.st stVar = new com.byazt.ff.st(valueSet);
        stVar.put(-99999987, Integer.valueOf(i));
        stVar.put(-99999985, cls);
        T t = (T) com.byazt.gzg.st.ix(this.st.apply(stVar));
        return t != null ? t : (T) com.byazt.n.l.l.apply(stVar);
    }

    @Override // com.bykv.vk.openvk.api.proto.Manager
    public Loader createLoader(Context context) {
        if (this.st == null) {
            return null;
        }
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, -999800);
        sparseArray.put(-99999985, Function.class);
        sparseArray.put(-998000, context);
        Object apply = this.st.apply(sparseArray);
        if (apply instanceof Function) {
            return new l((Function) apply);
        }
        return null;
    }

    @Override // com.bykv.vk.openvk.api.proto.Manager
    public Bridge getBridge(int i) {
        if (this.st == null) {
            return null;
        }
        SparseArray<Object> sparseArray = new SparseArray<>();
        if (i == 1) {
            i = 999801;
        }
        sparseArray.put(-99999987, Integer.valueOf(i));
        sparseArray.put(-99999985, Function.class);
        Object apply = this.st.apply(sparseArray);
        if (apply instanceof Function) {
            return new com.byazt.ff.ix((Function) apply);
        }
        return null;
    }

    @Override // com.bykv.vk.openvk.api.proto.Bridge
    public ValueSet values() {
        if (this.st == null) {
            return null;
        }
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, -99999986);
        sparseArray.put(-99999985, SparseArray.class);
        Object apply = this.st.apply(sparseArray);
        if (apply instanceof SparseArray) {
            return com.byazt.gzg.st.ix((SparseArray<Object>) apply);
        }
        return null;
    }
}
