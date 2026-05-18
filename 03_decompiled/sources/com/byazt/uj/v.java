package com.byazt.uj;

import android.app.Activity;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 471, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class v extends dm {
    public PluginValueSet st;

    private PluginValueSet re() {
        com.byazt.n.st st = com.byazt.n.st.st();
        st.st(130001, com.byazt.th.k.st((Supplier) new Supplier<Integer>() { // from class: com.byazt.uj.v.1
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(v.this.st());
            }
        }));
        st.st(130002, com.byazt.th.k.st((Supplier) new Supplier<Map<String, Object>>() { // from class: com.byazt.uj.v.2
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return v.this.ix();
            }
        }));
        st.st(130003, com.byazt.th.k.st((Supplier) new Supplier<Integer>() { // from class: com.byazt.uj.v.3
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(v.this.l());
            }
        }));
        st.st(130004, com.byazt.th.k.st((Supplier) new Supplier<Long>() { // from class: com.byazt.uj.v.4
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Long get() {
                return Long.valueOf(v.this.k());
            }
        }));
        return st.ix();
    }

    public abstract com.byazt.yq.k eb();

    public abstract Map<String, Object> ix();

    public abstract long k();

    public abstract int l();

    public PluginValueSet lg() {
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
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        if (intValue == -99999986) {
            return lg().sparseArray();
        }
        if (intValue == 130106) {
            return eb();
        }
        switch (intValue) {
            case 130101:
                Function function = (Function) ix.objectValue(0, Function.class);
                st(ix.intValue(1) == 1 ? new com.byazt.rw.ix(function) : new com.byazt.vj.st(function));
                return null;
            case 130102:
                st(new com.byazt.pll.l((Function) ix.objectValue(0, Function.class)));
                return null;
            case 130103:
                st((Activity) ix.objectValue(0, Activity.class));
                return null;
            case 130104:
                st((Activity) ix.objectValue(0, Activity.class), ix.objectValue(1, Object.class), (String) ix.objectValue(2, String.class));
                return null;
            default:
                return super.apply(sparseArray);
        }
    }

    public abstract void st(Activity activity);

    public abstract void st(Activity activity, Object obj, String str);

    public abstract void st(com.byazt.pll.l lVar);

    public abstract void st(com.byazt.vj.st stVar);
}
