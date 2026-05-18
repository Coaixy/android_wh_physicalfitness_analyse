package com.byazt.uh;

import android.app.Activity;
import android.app.Dialog;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.uj.mi;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 220, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements Function<SparseArray<Object>, Object> {
    public PluginValueSet st;

    private PluginValueSet ek() {
        com.byazt.n.st st = com.byazt.n.st.st();
        st.st(268101, com.byazt.th.k.st((Supplier) new Supplier<k>() { // from class: com.byazt.uh.st.1
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public k get() {
                return st.this.v();
            }
        }));
        return st.ix();
    }

    public PluginValueSet ax() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet ek = ek();
        this.st = ek;
        return ek;
    }

    public abstract String dm();

    public abstract String eb();

    public abstract mi ix(Activity activity);

    public abstract mi ix(Dialog dialog, Integer[] numArr);

    public abstract String ix();

    public abstract String k();

    public abstract String l();

    public abstract int lg();

    public abstract int m();

    public abstract List<String> mi();

    public abstract double re();

    public abstract boolean sl();

    public abstract l st(Activity activity);

    public abstract l st(Activity activity, Map<String, Object> map);

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        ix.objectValue(-99999985, Class.class);
        if (intValue == -99999986) {
            return ax().sparseArray();
        }
        switch (intValue) {
            case 268001:
                return st();
            case 268002:
                return ix();
            case 268003:
                return l();
            case 268004:
                return k();
            case 268005:
                return eb();
            case 268006:
                return Double.class.cast(Double.valueOf(re()));
            case 268007:
                return mi();
            case 268008:
                return dm();
            case 268009:
                return Integer.class.cast(Integer.valueOf(lg()));
            case 268010:
                return Integer.class.cast(Integer.valueOf(m()));
            case 268011:
                st((Activity) ix.objectValue(0, Activity.class), (ViewGroup) ix.objectValue(1, ViewGroup.class), (List) ix.objectValue(2, List.class), (List) ix.objectValue(3, List.class), (List) ix.objectValue(4, List.class), new com.byazt.ml.k((Function) ix.objectValue(5, Function.class)));
                return null;
            case 268012:
                return Boolean.class.cast(Boolean.valueOf(sl()));
            default:
                switch (intValue) {
                    case 268016:
                        st((Activity) ix.objectValue(0, Activity.class), new com.byazt.pz.st((Function) ix.objectValue(1, Function.class)));
                        return null;
                    case 268017:
                        st((Dialog) ix.objectValue(0, Dialog.class), (Integer[]) ix.arrayValue(1, Integer.class));
                        return null;
                    case 268018:
                        return ix((Activity) ix.objectValue(0, Activity.class));
                    case 268019:
                        return ix((Dialog) ix.objectValue(0, Dialog.class), (Integer[]) ix.arrayValue(1, Integer.class));
                    case 268020:
                        return t();
                    default:
                        switch (intValue) {
                            case 268102:
                                return st((Activity) ix.objectValue(0, Activity.class));
                            case 268103:
                                return st((Activity) ix.objectValue(0, Activity.class), (Map<String, Object>) ix.objectValue(1, Map.class));
                            default:
                                return null;
                        }
                }
        }
    }

    public abstract String st();

    public abstract void st(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.byazt.ml.k kVar);

    public abstract void st(Activity activity, com.byazt.pz.st stVar);

    public abstract void st(Dialog dialog, Integer[] numArr);

    public abstract com.byazt.uj.k t();

    public abstract k v();
}
