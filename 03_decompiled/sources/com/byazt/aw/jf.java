package com.byazt.aw;

import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 207, 145})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class jf implements com.byazt.zle.st {
    public com.byazt.pob.k st;

    public jf(com.byazt.pob.k kVar) {
        this.st = kVar;
    }

    @Override // com.byazt.zle.st
    public String ix() {
        return this.st.st();
    }

    @Override // com.byazt.zle.st
    public Object st(Map<String, JSONObject> map) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return ix();
    }

    @Override // com.byazt.zle.st
    public com.byazt.pob.eb st() {
        return this.st;
    }
}
