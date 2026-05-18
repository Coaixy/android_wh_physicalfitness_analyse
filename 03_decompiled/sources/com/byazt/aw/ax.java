package com.byazt.aw;

import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 207, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ax extends iy {
    public ax() {
        super(com.byazt.pob.l.NOT_EQ);
    }

    @Override // com.byazt.zle.st
    public Object st(Map<String, JSONObject> map) {
        Object st = this.st.st(map);
        Object st2 = this.ix.st(map);
        return (st == null && st2 == null) ? Boolean.FALSE : (st != null || st2 == null) ? (st == null || st2 != null) ? ((st instanceof Number) && (st2 instanceof Number)) ? Boolean.valueOf(!com.byazt.wz.ix.st((Number) st, (Number) st2)) : Boolean.valueOf(!st.equals(st2)) : Boolean.TRUE : Boolean.TRUE;
    }
}
