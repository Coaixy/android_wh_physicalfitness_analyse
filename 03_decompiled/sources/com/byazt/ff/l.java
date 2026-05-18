package com.byazt.ff;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1835, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l implements Function<SparseArray<Object>, Object> {
    public final Bridge st;

    public l(Bridge bridge) {
        this.st = bridge;
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        Object call;
        if (sparseArray == null || this.st == null) {
            return com.byazt.n.l.l.apply(sparseArray);
        }
        int intValue = ((Integer) sparseArray.get(-99999987)).intValue();
        Class cls = (Class) sparseArray.get(-99999985);
        if (intValue == -99999977) {
            Bridge bridge = this.st;
            return (!(bridge instanceof ix) || (call = bridge.call(-99999977, com.byazt.n.l.st, Object.class)) == null) ? this.st : call;
        }
        if (intValue != -99999986) {
            return com.byazt.gzg.st.st(this.st.call(intValue, com.byazt.gzg.st.ix(sparseArray), cls));
        }
        ValueSet values = this.st.values();
        if (values == null) {
            return null;
        }
        return new st(values);
    }
}
