package com.byazt.uh;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 220, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class l implements Function<SparseArray<Object>, Object> {
    public PluginValueSet st;

    private PluginValueSet l() {
        return com.byazt.n.st.st().ix();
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        ix.objectValue(-99999985, Class.class);
        switch (intValue) {
            case -99999986:
                return ix().sparseArray();
            case 270032:
                st();
                return null;
            case 270033:
                st(new com.byazt.ml.st((Function) ix.objectValue(0, Function.class)));
                return null;
            default:
                return null;
        }
    }

    public abstract void st();

    public abstract void st(com.byazt.ml.st stVar);
}
