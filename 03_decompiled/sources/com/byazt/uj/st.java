package com.byazt.uj;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 471, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements Function<SparseArray<Object>, Object> {
    public PluginValueSet st;

    private PluginValueSet k() {
        com.byazt.n.st st = com.byazt.n.st.st();
        st.st(263001, com.byazt.th.k.st((Supplier) new Supplier<Object>() { // from class: com.byazt.uj.st.1
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(st.this.st());
            }
        }));
        st.st(263002, com.byazt.th.k.st((Supplier) new Supplier<String>() { // from class: com.byazt.uj.st.2
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return st.this.ix();
            }
        }));
        return st.ix();
    }

    public abstract String ix();

    public PluginValueSet l() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet k = k();
        this.st = k;
        return k;
    }

    public abstract int st();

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
        return l().sparseArray();
    }
}
