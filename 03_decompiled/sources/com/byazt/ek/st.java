package com.byazt.ek;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 185, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public final PluginValueSet st;

    public st(SparseArray<Object> sparseArray) {
        this.st = com.byazt.n.st.st(sparseArray).ix();
    }

    public boolean dm() {
        return this.st.booleanValue(264108);
    }

    public boolean eb() {
        return this.st.booleanValue(264105);
    }

    public boolean ix() {
        return this.st.booleanValue(264102);
    }

    public Map<String, Object> k() {
        return (Map) this.st.objectValue(264104, Map.class);
    }

    public l l() {
        SparseArray sparseArray = (SparseArray) this.st.objectValue(264103, SparseArray.class);
        if (sparseArray == null) {
            return null;
        }
        return new l(sparseArray);
    }

    public boolean lg() {
        return this.st.booleanValue(264109);
    }

    public boolean m() {
        return this.st.booleanValue(264110);
    }

    public String mi() {
        return (String) this.st.objectValue(264107, String.class);
    }

    public JSONObject re() {
        return (JSONObject) this.st.objectValue(264106, JSONObject.class);
    }

    public String st() {
        return (String) this.st.objectValue(264101, String.class);
    }

    public String v() {
        return (String) this.st.objectValue(264111, String.class);
    }
}
