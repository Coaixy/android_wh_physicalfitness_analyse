package com.byazt.uh;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 220, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix implements Function<SparseArray<Object>, Object> {
    public PluginValueSet st;

    private PluginValueSet ek() {
        return com.byazt.n.st.st().ix();
    }

    public abstract Map<String, Integer> ax();

    public abstract int dm();

    public abstract int eb();

    public abstract int ix();

    public abstract int k();

    public abstract int l();

    public abstract int lg();

    public abstract int m();

    public abstract int mi();

    public abstract int re();

    public abstract int sl();

    public abstract int st();

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        ix.objectValue(-99999985, Class.class);
        if (intValue != -99999986) {
            switch (intValue) {
            }
            return null;
        }
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet.sparseArray();
        }
        PluginValueSet ek = ek();
        this.st = ek;
        return ek.sparseArray();
    }

    public abstract int t();

    public abstract int v();
}
