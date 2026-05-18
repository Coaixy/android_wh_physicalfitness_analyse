package com.byazt.aw;

import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 207, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends iy {
    public ix() {
        super(com.byazt.pob.l.DOUBLE_AMP);
    }

    @Override // com.byazt.zle.st
    public Object st(Map<String, JSONObject> map) {
        return Boolean.valueOf(com.byazt.lu.ix.st(this.st.st(map)) && com.byazt.lu.ix.st(this.ix.st(map)));
    }

    @Override // com.byazt.aw.iy
    public String toString() {
        return ix();
    }
}
