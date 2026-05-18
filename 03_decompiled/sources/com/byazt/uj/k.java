package com.byazt.uj;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 471, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class k implements Function<SparseArray<Object>, Object> {
    public PluginValueSet st;

    private PluginValueSet l() {
        com.byazt.n.st st = com.byazt.n.st.st();
        st.st(243001, com.byazt.th.k.st((Supplier) new Supplier<List<re>>() { // from class: com.byazt.uj.k.1
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public List<re> get() {
                return k.this.st();
            }
        }));
        return st.ix();
    }

    public PluginValueSet ix() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet l = l();
        this.st = l;
        return l;
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        ix.objectValue(-99999985, Class.class);
        if (intValue != -99999986) {
            return null;
        }
        return ix().sparseArray();
    }

    public abstract List<re> st();
}
