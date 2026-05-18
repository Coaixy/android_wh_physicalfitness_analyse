package com.byazt.aw;

import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 207, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends iy {
    public st() {
        super(com.byazt.pob.l.DIVISION);
    }

    @Override // com.byazt.zle.st
    public Object st(Map<String, JSONObject> map) {
        Object st;
        Object st2 = this.st.st(map);
        if (st2 == null || (st = this.ix.st(map)) == null) {
            return null;
        }
        return com.byazt.wz.st.st((Number) st2, (Number) st);
    }
}
