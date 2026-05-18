package com.byazt.uh;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 220, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class k implements Function<SparseArray<Object>, Object> {
    public PluginValueSet st;

    public abstract String dm();

    public abstract Map<String, String> eb();

    public abstract String ix();

    public abstract String k();

    public abstract long l();

    public abstract String lg();

    public abstract Map<String, Object> m();

    public abstract String mi();

    public abstract String re();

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
            if (intValue == 271047) {
                return dm();
            }
            if (intValue == 271051) {
                return lg();
            }
            switch (intValue) {
            }
            return null;
        }
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet.sparseArray();
        }
        PluginValueSet v = v();
        this.st = v;
        return v.sparseArray();
    }

    public abstract String st();

    public PluginValueSet v() {
        return com.byazt.n.st.st().ix();
    }
}
