package com.byazt.uj;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 471, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix extends dm {
    public PluginValueSet st;

    private PluginValueSet lg() {
        com.byazt.n.st st = com.byazt.n.st.st();
        st.st(110001, com.byazt.th.k.st((Supplier) new Supplier<View>() { // from class: com.byazt.uj.ix.1
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public View get() {
                return ix.this.l();
            }
        }));
        st.st(110003, com.byazt.th.k.st((Supplier) new Supplier<View>() { // from class: com.byazt.uj.ix.2
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public View get() {
                return ix.this.k();
            }
        }));
        st.st(110004, com.byazt.th.k.st((Supplier) new Supplier<Integer>() { // from class: com.byazt.uj.ix.3
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(ix.this.eb());
            }
        }));
        st.st(110005, com.byazt.th.k.st((Supplier) new Supplier<Map<String, Object>>() { // from class: com.byazt.uj.ix.4
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return ix.this.re();
            }
        }));
        return st.ix();
    }

    public abstract com.byazt.yq.mi dm();

    public abstract int eb();

    public abstract String ix();

    public abstract View k();

    public abstract View l();

    public abstract void mi();

    public abstract Map<String, Object> re();

    public PluginValueSet st() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet lg = lg();
        this.st = lg;
        return lg;
    }

    public abstract void st(ViewGroup viewGroup);

    public abstract void st(ViewGroup viewGroup, Activity activity);

    public abstract void st(com.byazt.pll.l lVar);

    public abstract void st(com.byazt.wc.ix ixVar);

    public abstract void st(com.byazt.wc.st stVar);

    @Override // com.byazt.uj.dm, java.util.function.Function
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
                return st().sparseArray();
            case 110101:
                mi();
                return null;
            case 110102:
                st(new com.byazt.pll.l((Function) ix.objectValue(0, Function.class)));
                return null;
            case 110103:
                st(new com.byazt.wc.st((Function) ix.objectValue(0, Function.class)));
                return null;
            case 110106:
                st(new com.byazt.wc.ix((Function) ix.objectValue(0, Function.class)));
                return null;
            case 110108:
                st((ViewGroup) ix.objectValue(0, ViewGroup.class));
                return null;
            case 110109:
                st((ViewGroup) ix.objectValue(0, ViewGroup.class), (Activity) ix.objectValue(1, Activity.class));
                return null;
            case 110110:
                return dm();
            default:
                return super.apply(sparseArray);
        }
    }
}
