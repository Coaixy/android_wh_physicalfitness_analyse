package com.byazt.cy;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 388, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public final PluginValueSet st;

    public st(SparseArray<Object> sparseArray) {
        this.st = com.byazt.n.st.st(sparseArray).ix();
    }

    public int ax() {
        return this.st.intValue(261015);
    }

    public boolean dm() {
        return this.st.booleanValue(261008);
    }

    public boolean e() {
        return this.st.booleanValue(261017);
    }

    public String eb() {
        return (String) this.st.objectValue(261005, String.class);
    }

    public com.byazt.ek.st ek() {
        SparseArray sparseArray = (SparseArray) this.st.objectValue(261016, SparseArray.class);
        if (sparseArray != null) {
            return new com.byazt.ek.st(sparseArray);
        }
        return null;
    }

    public Function<SparseArray<Object>, Object> f() {
        Map<String, Object> iy = iy();
        if (iy != null && !iy.isEmpty()) {
            Object obj = iy.get("qa_common_tool");
            if (obj instanceof Function) {
                return (Function) obj;
            }
        }
        return null;
    }

    public String ix() {
        return (String) this.st.objectValue(261002, String.class);
    }

    public Map<String, Object> iy() {
        return (Map) this.st.objectValue(261018, Map.class);
    }

    public String k() {
        return (String) this.st.objectValue(261004, String.class);
    }

    public boolean l() {
        return this.st.booleanValue(261003);
    }

    public int[] lg() {
        return (int[]) this.st.objectValue(261009, int[].class);
    }

    public boolean m() {
        return this.st.booleanValue(261011);
    }

    public boolean mi() {
        return this.st.booleanValue(261007);
    }

    public int re() {
        return this.st.intValue(261006);
    }

    public int sl() {
        return this.st.intValue(261013);
    }

    public String st() {
        return (String) this.st.objectValue(261001, String.class);
    }

    public int t() {
        return this.st.intValue(261014);
    }

    public k v() {
        SparseArray sparseArray = (SparseArray) this.st.objectValue(261012, SparseArray.class);
        if (sparseArray != null) {
            return new k(sparseArray);
        }
        return null;
    }
}
