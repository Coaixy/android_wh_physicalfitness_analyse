package com.byazt.yq;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.List;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 153, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class l implements Function<SparseArray<Object>, Object> {
    public PluginValueSet st;

    private PluginValueSet st() {
        return com.byazt.n.st.st().ix();
    }

    public abstract st dm();

    public abstract boolean eb();

    public abstract List<st> lg();

    public abstract st m();

    public abstract List<st> mi();

    public abstract List<ix> re();

    public PluginValueSet v() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet st = st();
        this.st = st;
        return st;
    }

    @Override // java.util.function.Function
    /* renamed from: st */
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
        switch (intValue) {
        }
        return null;
    }
}
