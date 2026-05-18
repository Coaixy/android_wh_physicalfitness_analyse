package com.byazt.uj;

import android.app.Activity;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 471, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ek extends dm {
    public PluginValueSet st;

    private PluginValueSet re() {
        com.byazt.n.st st = com.byazt.n.st.st();
        st.st(120001, com.byazt.th.k.st((Supplier) new Supplier<Integer>() { // from class: com.byazt.uj.ek.1
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(ek.this.st());
            }
        }));
        st.st(120002, com.byazt.th.k.st((Supplier) new Supplier<Map<String, Object>>() { // from class: com.byazt.uj.ek.2
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return ek.this.ix();
            }
        }));
        st.st(120003, com.byazt.th.k.st((Supplier) new Supplier<Integer>() { // from class: com.byazt.uj.ek.3
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(ek.this.l());
            }
        }));
        st.st(120004, com.byazt.th.k.st((Supplier) new Supplier<Long>() { // from class: com.byazt.uj.ek.4
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Long get() {
                return Long.valueOf(ek.this.k());
            }
        }));
        return st.ix();
    }

    public abstract com.byazt.yq.re eb();

    public abstract Map<String, Object> ix();

    public abstract void ix(com.byazt.ro.st stVar);

    public abstract long k();

    public abstract int l();

    public PluginValueSet sl() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet re = re();
        this.st = re;
        return re;
    }

    public abstract int st();

    @Override // com.byazt.uj.dm, java.util.function.Function
    /* renamed from: st */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        ix.objectValue(-99999985, Class.class);
        if (intValue == -99999986) {
            return sl().sparseArray();
        }
        if (intValue == 121109) {
            return eb();
        }
        switch (intValue) {
            case 120101:
                st(new com.byazt.ro.st((Function) ix.objectValue(0, Function.class)));
                return null;
            case 120102:
                ix(new com.byazt.ro.st((Function) ix.objectValue(0, Function.class)));
                return null;
            case 120103:
                st(new com.byazt.ro.ix((Function) ix.objectValue(0, Function.class)));
                return null;
            case 120104:
                st(new com.byazt.pll.l((Function) ix.objectValue(0, Function.class)));
                return null;
            case 120105:
                st((Activity) ix.objectValue(0, Activity.class));
                return null;
            case 120106:
                st((Activity) ix.objectValue(0, Activity.class), ix.objectValue(1, Object.class), (String) ix.objectValue(2, String.class));
                return null;
            default:
                return super.apply(sparseArray);
        }
    }

    public abstract void st(Activity activity);

    public abstract void st(Activity activity, Object obj, String str);

    public abstract void st(com.byazt.pll.l lVar);

    public abstract void st(com.byazt.ro.ix ixVar);

    public abstract void st(com.byazt.ro.st stVar);
}
