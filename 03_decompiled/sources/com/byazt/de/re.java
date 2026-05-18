package com.byazt.de;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 162, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re extends com.byazt.ls.k implements Supplier<SparseArray<Object>> {
    public com.byazt.cy.l st;

    public re(com.byazt.cy.l lVar) {
        this.st = lVar;
    }

    @Override // com.byazt.ls.k
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == -99999986) {
            return (T) st().sparseArray();
        }
        return null;
    }

    @Override // java.util.function.Supplier
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public SparseArray<Object> get() {
        PluginValueSet st = st();
        if (st != null) {
            return st.sparseArray();
        }
        return null;
    }

    public PluginValueSet st() {
        com.byazt.n.st st = com.byazt.n.st.st();
        com.byazt.cy.l lVar = this.st;
        st.st(8481, lVar != null ? lVar.st() : 0.0d);
        com.byazt.cy.l lVar2 = this.st;
        st.st(8482, lVar2 != null ? lVar2.ix() : 0.0d);
        return st.ix();
    }
}
