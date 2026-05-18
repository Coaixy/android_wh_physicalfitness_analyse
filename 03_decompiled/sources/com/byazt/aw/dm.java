package com.byazt.aw;

import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 207, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm extends iy {
    public dm() {
        super(com.byazt.pob.l.LT_EQ);
    }

    @Override // com.byazt.zle.st
    public Object st(Map<String, JSONObject> map) {
        Object st;
        if (this.st.st(map) == null || (st = this.ix.st(map)) == null) {
            return null;
        }
        return Boolean.valueOf(!((Boolean) com.byazt.wz.l.st(r0, (Number) st)).booleanValue());
    }
}
