package com.byazt.se;

import android.text.TextUtils;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 512, 171})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class i {
    public final Map<String, jf> ix;
    public final Set<st> k;
    public final v l;
    public final Collection<String> st;

    public interface st {
    }

    public void ix(st stVar) {
        this.k.remove(stVar);
    }

    public jf st(String str) {
        if (this.st.contains(str) || TextUtils.equals(str, "host")) {
            return st(str, null);
        }
        throw new IllegalArgumentException("Namespace: " + str + " not registered.");
    }

    public void st(st stVar) {
        this.k.add(stVar);
    }

    private jf st(String str, JSONObject jSONObject) {
        jf jfVar = this.ix.get(str);
        if (jfVar == null) {
            jf jfVar2 = new jf(str, this.l.l(), this.l.st(), this.l.ix(), jSONObject);
            this.ix.put(str, jfVar2);
            return jfVar2;
        }
        if (jSONObject == null) {
            return jfVar;
        }
        jfVar.update(jSONObject);
        return jfVar;
    }
}
