package com.byazt.lg;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 57, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements Function<SparseArray<Object>, Object> {
    public PluginValueSet st;

    private PluginValueSet re() {
        return com.byazt.n.st.st().ix();
    }

    public PluginValueSet eb() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet re = re();
        this.st = re;
        return re;
    }

    public abstract void ix();

    public abstract void ix(long j);

    public abstract void k();

    public abstract void l();

    public abstract void l(long j);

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
        if (intValue == -99999986) {
            return eb().sparseArray();
        }
        switch (intValue) {
            case 162101:
                return st();
            case 162102:
                ix();
                return null;
            case 162103:
                st(ix.longValue(0));
                return null;
            case 162104:
                ix(ix.longValue(0));
                return null;
            case 162105:
                l();
                return null;
            case 162106:
                l(ix.longValue(0));
                return null;
            case 162107:
                k();
                return null;
            case 162108:
                st(ix.intValue(0), ix.intValue(1));
                return null;
            case 162109:
                st(ix.longValue(0), ix.intValue(1), ix.intValue(2));
                return null;
            default:
                return null;
        }
    }

    public abstract String st();

    public abstract void st(int i, int i2);

    public abstract void st(long j);

    public abstract void st(long j, int i, int i2);
}
