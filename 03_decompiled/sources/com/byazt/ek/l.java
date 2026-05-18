package com.byazt.ek;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 185, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public final PluginValueSet st;

    public l(SparseArray<Object> sparseArray) {
        this.st = com.byazt.n.st.st(sparseArray).ix();
    }

    public int eb() {
        return this.st.intValue(265004);
    }

    public String ix() {
        return (String) this.st.objectValue(265001, String.class);
    }

    public String k() {
        return (String) this.st.objectValue(265003, String.class);
    }

    public String l() {
        return (String) this.st.objectValue(265002, String.class);
    }

    public String mi() {
        return (String) this.st.objectValue(265006, String.class);
    }

    public String re() {
        return (String) this.st.objectValue(265005, String.class);
    }

    public Map<String, String> st() {
        return (Map) this.st.objectValue(265007, Map.class);
    }
}
