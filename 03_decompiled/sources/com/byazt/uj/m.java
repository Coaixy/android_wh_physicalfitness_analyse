package com.byazt.uj;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 471, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class m extends t {
    public PluginValueSet st;

    private PluginValueSet gi() {
        com.byazt.n.st st = com.byazt.n.st.st(super.u_());
        st.st(160001, com.byazt.th.k.st((Supplier) new Supplier<Double>() { // from class: com.byazt.uj.m.1
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Double get() {
                return Double.valueOf(m.this.st());
            }
        }));
        st.st(160002, com.byazt.th.k.st((Supplier) new Supplier<com.byazt.lg.st>() { // from class: com.byazt.uj.m.2
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public com.byazt.lg.st get() {
                return m.this.ix();
            }
        }));
        st.st(160003, com.byazt.th.k.st((Supplier) new Supplier<Integer>() { // from class: com.byazt.uj.m.3
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(m.this.l());
            }
        }));
        st.st(160004, com.byazt.th.k.st((Supplier) new Supplier<Integer>() { // from class: com.byazt.uj.m.4
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(m.this.k());
            }
        }));
        return st.ix();
    }

    public abstract com.byazt.lg.st ix();

    public abstract int k();

    public abstract int l();

    public abstract double st();

    @Override // com.byazt.uj.t, com.byazt.uj.dm, java.util.function.Function
    /* renamed from: st */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        ix.objectValue(-99999985, Class.class);
        switch (intValue) {
            case -99999986:
                return u_().sparseArray();
            case 140111:
                Function function = (Function) ix.objectValue(0, Function.class);
                st(ix.intValue(1) == 1 ? new com.byazt.ml.eb(function) : new com.byazt.xr.l(function));
                return null;
            case 160101:
                st(new com.byazt.ev.st((Function) ix.objectValue(0, Function.class)));
                return null;
            case 160102:
                st(new com.byazt.ev.ix((Function) ix.objectValue(0, Function.class)));
                return null;
            default:
                return super.apply(sparseArray);
        }
    }

    public abstract void st(com.byazt.ev.ix ixVar);

    public abstract void st(com.byazt.ev.st stVar);

    @Override // com.byazt.uj.t
    public PluginValueSet u_() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet gi = gi();
        this.st = gi;
        return gi;
    }
}
