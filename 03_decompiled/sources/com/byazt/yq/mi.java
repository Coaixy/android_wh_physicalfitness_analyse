package com.byazt.yq;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;

@com.byazt.od.st(st = {0, 1, 153, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class mi extends l {
    public PluginValueSet st;

    private PluginValueSet ix() {
        return com.byazt.n.st.st(super.v()).ix();
    }

    @Override // com.byazt.yq.l, java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        ix.objectValue(-99999985, Class.class);
        if (intValue == -99999986) {
            return v().sparseArray();
        }
        if (intValue != 270007) {
            return super.apply(sparseArray);
        }
        st();
        return null;
    }

    public abstract void st();

    @Override // com.byazt.yq.l
    public PluginValueSet v() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet ix = ix();
        this.st = ix;
        return ix;
    }
}
