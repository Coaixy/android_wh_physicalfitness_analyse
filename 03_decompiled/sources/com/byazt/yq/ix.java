package com.byazt.yq;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 153, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix implements Function<SparseArray<Object>, Object> {
    public PluginValueSet st;

    private PluginValueSet mi() {
        com.byazt.n.st st = com.byazt.n.st.st();
        st.st(271001, com.byazt.th.k.st((Supplier) new Supplier<String>() { // from class: com.byazt.yq.ix.1
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return ix.this.st();
            }
        }));
        st.st(271002, com.byazt.th.k.st((Supplier) new Supplier<String>() { // from class: com.byazt.yq.ix.2
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return ix.this.ix();
            }
        }));
        st.st(271003, com.byazt.th.k.st((Supplier) new Supplier<String>() { // from class: com.byazt.yq.ix.3
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return ix.this.l();
            }
        }));
        st.st(271004, com.byazt.th.k.st((Supplier) new Supplier<Integer>() { // from class: com.byazt.yq.ix.4
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(ix.this.k());
            }
        }));
        st.st(271005, com.byazt.th.k.st((Supplier) new Supplier<String>() { // from class: com.byazt.yq.ix.5
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return ix.this.eb();
            }
        }));
        return st.ix();
    }

    public abstract String eb();

    public abstract String ix();

    public abstract int k();

    public abstract String l();

    public PluginValueSet re() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return com.byazt.n.st.st(pluginValueSet).ix();
        }
        PluginValueSet mi = mi();
        this.st = mi;
        return com.byazt.n.st.st(mi).ix();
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
        return re().sparseArray();
    }

    public abstract String st();
}
