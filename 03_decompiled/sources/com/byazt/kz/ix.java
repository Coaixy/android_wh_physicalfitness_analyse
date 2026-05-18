package com.byazt.kz;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;

@com.byazt.od.st(st = {0, 1, 1094, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public int ix;
    public PluginValueSet k;
    public String l;
    public boolean st;

    public ix(SparseArray<Object> sparseArray) {
        if (sparseArray != null) {
            PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
            this.st = ix.booleanValue(-999903);
            this.ix = ix.intValue(-999900);
            this.l = ix.stringValue(-999901);
            this.k = com.byazt.n.st.st((SparseArray<Object>) ix.objectValue(-999902, SparseArray.class)).ix();
        }
    }

    public int ix() {
        return this.ix;
    }

    public PluginValueSet k() {
        return this.k;
    }

    public String l() {
        return this.l;
    }

    public boolean st() {
        return this.st;
    }
}
