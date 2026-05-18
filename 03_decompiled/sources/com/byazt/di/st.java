package com.byazt.di;

import android.util.SparseArray;
import com.byazt.nk.ix;
import com.byazt.pj.l;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1453, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public com.byazt.nk.st ix;
    public PluginValueSet st;

    public st(SparseArray<Object> sparseArray) {
        this.st = com.byazt.n.st.st(sparseArray).ix();
        this.ix = new com.byazt.nk.st(sparseArray);
    }

    public Function<SparseArray<Object>, Object> dm() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return l.st(pluginValueSet.objectValue(8302, Object.class));
        }
        return null;
    }

    public String eb() {
        return this.ix.k();
    }

    public int ix() {
        return this.ix.mi();
    }

    public float k() {
        return this.ix.lg();
    }

    public float l() {
        return this.ix.dm();
    }

    public int lg() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet.intValue(3);
        }
        return 0;
    }

    public com.byazt.ml.l mi() {
        if (re() != null) {
            return re().t();
        }
        return null;
    }

    public ix re() {
        com.byazt.nk.st stVar = this.ix;
        if (stVar != null) {
            return stVar.qj();
        }
        return null;
    }

    public int st() {
        return this.ix.re();
    }
}
