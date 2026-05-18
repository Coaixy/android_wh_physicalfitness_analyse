package com.byazt.aw;

import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 207, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k extends iy {
    public k() {
        super(com.byazt.pob.l.EQ);
    }

    @Override // com.byazt.zle.st
    public Object st(Map<String, JSONObject> map) {
        Object st = this.st.st(map);
        Object st2 = this.ix.st(map);
        return (st == null && st2 == null) ? Boolean.TRUE : (st != null || st2 == null) ? (st == null || st2 != null) ? ((st instanceof Number) && (st2 instanceof Number)) ? Boolean.valueOf(com.byazt.wz.ix.st((Number) st, (Number) st2)) : Boolean.valueOf(st.equals(st2)) : Boolean.FALSE : Boolean.FALSE;
    }
}
