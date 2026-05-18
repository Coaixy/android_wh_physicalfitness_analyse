package com.byazt.zs;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1734, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements Function<SparseArray<Object>, Object> {
    public PluginValueSet st;

    private PluginValueSet ix() {
        return com.byazt.n.st.st().ix();
    }

    public PluginValueSet st() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet ix = ix();
        this.st = ix;
        return ix;
    }

    public abstract void st(String str, com.byazt.ym.ix ixVar);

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
            return st().sparseArray();
        }
        if (intValue == 270031) {
            st((String) ix.objectValue(0, String.class), new com.byazt.ym.ix((Function) ix.objectValue(1, Function.class)));
        }
        return null;
    }
}
