package com.byazt.de;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 162, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public final PluginValueSet st;

    private l(PluginValueSet pluginValueSet) {
        this.st = pluginValueSet;
    }

    private boolean ix() {
        PluginValueSet pluginValueSet = this.st;
        return (pluginValueSet == null || pluginValueSet.isEmpty()) ? false : true;
    }

    public static l st(PluginValueSet pluginValueSet) {
        return new l(pluginValueSet);
    }

    public Function<SparseArray<Object>, Object> st() {
        if (ix()) {
            return (Function) this.st.objectValue(8301, Function.class);
        }
        return null;
    }
}
