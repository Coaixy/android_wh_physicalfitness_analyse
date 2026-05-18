package com.byazt.ek;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 185, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public final PluginValueSet st;

    public ix(SparseArray<Object> sparseArray) {
        this.st = com.byazt.n.st.st(sparseArray).ix();
    }

    public boolean eb() {
        return this.st.booleanValue(262118);
    }

    public List<String> ix() {
        return (List) this.st.objectValue(262115, List.class);
    }

    public boolean k() {
        return this.st.booleanValue(262117);
    }

    public boolean l() {
        return this.st.booleanValue(262116);
    }

    public List<String> st() {
        return (List) this.st.objectValue(262114, List.class);
    }
}
