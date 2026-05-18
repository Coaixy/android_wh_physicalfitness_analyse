package com.byazt.de;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.List;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 162, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi extends com.byazt.ls.k implements Supplier<SparseArray<Object>> {
    public com.byazt.ek.ix st;

    public mi(com.byazt.ek.ix ixVar) {
        this.st = ixVar;
    }

    @Override // com.byazt.ls.k
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == -99999986) {
            return (T) l().sparseArray();
        }
        return null;
    }

    public List<String> eb() {
        com.byazt.ek.ix ixVar = this.st;
        if (ixVar != null) {
            return ixVar.ix();
        }
        return null;
    }

    public boolean ix() {
        com.byazt.ek.ix ixVar = this.st;
        if (ixVar != null) {
            return ixVar.eb();
        }
        return true;
    }

    public List<String> k() {
        com.byazt.ek.ix ixVar = this.st;
        if (ixVar != null) {
            return ixVar.st();
        }
        return null;
    }

    public PluginValueSet l() {
        com.byazt.n.st st = com.byazt.n.st.st();
        st.st(8476, k());
        st.st(8477, eb());
        st.st(8478, re());
        st.st(8027, st());
        st.st(8028, ix());
        return st.ix();
    }

    @Override // java.util.function.Supplier
    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public SparseArray<Object> get() {
        PluginValueSet l = l();
        if (l != null) {
            return l.sparseArray();
        }
        return null;
    }

    public boolean re() {
        com.byazt.ek.ix ixVar = this.st;
        if (ixVar != null) {
            return ixVar.l();
        }
        return true;
    }

    public boolean st() {
        com.byazt.ek.ix ixVar = this.st;
        if (ixVar != null) {
            return ixVar.k();
        }
        return false;
    }
}
