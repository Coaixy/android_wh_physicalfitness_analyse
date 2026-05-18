package com.byazt.aw;

import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 207, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class e implements com.byazt.zle.st {
    public final com.byazt.pob.l st;

    public e(com.byazt.pob.l lVar) {
        this.st = lVar;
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
